package com.railway.repository;

import com.railway.model.Payment;
import com.railway.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByTransactionId(String transactionId);
    List<Payment> findByUser(User user);
    List<Payment> findByUserOrderByPaymentDateDesc(User user);
    List<Payment> findByUserId(Long userId);
    Optional<Payment> findByBookingId(Long bookingId);
}
