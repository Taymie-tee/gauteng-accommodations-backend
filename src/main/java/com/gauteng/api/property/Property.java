package com.gauteng.api.property;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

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

    protected Property() {
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getArea() {
        return area;
    }

    public String getCity() {
        return city;
    }

    public boolean isActive() {
        return active;
    }
}
