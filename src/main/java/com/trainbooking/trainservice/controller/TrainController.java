package com.trainbooking.trainservice.controller;

import com.trainbooking.trainservice.dto.AddTrainRequest;
import com.trainbooking.trainservice.model.Train;
import com.trainbooking.trainservice.service.TrainService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/trains")
public class TrainController {

    private final TrainService trainService;

    public TrainController(TrainService trainService) {
        this.trainService = trainService;
    }

    @PostMapping
    public Train addTrain(@RequestBody AddTrainRequest request) {
        return trainService.addTrain(request);
    }

    @GetMapping("/{trainNumber}")
    public Train getTrain(@PathVariable Long trainNumber) {
        return trainService.getTrainByNumber(trainNumber);
    }
}
