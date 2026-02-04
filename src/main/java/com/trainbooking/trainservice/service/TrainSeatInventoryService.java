package com.trainbooking.trainservice.service;

import com.trainbooking.trainservice.dto.SeatInventoryRequest;
import com.trainbooking.trainservice.model.Train;
import com.trainbooking.trainservice.model.TrainSeatInventory;
import com.trainbooking.trainservice.repository.TrainSeatInventoryRepository;
import org.springframework.stereotype.Service;

@Service
public class TrainSeatInventoryService {

    private final TrainSeatInventoryRepository repository;
    private final TrainService trainService;

    public TrainSeatInventoryService(
            TrainSeatInventoryRepository repository,
            TrainService trainService) {
        this.repository = repository;
        this.trainService = trainService;
    }

    public TrainSeatInventory addInventory(Long trainNumber,
                                           SeatInventoryRequest request) {

        Train train = trainService.getTrainByNumber(trainNumber);

        TrainSeatInventory inventory = new TrainSeatInventory();
        inventory.setTrain(train);
        inventory.setJourneyDate(request.getJourneyDate());

        inventory.setSleeperSeats(request.getSleeperSeats());
        inventory.setAc3Seats(request.getAc3Seats());
        inventory.setAc2Seats(request.getAc2Seats());
        inventory.setAc1Seats(request.getAc1Seats());
        inventory.setGeneralSeats(request.getGeneralSeats());

        inventory.setLadiesQuotaSeats(request.getLadiesQuotaSeats());
        inventory.setDefenceQuotaSeats(request.getDefenceQuotaSeats());
        inventory.setSeniorCitizenQuotaSeats(request.getSeniorCitizenQuotaSeats());

        return repository.save(inventory);
    }
}

