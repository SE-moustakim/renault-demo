package com.example.renaultdemo.controller;

import com.example.renaultdemo.model.Garage;
import com.example.renaultdemo.model.Vehicule;
import com.example.renaultdemo.model.Accessoire;
import com.example.renaultdemo.repository.GarageRepository;
import com.example.renaultdemo.repository.VehiculeRepository;
import com.example.renaultdemo.repository.AccessoireRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/recherche")
public class RechercheController {
    @Autowired
    private GarageRepository garageRepository;
    @Autowired
    private VehiculeRepository vehiculeRepository;
    @Autowired
    private AccessoireRepository accessoireRepository;

    // Rechercher des garages par type de véhicule pris en charge
    @GetMapping("/garages/type-vehicule")
    public List<Garage> findGaragesByTypeVehicule(@RequestParam String typeCarburant) {
        List<Vehicule> vehicules = vehiculeRepository.findAll();
        List<Long> garageIds = vehicules.stream()
                .filter(v -> v.getTypeCarburant().equalsIgnoreCase(typeCarburant))
                .map(v -> v.getGarage().getId())
                .distinct()
                .collect(Collectors.toList());
        return garageRepository.findAllById(garageIds);
    }

    // Rechercher des garages ayant au moins un véhicule avec un accessoire donné
    @GetMapping("/garages/accessoire")
    public List<Garage> findGaragesByAccessoire(@RequestParam String nomAccessoire) {
        List<Accessoire> accessoires = accessoireRepository.findAll();
        List<Long> garageIds = accessoires.stream()
                .filter(a -> a.getNom().equalsIgnoreCase(nomAccessoire))
                .map(a -> a.getVehicule().getGarage().getId())
                .distinct()
                .collect(Collectors.toList());
        return garageRepository.findAllById(garageIds);
    }
}
