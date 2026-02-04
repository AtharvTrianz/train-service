package com.trainbooking.trainservice.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class SeatInventoryRequest {

    private LocalDate journeyDate;

    private int sleeperSeats;
    private int ac3Seats;
    private int ac2Seats;
    private int ac1Seats;
    private int generalSeats;

    private int ladiesQuotaSeats;
    private int defenceQuotaSeats;
    private int seniorCitizenQuotaSeats;
}
