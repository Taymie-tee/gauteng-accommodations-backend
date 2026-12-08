package com.gauteng.api.page;

import java.time.Instant;
import java.util.List;

public record SitePageResponse(
        String slug,
        String title,
        String summary,
        List<SitePageSection> sections,
        Instant updatedAt
) {
}
