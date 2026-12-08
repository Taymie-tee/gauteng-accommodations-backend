package com.gauteng.api.property;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PropertyRepository extends JpaRepository<Property, String> {

    List<Property> findAllByOrderByCityAscNameAsc();

    long countByActiveTrue();

    @Query("select distinct p from Property p left join fetch p.images where p.active = true order by p.city asc, p.name asc")
    List<Property> findActiveWithImages();

    @Query("select distinct p from Property p left join fetch p.images where p.id = :id")
    Optional<Property> findWithImagesById(@Param("id") String id);
}
