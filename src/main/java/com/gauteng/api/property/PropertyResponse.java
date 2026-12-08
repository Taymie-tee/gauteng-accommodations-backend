package com.gauteng.api.property;

import java.util.List;

/** Display-safe property payload for the public listings API. */
public record PropertyResponse(
        String id,
        String name,
        String area,
        String city,
        String neighborhood,
        String address,
        String description,
        String fundingType,
        String roomType,
        Integer roomCount,
        Integer rentSingle,
        Integer rentShared,
        String furniture,
        String leaseInfo,
        List<String> amenities,
        String coverImageUrl,
        List<String> imageUrls
) {
}
