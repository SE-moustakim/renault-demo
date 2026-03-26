package com.example.renaultdemo.controller;

import com.example.renaultdemo.model.Vehicule;
import com.example.renaultdemo.service.VehiculeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeController {
    @Autowired
    private VehiculeService vehiculeService;

    @PostMapping
    public ResponseEntity<Vehicule> createVehicule(@RequestBody Vehicule vehicule) {
        return ResponseEntity.ok(vehiculeService.saveVehicule(vehicule));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehicule> getVehicule(@PathVariable Long id) {
        Optional<Vehicule> vehicule = vehiculeService.getVehicule(id);
        return vehicule.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/garage/{garageId}")
    public List<Vehicule> getVehiculesByGarage(@PathVariable Long garageId) {
        return vehiculeService.getVehiculesByGarage(garageId);
    }

    @GetMapping("/modele/{modele}")
    public List<Vehicule> getVehiculesByModele(@PathVariable String modele) {
        return vehiculeService.getVehiculesByModele(modele);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicule(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
        return ResponseEntity.noContent().build();
    }
}
