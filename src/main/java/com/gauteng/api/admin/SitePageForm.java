package com.gauteng.api.admin;

import com.gauteng.api.page.SitePage;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SitePageForm {

    private String slug;

    @NotBlank
    @Size(max = 200)
    private String title;

    @NotBlank
    @Size(max = 1000)
    private String summary;

    @NotBlank
    private String body;

    public static SitePageForm from(SitePage page) {
        SitePageForm form = new SitePageForm();
        form.slug = page.getSlug();
        form.title = page.getTitle();
        form.summary = page.getSummary();
        form.body = page.getBody();
        return form;
    }

    public void applyTo(SitePage page, String updatedBy) {
        page.setTitle(title.trim());
        page.setSummary(summary.trim());
        page.setBody(body.trim());
        page.markUpdated(updatedBy);
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }
}
