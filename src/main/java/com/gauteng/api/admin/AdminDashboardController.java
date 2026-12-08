package com.gauteng.api.admin;

import com.gauteng.api.application.RentalApplicationRepository;
import com.gauteng.api.page.SitePageRepository;
import com.gauteng.api.property.PropertyRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {

    private final PropertyRepository properties;
    private final RentalApplicationRepository applications;
    private final SitePageRepository pages;

    public AdminDashboardController(PropertyRepository properties,
            RentalApplicationRepository applications, SitePageRepository pages) {
        this.properties = properties;
        this.applications = applications;
        this.pages = pages;
    }

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("propertyCount", properties.count());
        model.addAttribute("activePropertyCount", properties.countByActiveTrue());
        model.addAttribute("applicationCount", applications.count());
        model.addAttribute("pageCount", pages.count());
        return "admin/dashboard";
    }
}
