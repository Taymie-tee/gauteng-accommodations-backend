package com.gauteng.api.application;

import com.gauteng.api.common.PrivacyNoticeOutdatedException;
import com.gauteng.api.common.ValidationFailedException;
import com.gauteng.api.property.Property;
import com.gauteng.api.property.PropertyRepository;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ApplicationService {

    // Excludes easily confused characters (0/O, 1/I/L).
    private static final String REFERENCE_ALPHABET = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
    private static final int REFERENCE_LENGTH = 8;
    private static final SecureRandom RANDOM = new SecureRandom();

    private final RentalApplicationRepository applications;
    private final PropertyRepository properties;
    private final String currentPrivacyNoticeVersion;

    public ApplicationService(RentalApplicationRepository applications,
            PropertyRepository properties,
            @Value("${app.privacy-notice.current-version}") String currentPrivacyNoticeVersion) {
        this.applications = applications;
        this.properties = properties;
        this.currentPrivacyNoticeVersion = currentPrivacyNoticeVersion;
    }

    @Transactional
    public ApplicationReceipt submit(ApplicationRequest request) {
        Map<String, String> errors = new LinkedHashMap<>(request.crossFieldErrors());

        Property property = properties.findById(request.propertyId().trim())
                .filter(Property::isActive)
                .orElse(null);
        if (property == null) {
            errors.put("propertyId", "Select an available property.");
        }
        if (!errors.isEmpty()) {
            throw new ValidationFailedException(errors);
        }

        if (!currentPrivacyNoticeVersion.equals(request.privacyNoticeVersion().trim())) {
            throw new PrivacyNoticeOutdatedException();
        }

        Instant now = Instant.now();
        RentalApplication application = new RentalApplication(
                newReferenceNumber(), property, request.normalized(), now);
        // Flush so database constraint violations surface inside this call.
        applications.saveAndFlush(application);

        return new ApplicationReceipt(application.getReferenceNumber(), application.getStatus(), now);
    }

    private String newReferenceNumber() {
        String reference;
        do {
            StringBuilder builder = new StringBuilder("GA-");
            for (int i = 0; i < REFERENCE_LENGTH; i++) {
                builder.append(REFERENCE_ALPHABET.charAt(RANDOM.nextInt(REFERENCE_ALPHABET.length())));
            }
            reference = builder.toString();
        } while (applications.existsByReferenceNumber(reference));
        return reference;
    }
}
