package com.example.renaultdemo.event;

import com.example.renaultdemo.model.Vehicule;
import org.springframework.context.ApplicationEvent;

public class VehiculeCreatedEvent extends ApplicationEvent {
    private final Vehicule vehicule;

    public VehiculeCreatedEvent(Object source, Vehicule vehicule) {
        super(source);
        this.vehicule = vehicule;
    }

    public Vehicule getVehicule() {
        return vehicule;
    }
}
