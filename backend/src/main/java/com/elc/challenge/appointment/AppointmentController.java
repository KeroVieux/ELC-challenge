package com.elc.challenge.appointment;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<AppointmentEntity> createAppointment(
            @RequestBody AppointmentEntity request,
            HttpServletRequest httpRequest) {
        String phone = (String) httpRequest.getAttribute("currentUserPhone");

        if (phone == null) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);

        if (request.getServiceName() == null || request.getDate() == null || request.getTimeSlot() == null) return ResponseEntity.badRequest().body(null);

        AppointmentEntity appointment = appointmentService.create(phone, request);

        return ResponseEntity.status(HttpStatus.OK).body(appointment);
    }

    @GetMapping
    public ResponseEntity<List<AppointmentEntity>> getMyAppointments(HttpServletRequest httpRequest) {
        String phone = (String) httpRequest.getAttribute("currentUserPhone");

        if (phone == null) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);

        List<AppointmentEntity> appointments = appointmentService.findMyAppointments(phone);

        return ResponseEntity.ok(appointments);
    }
}