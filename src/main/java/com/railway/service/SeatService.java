package com.railway.service;

import com.railway.model.Seat;
import com.railway.model.Train;
import com.railway.repository.SeatRepository;
import com.railway.repository.TrainRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SeatService {

    private final SeatRepository seatRepository;
    private final TrainRepository trainRepository;

    public List<Seat> getAvailableSeats(Long trainId) {
        Train train = trainRepository.findById(trainId)
                .orElseThrow(() -> new RuntimeException("Train not found"));
        return seatRepository.findByTrainAndIsAvailable(train, true);
    }

    public List<Seat> getAllSeats(Long trainId) {
        Train train = trainRepository.findById(trainId)
                .orElseThrow(() -> new RuntimeException("Train not found"));
        return seatRepository.findByTrain(train);
    }

    public Long getAvailableSeatsCount(Long trainId) {
        Train train = trainRepository.findById(trainId)
                .orElseThrow(() -> new RuntimeException("Train not found"));
        return seatRepository.countByTrainAndIsAvailable(train, true);
    }
}
