package com.example.renaultdemo.model;

import jakarta.persistence.Embeddable;
import lombok.Data;
import java.time.LocalTime;

@Embeddable
@Data
public class OpeningTime {
    private LocalTime startTime;
    private LocalTime endTime;

    // Lombok génère getters, setters, equals, hashCode
}