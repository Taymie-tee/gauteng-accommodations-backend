package com.gauteng.api.application;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface RentalApplicationRepository extends JpaRepository<RentalApplication, UUID> {

    boolean existsByReferenceNumber(String referenceNumber);

    @EntityGraph(attributePaths = "property")
    List<RentalApplication> findAllByOrderByCreatedAtDesc();

    @EntityGraph(attributePaths = "property")
    @Query("select a from RentalApplication a where a.id = :id")
    Optional<RentalApplication> findDetailedById(@Param("id") UUID id);
}
