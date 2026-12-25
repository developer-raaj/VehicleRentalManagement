package com.vehicle.serviceimpl;

import com.vehicle.entity.Vehicle;
import com.vehicle.repository.VehicleRepository;
import com.vehicle.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Override
    public Vehicle addVehicle(Vehicle vehicle) {
        Vehicle saveVehicle = vehicleRepository.save(vehicle);
        return saveVehicle;
    }

    @Override
    public Vehicle updateVehicle(Long id, Vehicle newVehicle) {
        Vehicle existingVehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new NullPointerException("Enter valid Id"));

        existingVehicle.setVehicleName(newVehicle.getVehicleName());
        existingVehicle.setRegistrationNumber(newVehicle.getRegistrationNumber());
        existingVehicle.setVehicleType(newVehicle.getVehicleType());
        existingVehicle.setBrand(newVehicle.getBrand());
        existingVehicle.setRentPerDay(newVehicle.getRentPerDay());
        existingVehicle.setFuelType(newVehicle.getFuelType());
        existingVehicle.setAvailable(newVehicle.isAvailable());

        Vehicle saveVehicle = vehicleRepository.save(existingVehicle);

        return saveVehicle;
    }

    @Override
    public String deleteVehicle(Long id) {
        vehicleRepository.deleteById(id);
        String msg = "Vehicle deleted successfully with Id: "+id;

        return msg;
    }

    @Override
    public Vehicle getVehicleById(Long id) {
        Vehicle getVehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new NullPointerException("Enter valid Id"));

        return getVehicle;
    }

    @Override
    public List<Vehicle> getAllVehicles() {
        List<Vehicle> getAllVehicles = vehicleRepository.findAll();

        return getAllVehicles;
    }

    @Override
    public List<Vehicle> findVehiclesByType(String vehicleType) {
        List<Vehicle> getVehicles = vehicleRepository.findByVehicleType(vehicleType);

        return getVehicles;
    }

    @Override
    public List<Vehicle> getAvailableVehicles() {
        List<Vehicle> getVehicles = vehicleRepository.findByAvailableTrue();

        return getVehicles;
    }
}
