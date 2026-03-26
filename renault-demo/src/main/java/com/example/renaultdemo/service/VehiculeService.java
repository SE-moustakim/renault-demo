package com.example.renaultdemo.service;

import com.example.renaultdemo.model.Vehicule;
import com.example.renaultdemo.repository.VehiculeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class VehiculeService {
    @Autowired
    private VehiculeRepository vehiculeRepository;

    public Vehicule saveVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    public Optional<Vehicule> getVehicule(Long id) {
        return vehiculeRepository.findById(id);
    }

    public List<Vehicule> getVehiculesByGarage(Long garageId) {
        return vehiculeRepository.findByGarageId(garageId);
    }

    public List<Vehicule> getVehiculesByModele(String modele) {
        return vehiculeRepository.findByModele(modele);
    }

    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }
}
