package com.trainbooking.trainservice.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TrainSeatInventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate journeyDate;

    private int sleeperSeats;
    private int ac3Seats;
    private int ac2Seats;
    private int ac1Seats;
    private int generalSeats;

    private int ladiesQuotaSeats;
    private int defenceQuotaSeats;
    private int seniorCitizenQuotaSeats;

    @ManyToOne
    @JoinColumn(name = "train_id")
    private Train train;
}
