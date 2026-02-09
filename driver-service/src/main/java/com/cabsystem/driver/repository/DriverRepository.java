package com.cabsystem.driver.repository;

import com.cabsystem.driver.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    Optional<Driver> findByEmail(String email);
    Optional<Driver> findByMobile(String mobile);
    boolean existsByEmail(String email);
    boolean existsByMobile(String mobile);
    boolean existsByVehicleNumber(String vehicleNumber);
    boolean existsByLicenseNumber(String licenseNumber);
    
    @Query("SELECT d FROM Driver d WHERE d.isAvailable = true AND d.isOnRide = false AND d.isActive = true")
    List<Driver> findAvailableDrivers();
    
    @Query(value = "SELECT * FROM drivers WHERE is_available = true AND is_on_ride = false AND is_active = true " +
           "AND (6371 * acos(cos(radians(:latitude)) * cos(radians(current_latitude)) * " +
           "cos(radians(current_longitude) - radians(:longitude)) + sin(radians(:latitude)) * " +
           "sin(radians(current_latitude)))) < :radius", nativeQuery = true)
    List<Driver> findNearbyDrivers(@Param("latitude") Double latitude, 
                                   @Param("longitude") Double longitude, 
                                   @Param("radius") Double radius);
}
