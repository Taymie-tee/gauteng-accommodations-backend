package com.gauteng.api.admin;

import com.gauteng.api.media.UploadService;
import com.gauteng.api.property.Property;
import com.gauteng.api.property.PropertyImage;
import com.gauteng.api.property.PropertyImageRepository;
import com.gauteng.api.property.PropertyRepository;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AdminPropertyService {

    private final PropertyRepository properties;
    private final PropertyImageRepository images;
    private final UploadService uploads;

    public AdminPropertyService(PropertyRepository properties, PropertyImageRepository images,
            UploadService uploads) {
        this.properties = properties;
        this.images = images;
        this.uploads = uploads;
    }

    @Transactional(readOnly = true)
    public List<Property> listAll() {
        return properties.findAllByOrderByCityAscNameAsc();
    }

    @Transactional(readOnly = true)
    public Property require(String id) {
        return properties.findWithImagesById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Property not found"));
    }

    @Transactional
    public Property create(PropertyForm form) {
        String id = form.getId().trim().toLowerCase(Locale.ROOT);
        if (properties.existsById(id)) {
            throw new IllegalArgumentException("A property with that id already exists.");
        }
        Property property = new Property(id, form.getName(), form.getArea(), form.getCity());
        form.setId(id);
        form.applyTo(property);
        return properties.save(property);
    }

    @Transactional
    public Property update(String id, PropertyForm form) {
        Property property = require(id);
        form.applyTo(property);
        return properties.save(property);
    }

    @Transactional
    public Property toggleActive(String id) {
        Property property = require(id);
        property.setActive(!property.isActive());
        property.touch();
        return properties.save(property);
    }

    @Transactional
    public PropertyImage addImage(String propertyId, MultipartFile file) throws IOException {
        Property property = require(propertyId);
        String path = uploads.storePropertyImage(propertyId, file);
        int nextOrder = property.getImages().stream()
                .mapToInt(PropertyImage::getSortOrder)
                .max()
                .orElse(-1) + 1;
        PropertyImage image = new PropertyImage(property, path, nextOrder);
        property.addImage(image);
        if (property.getCoverImagePath() == null) {
            property.setCoverImagePath(path);
        }
        property.touch();
        properties.saveAndFlush(property);
        return image;
    }

    @Transactional
    public void deleteImage(String propertyId, UUID imageId) {
        Property property = require(propertyId);
        PropertyImage image = property.getImages().stream()
                .filter(item -> item.getId().equals(imageId))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Image not found"));
        String path = image.getStoragePath();
        property.removeImage(image);
        images.delete(image);
        if (path.equals(property.getCoverImagePath())) {
            property.setCoverImagePath(property.getImages().stream()
                    .findFirst()
                    .map(PropertyImage::getStoragePath)
                    .orElse(null));
        }
        property.touch();
        properties.save(property);
        uploads.deleteIfPresent(path);
    }

    @Transactional
    public void moveImage(String propertyId, UUID imageId, int direction) {
        Property property = require(propertyId);
        List<PropertyImage> gallery = property.getImages();
        int index = -1;
        for (int i = 0; i < gallery.size(); i++) {
            if (gallery.get(i).getId().equals(imageId)) {
                index = i;
                break;
            }
        }
        if (index < 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Image not found");
        }
        int swapWith = index + direction;
        if (swapWith < 0 || swapWith >= gallery.size()) {
            return;
        }
        PropertyImage a = gallery.get(index);
        PropertyImage b = gallery.get(swapWith);
        int orderA = a.getSortOrder();
        a.setSortOrder(b.getSortOrder());
        b.setSortOrder(orderA);
        gallery.sort((left, right) -> Integer.compare(left.getSortOrder(), right.getSortOrder()));
        property.touch();
        properties.save(property);
    }
}
