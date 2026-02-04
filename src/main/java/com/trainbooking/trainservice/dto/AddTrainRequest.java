package com.trainbooking.trainservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddTrainRequest {

    private Long trainNumber;
    private String trainName;
}

