package com.elc.challenge.appointment;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
class AppointmentService {

    private final AppointmentRepository appointmentRepository;

    @Transactional
    public AppointmentEntity create(String currentUserPhone, AppointmentEntity request) {
        boolean exists = appointmentRepository.existsByPhoneAndServiceNameAndDateAndTimeSlot(
                currentUserPhone,
                request.getServiceName(),
                request.getDate(),
                request.getTimeSlot()
        );

        if (exists) {
            throw new IllegalArgumentException("Data consistency");
        }

        AppointmentEntity appointment = AppointmentEntity.builder()
                .phone(currentUserPhone)
                .serviceName(request.getServiceName())
                .date(request.getDate())
                .timeSlot(request.getTimeSlot())
                .build();

        return appointmentRepository.save(appointment);
    }

    public List<AppointmentEntity> findMyAppointments(String currentUserPhone) {
        return appointmentRepository.findByPhone(currentUserPhone);
    }
}
