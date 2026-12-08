package com.gauteng.api.page;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

@Service
public class SitePageService {

    private final SitePageRepository pages;
    private final ObjectMapper objectMapper;

    public SitePageService(SitePageRepository pages, ObjectMapper objectMapper) {
        this.pages = pages;
        this.objectMapper = objectMapper;
    }

    public SitePageResponse get(String slug) {
        SitePage page = pages.findById(slug)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return toResponse(page);
    }

    public SitePageResponse toResponse(SitePage page) {
        List<SitePageSection> sections;
        try {
            sections = objectMapper.readValue(page.getBody(), new TypeReference<>() {
            });
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Stored page body is not valid JSON.");
        }
        return new SitePageResponse(
                page.getSlug(),
                page.getTitle(),
                page.getSummary(),
                sections,
                page.getUpdatedAt());
    }
}
