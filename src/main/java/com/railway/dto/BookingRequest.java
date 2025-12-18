package com.railway.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequest {
    private Long trainId;
    private String passengerName;
    private Integer passengerAge;
    private String passengerGender;
    private LocalDate journeyDate;
}
