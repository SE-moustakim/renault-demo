package com.example.renaultdemo.service;

import com.example.renaultdemo.model.Accessoire;
import com.example.renaultdemo.repository.AccessoireRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AccessoireService {
    @Autowired
    private AccessoireRepository accessoireRepository;

    public Accessoire saveAccessoire(Accessoire accessoire) {
        return accessoireRepository.save(accessoire);
    }

    public Optional<Accessoire> getAccessoire(Long id) {
        return accessoireRepository.findById(id);
    }

    public List<Accessoire> getAccessoiresByVehicule(Long vehiculeId) {
        return accessoireRepository.findByVehiculeId(vehiculeId);
    }

    public void deleteAccessoire(Long id) {
        accessoireRepository.deleteById(id);
    }
}
