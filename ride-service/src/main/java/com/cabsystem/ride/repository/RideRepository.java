package com.cabsystem.ride.repository;

import com.cabsystem.ride.model.Ride;
import com.cabsystem.ride.model.RideStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RideRepository extends JpaRepository<Ride, Long> {
    List<Ride> findByUserIdOrderByRequestedAtDesc(Long userId);
    List<Ride> findByDriverIdOrderByAcceptedAtDesc(Long driverId);
    List<Ride> findByStatus(RideStatus status);
    List<Ride> findByStatusOrderByRequestedAtDesc(RideStatus status);
}
