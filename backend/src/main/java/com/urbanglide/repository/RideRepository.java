package com.urbanglide.repository;

import com.urbanglide.model.Ride;
import com.urbanglide.model.enums.RideStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RideRepository extends JpaRepository<Ride, String> {
    List<Ride> findByUserIdOrderByCreatedAtDesc(String userId);
    List<Ride> findByDriverIdOrderByCreatedAtDesc(String driverId);
    List<Ride> findByStatus(RideStatus status);
    List<Ride> findByUserIdAndStatus(String userId, RideStatus status);
}
