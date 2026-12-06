package com.gauteng.api.application;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RentalApplicationRepository extends JpaRepository<RentalApplication, UUID> {

    boolean existsByReferenceNumber(String referenceNumber);
}
