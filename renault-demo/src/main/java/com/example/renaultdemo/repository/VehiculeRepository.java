package com.example.renaultdemo.repository;

import com.example.renaultdemo.model.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {
    List<Vehicule> findByGarageId(Long garageId);
    List<Vehicule> findByModele(String modele);
}
