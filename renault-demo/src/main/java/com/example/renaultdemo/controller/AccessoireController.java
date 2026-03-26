package com.example.renaultdemo.controller;

import com.example.renaultdemo.model.Accessoire;
import com.example.renaultdemo.service.AccessoireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/accessoires")
public class AccessoireController {
    @Autowired
    private AccessoireService accessoireService;

    @PostMapping
    public ResponseEntity<Accessoire> createAccessoire(@RequestBody Accessoire accessoire) {
        return ResponseEntity.ok(accessoireService.saveAccessoire(accessoire));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Accessoire> getAccessoire(@PathVariable Long id) {
        Optional<Accessoire> accessoire = accessoireService.getAccessoire(id);
        return accessoire.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/vehicule/{vehiculeId}")
    public List<Accessoire> getAccessoiresByVehicule(@PathVariable Long vehiculeId) {
        return accessoireService.getAccessoiresByVehicule(vehiculeId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccessoire(@PathVariable Long id) {
        accessoireService.deleteAccessoire(id);
        return ResponseEntity.noContent().build();
    }
}
