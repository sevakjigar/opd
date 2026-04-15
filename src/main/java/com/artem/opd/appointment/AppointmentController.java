package com.artem.opd.appointment;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) { this.service = service; }

    @PostMapping
    public Appointment book(@RequestParam Long patientId,
                            @RequestParam String doctor,
                            @RequestParam LocalDateTime dateTime) {
        return service.book(patientId, doctor, dateTime);
    }

    @GetMapping("/today")
    public List<Appointment> today() { return service.listToday(); }
}
