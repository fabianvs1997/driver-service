package com.pase.driver_service.repository;

import com.pase.driver_service.entity.Driver;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface DriverRepository extends JpaRepository<Driver, UUID> {

    Page<Driver> findByActiveTrue(Pageable pageable);

    boolean existsByLicenseNumberIgnoreCase(String licenseNumber);
}
