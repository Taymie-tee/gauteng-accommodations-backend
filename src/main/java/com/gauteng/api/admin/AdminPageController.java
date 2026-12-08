package com.gauteng.api.admin;

import com.gauteng.api.page.SitePage;
import com.gauteng.api.page.SitePageRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/pages")
public class AdminPageController {

    private final SitePageRepository pages;

    public AdminPageController(SitePageRepository pages) {
        this.pages = pages;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("pages", pages.findAllByOrderBySlugAsc());
        return "admin/pages/list";
    }

    @GetMapping("/{slug}/edit")
    public String edit(@PathVariable String slug, Model model) {
        SitePage page = pages.findById(slug)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        model.addAttribute("form", SitePageForm.from(page));
        model.addAttribute("page", page);
        return "admin/pages/form";
    }

    @PostMapping("/{slug}")
    public String save(@PathVariable String slug, @Valid @ModelAttribute("form") SitePageForm form,
            BindingResult binding, Authentication authentication, Model model,
            RedirectAttributes redirect) {
        SitePage page = pages.findById(slug)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        if (binding.hasErrors()) {
            model.addAttribute("page", page);
            return "admin/pages/form";
        }
        form.applyTo(page, authentication.getName());
        pages.save(page);
        redirect.addFlashAttribute("message", "Page saved.");
        return "redirect:/admin/pages/" + slug + "/edit";
    }
}
