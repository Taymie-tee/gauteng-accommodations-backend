package com.gauteng.api.admin;

import com.gauteng.api.application.RentalApplication;
import com.gauteng.api.application.RentalApplicationRepository;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequestMapping("/admin/applications")
public class AdminApplicationController {

    private final RentalApplicationRepository applications;

    public AdminApplicationController(RentalApplicationRepository applications) {
        this.applications = applications;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("applications", applications.findAllByOrderByCreatedAtDesc());
        return "admin/applications/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable UUID id, Model model) {
        RentalApplication application = applications.findDetailedById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        model.addAttribute("application", application);
        return "admin/applications/detail";
    }
}
