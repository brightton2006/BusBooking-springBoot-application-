package com.busbooking.repository;

import com.busbooking.models.PaymentRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * JPA Repository for PaymentRecord entity.
 * Replaces flat file read/write in FileUtil for payments.txt
 */
@Repository
public interface PaymentRepository extends JpaRepository<PaymentRecord, String> {
}
