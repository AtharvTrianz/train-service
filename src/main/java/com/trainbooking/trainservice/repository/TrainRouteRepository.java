package com.trainbooking.trainservice.repository;

import com.trainbooking.trainservice.model.TrainRoute;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrainRouteRepository extends JpaRepository<TrainRoute, Long> {

    List<TrainRoute> findByTrainId(Long trainId);
}
