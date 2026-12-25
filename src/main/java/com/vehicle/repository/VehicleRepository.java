package com.vehicle.repository;

import com.vehicle.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // Get Vehicle By Type
    List<Vehicle> findByVehicleType(String vehicleType);

    // Get Available Vehicle
    List<Vehicle> findByAvailableTrue();
}
