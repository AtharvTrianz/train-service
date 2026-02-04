package com.trainbooking.trainservice.service;

import com.trainbooking.trainservice.dto.AddTrainRequest;
import com.trainbooking.trainservice.model.Train;
import com.trainbooking.trainservice.repository.TrainRepository;
import org.springframework.stereotype.Service;

@Service
public class TrainService {

    private final TrainRepository trainRepository;

    public TrainService(TrainRepository trainRepository) {
        this.trainRepository = trainRepository;
    }

    public Train addTrain(AddTrainRequest request) {
        Train train = new Train();
        train.setTrainNumber(request.getTrainNumber());
        train.setTrainName(request.getTrainName());
        train.setActive(true);

        return trainRepository.save(train);
    }

    public Train getTrainByNumber(Long trainNumber) {
        return trainRepository.findByTrainNumber(trainNumber)
                .orElseThrow(() -> new RuntimeException("Train not found"));
    }
}
