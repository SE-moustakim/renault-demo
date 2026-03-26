package com.example.renaultdemo.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.*;

@Entity
@Data
public class Vehicule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String brand;
    @Column(nullable = false)
    private int anneeFabrication;
    @Column(nullable = false)
    private String typeCarburant;
    @Column(nullable = false)
    private String modele;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "garage_id")
    private Garage garage;

    @OneToMany(mappedBy = "vehicule", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Accessoire> accessoires = new ArrayList<>();

    // Lombok génère getters, setters, equals, hashCode
}