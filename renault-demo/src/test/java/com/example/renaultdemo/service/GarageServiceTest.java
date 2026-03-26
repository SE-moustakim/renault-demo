package com.example.renaultdemo.service;

import com.example.renaultdemo.model.Garage;
import com.example.renaultdemo.model.Vehicule;
import com.example.renaultdemo.repository.GarageRepository;
import com.example.renaultdemo.repository.VehiculeRepository;
import com.example.renaultdemo.event.VehiculeCreatedEventPublisher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class GarageServiceTest {
    @Mock
    private GarageRepository garageRepository;
    @Mock
    private VehiculeRepository vehiculeRepository;
    @Mock
    private VehiculeCreatedEventPublisher vehiculeCreatedEventPublisher;
    @InjectMocks
    private GarageService garageService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddVehiculeToGarage_QuotaExceeded() {
        Garage garage = new Garage();
        for (int i = 0; i < 50; i++) garage.getVehicules().add(new Vehicule());
        when(garageRepository.findById(1L)).thenReturn(Optional.of(garage));
        Vehicule vehicule = new Vehicule();
        Exception exception = assertThrows(RuntimeException.class, () -> {
            garageService.addVehiculeToGarage(1L, vehicule);
        });
        assertTrue(exception.getMessage().contains("Quota de 50 véhicules atteint"));
    }

    @Test
    void testAddVehiculeToGarage_Success() {
        Garage garage = new Garage();
        when(garageRepository.findById(1L)).thenReturn(Optional.of(garage));
        Vehicule vehicule = new Vehicule();
        when(vehiculeRepository.save(any(Vehicule.class))).thenReturn(vehicule);
        Vehicule result = garageService.addVehiculeToGarage(1L, vehicule);
        assertNotNull(result);
        verify(vehiculeCreatedEventPublisher, times(1)).publishVehiculeCreatedEvent(any(Vehicule.class));
    }
}
