package com.gauteng.api.media;

import com.gauteng.api.config.UploadProperties;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UploadService {

    private static final Map<String, String> EXTENSIONS = Map.of(
            MediaType.IMAGE_JPEG_VALUE, ".jpg",
            MediaType.IMAGE_PNG_VALUE, ".png",
            "image/webp", ".webp");

    private static final Set<String> ALLOWED = EXTENSIONS.keySet();

    private final Path root;
    private final long maxBytes;

    public UploadService(UploadProperties properties) throws IOException {
        this.root = Path.of(properties.dir()).toAbsolutePath().normalize();
        this.maxBytes = properties.maxBytes() > 0 ? properties.maxBytes() : 5_000_000L;
        Files.createDirectories(this.root);
    }

    public Path root() {
        return root;
    }

    /** Stores a property image and returns a path relative to the uploads root. */
    public String storePropertyImage(String propertyId, MultipartFile file) throws IOException {
        validate(file);
        String contentType = normalizeType(file.getContentType());
        String relative = "properties/" + sanitize(propertyId) + "/"
                + UUID.randomUUID() + EXTENSIONS.get(contentType);
        Path target = root.resolve(relative).normalize();
        if (!target.startsWith(root)) {
            throw new IllegalArgumentException("Invalid upload path.");
        }
        Files.createDirectories(target.getParent());
        try (InputStream in = file.getInputStream()) {
            Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
        }
        return relative.replace('\\', '/');
    }

    public void deleteIfPresent(String relativePath) {
        if (relativePath == null || relativePath.isBlank()) {
            return;
        }
        Path target = root.resolve(relativePath).normalize();
        if (!target.startsWith(root)) {
            return;
        }
        try {
            Files.deleteIfExists(target);
        } catch (IOException ignored) {
            // Best-effort cleanup; DB row removal is the source of truth.
        }
    }

    public String publicUrl(String relativePath) {
        if (relativePath == null || relativePath.isBlank()) {
            return null;
        }
        return "/media/" + relativePath.replace('\\', '/');
    }

    private void validate(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Choose an image to upload.");
        }
        if (file.getSize() > maxBytes) {
            throw new IllegalArgumentException("Image must be 5MB or smaller.");
        }
        String contentType = normalizeType(file.getContentType());
        if (!ALLOWED.contains(contentType)) {
            throw new IllegalArgumentException("Only JPEG, PNG, or WebP images are allowed.");
        }
    }

    private static String normalizeType(String contentType) {
        return contentType == null ? "" : contentType.toLowerCase(Locale.ROOT).trim();
    }

    private static String sanitize(String value) {
        return value.replaceAll("[^a-zA-Z0-9._-]", "_");
    }
}
