package com.trainbooking.trainservice.repository;

import com.trainbooking.trainservice.model.Train;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TrainRepository extends JpaRepository<Train, Long> {

    Optional<Train> findByTrainNumber(Long trainNumber);
}
