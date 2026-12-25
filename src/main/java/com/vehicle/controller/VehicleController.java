package com.vehicle.controller;

import com.vehicle.entity.Vehicle;
import com.vehicle.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @PostMapping
    public ResponseEntity<Vehicle> addVehicle(@RequestBody Vehicle vehicle){
        Vehicle savedVehicle = vehicleService.addVehicle(vehicle);

        return new ResponseEntity<>(savedVehicle, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehicle> updateVehicle(@PathVariable Long id,@RequestBody Vehicle newVehicle){
        Vehicle updateVehicle = vehicleService.updateVehicle(id, newVehicle);

        return new ResponseEntity<>(updateVehicle, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteVehicle(@PathVariable Long id){
        String msg = vehicleService.deleteVehicle(id);

        return new ResponseEntity<>(msg, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> getVehicleById(@PathVariable Long id){
        Vehicle getVehicle = vehicleService.getVehicleById(id);

        return new ResponseEntity<>(getVehicle, HttpStatus.FOUND);
    }

    @GetMapping
    public ResponseEntity<List<Vehicle>> getAllVehicles(){
        List<Vehicle> getAllVehicle = vehicleService.getAllVehicles();

        return new ResponseEntity<>(getAllVehicle, HttpStatus.OK);
    }

    @GetMapping("/type/{vehicleType}")
    public ResponseEntity<List<Vehicle>> findVehiclesByType(@PathVariable String vehicleType){
        List<Vehicle> getVehicles = vehicleService.findVehiclesByType(vehicleType);

        return new ResponseEntity<>(getVehicles, HttpStatus.OK);
    }

    @GetMapping("/available")
    public ResponseEntity<List<Vehicle>> getAvailableVehicles(){
        List<Vehicle> getVehicles = vehicleService.getAvailableVehicles();

        return new ResponseEntity<>(getVehicles, HttpStatus.OK);
    }
}
