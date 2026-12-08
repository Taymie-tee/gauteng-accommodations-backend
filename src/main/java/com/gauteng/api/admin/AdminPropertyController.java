package com.gauteng.api.admin;

import com.gauteng.api.media.UploadService;
import com.gauteng.api.property.Property;
import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/properties")
public class AdminPropertyController {

    private final AdminPropertyService properties;
    private final UploadService uploads;

    public AdminPropertyController(AdminPropertyService properties, UploadService uploads) {
        this.properties = properties;
        this.uploads = uploads;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("properties", properties.listAll());
        model.addAttribute("uploads", uploads);
        return "admin/properties/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("form", new PropertyForm());
        model.addAttribute("creating", true);
        return "admin/properties/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("form") PropertyForm form, BindingResult binding,
            Model model, RedirectAttributes redirect) {
        if (binding.hasErrors()) {
            model.addAttribute("creating", true);
            return "admin/properties/form";
        }
        try {
            Property created = properties.create(form);
            redirect.addFlashAttribute("message", "Property created.");
            return "redirect:/admin/properties/" + created.getId() + "/edit";
        } catch (IllegalArgumentException ex) {
            binding.rejectValue("id", "duplicate", ex.getMessage());
            model.addAttribute("creating", true);
            return "admin/properties/form";
        }
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable String id, Model model) {
        Property property = properties.require(id);
        model.addAttribute("form", PropertyForm.from(property));
        model.addAttribute("property", property);
        model.addAttribute("uploads", uploads);
        model.addAttribute("creating", false);
        return "admin/properties/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable String id, @Valid @ModelAttribute("form") PropertyForm form,
            BindingResult binding, Model model, RedirectAttributes redirect) {
        Property property = properties.require(id);
        if (binding.hasErrors()) {
            model.addAttribute("property", property);
            model.addAttribute("uploads", uploads);
            model.addAttribute("creating", false);
            return "admin/properties/form";
        }
        properties.update(id, form);
        redirect.addFlashAttribute("message", "Property saved.");
        return "redirect:/admin/properties/" + id + "/edit";
    }

    @PostMapping("/{id}/toggle-active")
    public String toggleActive(@PathVariable String id, RedirectAttributes redirect) {
        Property property = properties.toggleActive(id);
        redirect.addFlashAttribute("message",
                property.isActive() ? "Property activated." : "Property deactivated.");
        return "redirect:/admin/properties";
    }

    @PostMapping("/{id}/images")
    public String uploadImage(@PathVariable String id, @RequestParam("file") MultipartFile file,
            RedirectAttributes redirect) {
        try {
            properties.addImage(id, file);
            redirect.addFlashAttribute("message", "Image uploaded.");
        } catch (Exception ex) {
            redirect.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/admin/properties/" + id + "/edit";
    }

    @PostMapping("/{id}/images/{imageId}/delete")
    public String deleteImage(@PathVariable String id, @PathVariable UUID imageId,
            RedirectAttributes redirect) {
        properties.deleteImage(id, imageId);
        redirect.addFlashAttribute("message", "Image deleted.");
        return "redirect:/admin/properties/" + id + "/edit";
    }

    @PostMapping("/{id}/images/{imageId}/move")
    public String moveImage(@PathVariable String id, @PathVariable UUID imageId,
            @RequestParam int direction, RedirectAttributes redirect) {
        properties.moveImage(id, imageId, direction);
        redirect.addFlashAttribute("message", "Gallery order updated.");
        return "redirect:/admin/properties/" + id + "/edit";
    }
}
