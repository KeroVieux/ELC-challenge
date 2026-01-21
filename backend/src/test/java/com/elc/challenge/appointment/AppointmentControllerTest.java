package com.elc.challenge.appointment;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AppointmentControllerTest {

    @Test
    void createAppointmentReturnsUnauthorizedWhenUserNotLoggedIn() {
        AppointmentService fakeService = new AppointmentService(null) { };
        AppointmentController controller = new AppointmentController(fakeService);

        MockHttpServletRequest request = new MockHttpServletRequest();
        AppointmentEntity payload = AppointmentEntity.builder()
                .serviceName("Haircut")
                .date(LocalDate.now())
                .timeSlot("09:00-10:00")
                .build();

        ResponseEntity<?> response = controller.createAppointment(payload, request);

        assertEquals(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build().getStatusCode(), response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void createAppointmentReturnsBadRequestWhenRequiredFieldsMissing() {
        AppointmentService fakeService = new AppointmentService(null) { };
        AppointmentController controller = new AppointmentController(fakeService);

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setAttribute("currentUserPhone", "1234567890");

        AppointmentEntity payload = AppointmentEntity.builder()
                .serviceName(null)
                .date(null)
                .timeSlot(null)
                .build();

        ResponseEntity<?> response = controller.createAppointment(payload, request);

        assertEquals(ResponseEntity.badRequest().build().getStatusCode(), response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void createAppointmentReturnsOkWithCreatedAppointmentWhenSuccessful() {
        AppointmentService fakeService = new AppointmentService(null) {
            @Override
            public AppointmentEntity create(String currentUserPhone, AppointmentEntity request) {
                return AppointmentEntity.builder()
                        .id(1L)
                        .phone(currentUserPhone)
                        .serviceName(request.getServiceName())
                        .date(request.getDate())
                        .timeSlot(request.getTimeSlot())
                        .build();
            }
        };

        AppointmentController controller = new AppointmentController(fakeService);
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setAttribute("currentUserPhone", "1234567890");

        AppointmentEntity payload = AppointmentEntity.builder()
                .serviceName("Massage")
                .date(LocalDate.of(2026, 1, 21))
                .timeSlot("14:00-15:00")
                .build();

        ResponseEntity<?> response = controller.createAppointment(payload, request);

        assertEquals(ResponseEntity.ok().build().getStatusCode(), response.getStatusCode());
        Object body = response.getBody();
        assertInstanceOf(AppointmentEntity.class, body);
        AppointmentEntity returned = (AppointmentEntity) body;
        assertEquals(1L, returned.getId());
        assertEquals("1234567890", returned.getPhone());
        assertEquals("Massage", returned.getServiceName());
    }

    @Test
    void getMyAppointmentsReturnsUnauthorizedWhenUserNotLoggedIn() {
        AppointmentService fakeService = new AppointmentService(null) { };
        AppointmentController controller = new AppointmentController(fakeService);

        MockHttpServletRequest request = new MockHttpServletRequest();

        ResponseEntity<List<AppointmentEntity>> response = controller.getMyAppointments(request);

        assertEquals(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build().getStatusCode(), response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void getMyAppointmentsReturnsListWhenUserLoggedIn() {
        AppointmentService fakeService = new AppointmentService(null) {
            @Override
            public List<AppointmentEntity> findMyAppointments(String currentUserPhone) {
                return List.of(
                        AppointmentEntity.builder().id(10L).phone(currentUserPhone).serviceName("A").date(LocalDate.now()).timeSlot("09").build(),
                        AppointmentEntity.builder().id(11L).phone(currentUserPhone).serviceName("B").date(LocalDate.now()).timeSlot("10").build()
                );
            }
        };

        AppointmentController controller = new AppointmentController(fakeService);
        MockHttpServletRequest request = new MockHttpServletRequest();
        request.setAttribute("currentUserPhone", "9876543210");

        ResponseEntity<List<AppointmentEntity>> response = controller.getMyAppointments(request);

        assertEquals(ResponseEntity.ok().build().getStatusCode(), response.getStatusCode());
        List<AppointmentEntity> list = response.getBody();
        assertNotNull(list);
        assertEquals(2, list.size());
        assertEquals("9876543210", list.getFirst().getPhone());
    }
}
