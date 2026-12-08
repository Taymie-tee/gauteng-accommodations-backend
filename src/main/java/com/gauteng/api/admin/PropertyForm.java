package com.gauteng.api.admin;

import com.gauteng.api.property.Property;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PropertyForm {

    @NotBlank
    @Size(max = 64)
    private String id;

    @NotBlank
    @Size(max = 120)
    private String name;

    @NotBlank
    @Size(max = 80)
    private String area;

    @NotBlank
    @Size(max = 80)
    private String city;

    private boolean active;

    @Size(max = 200)
    private String address;

    @Size(max = 80)
    private String neighborhood;

    @Size(max = 2000)
    private String description;

    @Size(max = 40)
    private String fundingType;

    @Size(max = 40)
    private String roomType;

    private Integer roomCount;
    private Integer rentSingle;
    private Integer rentShared;

    @Size(max = 80)
    private String furniture;

    @Size(max = 120)
    private String leaseInfo;

    /** Comma-separated amenities for the form textarea. */
    @Size(max = 1000)
    private String amenities;

    public static PropertyForm from(Property property) {
        PropertyForm form = new PropertyForm();
        form.id = property.getId();
        form.name = property.getName();
        form.area = property.getArea();
        form.city = property.getCity();
        form.active = property.isActive();
        form.address = property.getAddress();
        form.neighborhood = property.getNeighborhood();
        form.description = property.getDescription();
        form.fundingType = property.getFundingType();
        form.roomType = property.getRoomType();
        form.roomCount = property.getRoomCount();
        form.rentSingle = property.getRentSingle();
        form.rentShared = property.getRentShared();
        form.furniture = property.getFurniture();
        form.leaseInfo = property.getLeaseInfo();
        form.amenities = property.getAmenities();
        return form;
    }

    public void applyTo(Property property) {
        property.setName(name.trim());
        property.setArea(area.trim());
        property.setCity(city.trim());
        property.setActive(active);
        property.setAddress(blankToNull(address));
        property.setNeighborhood(blankToNull(neighborhood));
        property.setDescription(blankToNull(description));
        property.setFundingType(blankToNull(fundingType));
        property.setRoomType(blankToNull(roomType));
        property.setRoomCount(roomCount);
        property.setRentSingle(rentSingle);
        property.setRentShared(rentShared);
        property.setFurniture(blankToNull(furniture));
        property.setLeaseInfo(blankToNull(leaseInfo));
        property.setAmenities(blankToNull(amenities));
        property.touch();
    }

    private static String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public void setNeighborhood(String neighborhood) {
        this.neighborhood = neighborhood;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getFundingType() {
        return fundingType;
    }

    public void setFundingType(String fundingType) {
        this.fundingType = fundingType;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public Integer getRoomCount() {
        return roomCount;
    }

    public void setRoomCount(Integer roomCount) {
        this.roomCount = roomCount;
    }

    public Integer getRentSingle() {
        return rentSingle;
    }

    public void setRentSingle(Integer rentSingle) {
        this.rentSingle = rentSingle;
    }

    public Integer getRentShared() {
        return rentShared;
    }

    public void setRentShared(Integer rentShared) {
        this.rentShared = rentShared;
    }

    public String getFurniture() {
        return furniture;
    }

    public void setFurniture(String furniture) {
        this.furniture = furniture;
    }

    public String getLeaseInfo() {
        return leaseInfo;
    }

    public void setLeaseInfo(String leaseInfo) {
        this.leaseInfo = leaseInfo;
    }

    public String getAmenities() {
        return amenities;
    }

    public void setAmenities(String amenities) {
        this.amenities = amenities;
    }
}
