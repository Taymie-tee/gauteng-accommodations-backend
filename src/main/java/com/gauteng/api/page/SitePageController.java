package com.gauteng.api.page;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pages")
public class SitePageController {

    private final SitePageService pages;

    public SitePageController(SitePageService pages) {
        this.pages = pages;
    }

    @GetMapping("/{slug}")
    public SitePageResponse get(@PathVariable String slug) {
        return pages.get(slug);
    }
}
