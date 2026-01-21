package com.elc.challenge.appointment;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<AppointmentEntity, Long> {
    boolean existsByPhoneAndServiceNameAndDateAndTimeSlot(
            String phone,
            String serviceName,
            LocalDate date,
            String timeSlot
    );

    List<AppointmentEntity> findByPhone(String phone);
}