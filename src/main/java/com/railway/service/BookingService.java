package com.railway.service;

import com.railway.dto.BookingRequest;
import com.railway.model.*;
import com.railway.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final TrainRepository trainRepository;
    private final UserRepository userRepository;
    private final SeatRepository seatRepository;
    private final PaymentService paymentService;

    @Transactional
    public Booking createBooking(BookingRequest request, String userEmail) {
        // Get user
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Get train
        Train train = trainRepository.findById(request.getTrainId())
                .orElseThrow(() -> new RuntimeException("Train not found"));

        // Check seat availability
        if (train.getAvailableSeats() <= 0) {
            throw new RuntimeException("No seats available");
        }

        // Find an available seat
        Seat availableSeat = seatRepository.findByTrainAndIsAvailable(train, true)
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No seats available"));

        // Create booking
        Booking booking = new Booking();
        booking.setPnr(generatePNR());
        booking.setUser(user);
        booking.setTrain(train);
        booking.setPassengerName(request.getPassengerName());
        booking.setPassengerAge(request.getPassengerAge());
        booking.setPassengerGender(request.getPassengerGender());
        booking.setSeatNumber(availableSeat.getSeatNumber());
        booking.setJourneyDate(request.getJourneyDate());
        booking.setBookingStatus("CONFIRMED");
        booking.setTotalFare(train.getFare());
        booking.setBookingDate(LocalDateTime.now());

        booking = bookingRepository.save(booking);

        // Update seat
        availableSeat.setIsAvailable(false);
        availableSeat.setBooking(booking);
        seatRepository.save(availableSeat);

        // Update train availability
        train.setAvailableSeats(train.getAvailableSeats() - 1);
        trainRepository.save(train);

        // Create payment
        paymentService.createPayment(booking, user);

        return booking;
    }

    public List<Booking> getUserBookings(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return bookingRepository.findByUserOrderByBookingDateDesc(user);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public List<Booking> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    public Booking getBookingByPnr(String pnr) {
        return bookingRepository.findByPnr(pnr)
                .orElseThrow(() -> new RuntimeException("Booking not found with PNR: " + pnr));
    }

    @Transactional
    public void cancelBooking(Long bookingId, String userEmail) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        // Verify user owns this booking
        if (!booking.getUser().getEmail().equals(userEmail)) {
            throw new RuntimeException("Unauthorized to cancel this booking");
        }

        // Check if already cancelled
        if ("CANCELLED".equals(booking.getBookingStatus())) {
            throw new RuntimeException("Booking already cancelled");
        }

        // Update booking status
        booking.setBookingStatus("CANCELLED");
        bookingRepository.save(booking);

        // Release seat
        Seat seat = seatRepository.findByTrainAndSeatNumber(booking.getTrain(), booking.getSeatNumber())
                .orElseThrow(() -> new RuntimeException("Seat not found"));
        seat.setIsAvailable(true);
        seat.setBooking(null);
        seatRepository.save(seat);

        // Update train availability
        Train train = booking.getTrain();
        train.setAvailableSeats(train.getAvailableSeats() + 1);
        trainRepository.save(train);

        // Process refund
        paymentService.processRefund(booking);
    }

    private String generatePNR() {
        Random random = new Random();
        StringBuilder pnr = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            pnr.append(random.nextInt(10));
        }
        return pnr.toString();
    }
}
