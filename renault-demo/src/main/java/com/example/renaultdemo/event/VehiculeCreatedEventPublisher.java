package com.example.renaultdemo.event;

import com.example.renaultdemo.model.Vehicule;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class VehiculeCreatedEventPublisher {
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    public void publishVehiculeCreatedEvent(Vehicule vehicule) {
        VehiculeCreatedEvent event = new VehiculeCreatedEvent(this, vehicule);
        applicationEventPublisher.publishEvent(event);
    }
}
