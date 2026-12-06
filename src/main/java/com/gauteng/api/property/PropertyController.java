package com.gauteng.api.property;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/properties")
public class PropertyController {

    private final PropertyRepository properties;

    public PropertyController(PropertyRepository properties) {
        this.properties = properties;
    }

    @GetMapping
    public List<PropertyResponse> listActive() {
        return properties.findByActiveTrueOrderByCityAscNameAsc().stream()
                .map(p -> new PropertyResponse(p.getId(), p.getName(), p.getArea(), p.getCity()))
                .toList();
    }
}
