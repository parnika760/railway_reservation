package com.railway.repository;

import com.railway.model.Train;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface TrainRepository extends JpaRepository<Train, Long> {
    Optional<Train> findByTrainNumber(String trainNumber);
    List<Train> findBySourceStationAndDestinationStationAndJourneyDate(
        String sourceStation, String destinationStation, LocalDate journeyDate);
    List<Train> findBySourceStationAndDestinationStation(
        String sourceStation, String destinationStation);
    List<Train> findByJourneyDateAndStatus(LocalDate journeyDate, String status);
}
