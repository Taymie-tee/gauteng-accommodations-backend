package com.gauteng.api.property;

import com.gauteng.api.media.UploadService;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class PropertyMapper {

    private final UploadService uploads;

    public PropertyMapper(UploadService uploads) {
        this.uploads = uploads;
    }

    public PropertyResponse toResponse(Property property) {
        List<String> imageUrls = property.getImages().stream()
                .map(image -> uploads.publicUrl(image.getStoragePath()))
                .toList();
        return new PropertyResponse(
                property.getId(),
                property.getName(),
                property.getArea(),
                property.getCity(),
                property.getNeighborhood(),
                property.getAddress(),
                property.getDescription(),
                property.getFundingType(),
                property.getRoomType(),
                property.getRoomCount(),
                property.getRentSingle(),
                property.getRentShared(),
                property.getFurniture(),
                property.getLeaseInfo(),
                property.amenityList(),
                uploads.publicUrl(property.getCoverImagePath()),
                imageUrls);
    }
}
