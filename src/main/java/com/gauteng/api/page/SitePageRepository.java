package com.gauteng.api.page;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SitePageRepository extends JpaRepository<SitePage, String> {

    List<SitePage> findAllByOrderBySlugAsc();
}
