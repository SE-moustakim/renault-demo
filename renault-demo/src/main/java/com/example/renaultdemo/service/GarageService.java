package com.example.renaultdemo.service;

import com.example.renaultdemo.model.Garage;
import com.example.renaultdemo.model.Vehicule;
import com.example.renaultdemo.repository.GarageRepository;
import com.example.renaultdemo.repository.VehiculeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.renaultdemo.event.VehiculeCreatedEventPublisher;
import java.util.Optional;

@Service
public class GarageService {
    private static final int MAX_VEHICULES = 50;

    @Autowired
    private GarageRepository garageRepository;
    @Autowired
    private VehiculeRepository vehiculeRepository;
    @Autowired
    private VehiculeCreatedEventPublisher vehiculeCreatedEventPublisher;

    public Garage saveGarage(Garage garage) {
        return garageRepository.save(garage);
    }

    public Optional<Garage> getGarage(Long id) {
        return garageRepository.findById(id);
    }

    public Page<Garage> getAllGarages(Pageable pageable) {
        return garageRepository.findAll(pageable);
    }

    public void deleteGarage(Long id) {
        garageRepository.deleteById(id);
    }

    @Transactional
    public Vehicule addVehiculeToGarage(Long garageId, Vehicule vehicule) {
        Garage garage = garageRepository.findById(garageId)
                .orElseThrow(() -> new RuntimeException("Garage not found"));
        if (garage.getVehicules().size() >= MAX_VEHICULES) {
            throw new RuntimeException("Quota de 50 véhicules atteint pour ce garage");
        }
        vehicule.setGarage(garage);
        garage.getVehicules().add(vehicule);
        garageRepository.save(garage);
        Vehicule savedVehicule = vehiculeRepository.save(vehicule);
        vehiculeCreatedEventPublisher.publishVehiculeCreatedEvent(savedVehicule);
        return savedVehicule;
    }

    
}
