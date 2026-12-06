package com.gauteng.api.property;

/** Display-safe property option. Rent and availability are deliberately not exposed. */
public record PropertyResponse(String id, String name, String area, String city) {
}
