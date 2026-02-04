package com.trainbooking.trainservice.repository;

import com.trainbooking.trainservice.model.TrainSeatInventory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface TrainSeatInventoryRepository
        extends JpaRepository<TrainSeatInventory, Long> {

    Optional<TrainSeatInventory> findByTrainTrainNumberAndJourneyDate(
            Long trainNumber, LocalDate journeyDate);
}
