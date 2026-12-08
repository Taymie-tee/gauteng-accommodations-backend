package com.gauteng.api.property;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "property")
public class Property {

    @Id
    @Column(length = 64)
    private String id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false, length = 80)
    private String area;

    @Column(nullable = false, length = 80)
    private String city;

    @Column(nullable = false)
    private boolean active;

    @Column(length = 200)
    private String address;

    @Column(length = 80)
    private String neighborhood;

    @Column(length = 2000)
    private String description;

    @Column(name = "funding_type", length = 40)
    private String fundingType;

    @Column(name = "room_type", length = 40)
    private String roomType;

    @Column(name = "room_count")
    private Integer roomCount;

    @Column(name = "rent_single")
    private Integer rentSingle;

    @Column(name = "rent_shared")
    private Integer rentShared;

    @Column(length = 80)
    private String furniture;

    @Column(name = "lease_info", length = 120)
    private String leaseInfo;

    @Column(length = 1000)
    private String amenities;

    @Column(name = "cover_image_path", length = 500)
    private String coverImagePath;

    @Column(name = "updated_at")
    private Instant updatedAt;

    @OneToMany(mappedBy = "property", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("sortOrder ASC")
    private List<PropertyImage> images = new ArrayList<>();

    protected Property() {
    }

    public Property(String id, String name, String area, String city) {
        this.id = id;
        this.name = name;
        this.area = area;
        this.city = city;
        this.active = false;
        this.updatedAt = Instant.now();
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

    public List<String> amenityList() {
        if (amenities == null || amenities.isBlank()) {
            return List.of();
        }
        return Arrays.stream(amenities.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }

    public void setAmenityList(List<String> values) {
        if (values == null || values.isEmpty()) {
            this.amenities = null;
            return;
        }
        this.amenities = values.stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.joining(","));
    }

    public String getCoverImagePath() {
        return coverImagePath;
    }

    public void setCoverImagePath(String coverImagePath) {
        this.coverImagePath = coverImagePath;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<PropertyImage> getImages() {
        return images;
    }

    public void addImage(PropertyImage image) {
        images.add(image);
        image.setProperty(this);
    }

    public void removeImage(PropertyImage image) {
        images.remove(image);
        image.setProperty(null);
    }

    public void touch() {
        this.updatedAt = Instant.now();
    }
}
