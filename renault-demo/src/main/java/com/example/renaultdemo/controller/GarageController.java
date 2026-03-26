package com.example.renaultdemo.controller;

import com.example.renaultdemo.model.Garage;
import com.example.renaultdemo.model.Vehicule;
import com.example.renaultdemo.service.GarageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/garages")
public class GarageController {
    @Autowired
    private GarageService garageService;

    @PostMapping
    public ResponseEntity<Garage> createGarage(@RequestBody Garage garage) {
        return ResponseEntity.ok(garageService.saveGarage(garage));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Garage> getGarage(@PathVariable Long id) {
        Optional<Garage> garage = garageService.getGarage(id);
        return garage.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public Page<Garage> getAllGarages(@RequestParam(defaultValue = "0") int page,
                                      @RequestParam(defaultValue = "10") int size,
                                      @RequestParam(defaultValue = "name") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return garageService.getAllGarages(pageable);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGarage(@PathVariable Long id) {
        garageService.deleteGarage(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{garageId}/vehicules")
    public ResponseEntity<Vehicule> addVehiculeToGarage(@PathVariable Long garageId, @RequestBody Vehicule vehicule) {
        return ResponseEntity.ok(garageService.addVehiculeToGarage(garageId, vehicule));
    }

   
}
