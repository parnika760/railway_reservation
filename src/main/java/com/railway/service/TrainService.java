package com.railway.service;

import com.railway.model.Train;
import com.railway.repository.TrainRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TrainService {

    private final TrainRepository trainRepository;

    public List<Train> searchTrains(String source, String destination, LocalDate date) {
        if (date != null) {
            return trainRepository.findBySourceStationAndDestinationStationAndJourneyDate(
                    source, destination, date);
        } else {
            return trainRepository.findBySourceStationAndDestinationStation(source, destination);
        }
    }

    public Train getTrainById(Long id) {
        return trainRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Train not found with id: " + id));
    }

    public List<Train> getAllTrains() {
        return trainRepository.findAll();
    }

    @Transactional
    public void updateSeatAvailability(Long trainId, int seats) {
        Train train = getTrainById(trainId);
        train.setAvailableSeats(train.getAvailableSeats() - seats);
        trainRepository.save(train);
    }

    @Transactional
    public void releaseSeat(Long trainId) {
        Train train = getTrainById(trainId);
        train.setAvailableSeats(train.getAvailableSeats() + 1);
        trainRepository.save(train);
    }
}
