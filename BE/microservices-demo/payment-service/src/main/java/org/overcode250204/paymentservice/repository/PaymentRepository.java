package org.overcode250204.paymentservice.repository;


import org.overcode250204.paymentservice.entities.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface PaymentRepository extends JpaRepository<PaymentEntity, UUID> {
    Optional<PaymentEntity> findByOrderNo(String orderNo);
    Optional<PaymentEntity> findByToken(String token);
}
