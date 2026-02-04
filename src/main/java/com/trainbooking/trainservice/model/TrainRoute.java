package com.trainbooking.trainservice.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TrainRoute {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String stationName;

    private int stationOrder;

    private String arrivalTime;
    private String departureTime;

    @ManyToOne
    @JoinColumn(name = "train_id")
    private Train train;
}

