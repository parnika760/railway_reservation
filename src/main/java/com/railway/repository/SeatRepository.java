package com.railway.repository;

import com.railway.model.Seat;
import com.railway.model.Train;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByTrain(Train train);
    List<Seat> findByTrainAndIsAvailable(Train train, Boolean isAvailable);
    Optional<Seat> findByTrainAndSeatNumber(Train train, String seatNumber);
    Long countByTrainAndIsAvailable(Train train, Boolean isAvailable);
}
