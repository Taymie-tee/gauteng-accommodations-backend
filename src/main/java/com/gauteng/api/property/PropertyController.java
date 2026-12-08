package com.gauteng.api.property;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    private final PropertyRepository properties;
    private final PropertyMapper mapper;

    public PropertyController(PropertyRepository properties, PropertyMapper mapper) {
        this.properties = properties;
        this.mapper = mapper;
    }

    @GetMapping
    @Transactional(readOnly = true)
    public List<PropertyResponse> listActive() {
        return properties.findActiveWithImages().stream()
                .map(mapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    @Transactional(readOnly = true)
    public PropertyResponse getActive(@PathVariable String id) {
        return properties.findWithImagesById(id)
                .filter(Property::isActive)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
