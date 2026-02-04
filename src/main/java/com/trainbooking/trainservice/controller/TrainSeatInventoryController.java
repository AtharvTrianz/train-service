package com.trainbooking.trainservice.controller;

import com.trainbooking.trainservice.dto.SeatInventoryRequest;
import com.trainbooking.trainservice.model.TrainSeatInventory;
import com.trainbooking.trainservice.service.TrainSeatInventoryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/trains/{trainNumber}/inventory")
public class TrainSeatInventoryController {

    private final TrainSeatInventoryService service;

    public TrainSeatInventoryController(TrainSeatInventoryService service) {
        this.service = service;
    }

    @PostMapping
    public TrainSeatInventory addInventory(
            @PathVariable Long trainNumber,
            @RequestBody SeatInventoryRequest request) {

        return service.addInventory(trainNumber, request);
    }
}
