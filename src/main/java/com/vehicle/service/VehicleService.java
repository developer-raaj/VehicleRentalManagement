package com.vehicle.service;

import com.vehicle.entity.Vehicle;

import java.util.List;

public interface VehicleService {

    Vehicle addVehicle(Vehicle vehicle);

    Vehicle updateVehicle(Long id, Vehicle newVehicle);

    String deleteVehicle(Long id);

    Vehicle getVehicleById(Long id);

    List<Vehicle> getAllVehicles();

    List<Vehicle> findVehiclesByType(String vehicleType);

    List<Vehicle> getAvailableVehicles();
}
