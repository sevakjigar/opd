package com.artem.opd.consultation;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/consultations")
public class ConsultationController {

    private final ConsultationService service;

    public ConsultationController(ConsultationService service) { this.service = service; }

    @PostMapping
    public Consultation save(@RequestParam Long appointmentId,
                             @RequestParam String bloodPressure,
                             @RequestParam String temperature,
                             @RequestParam String notes) {
        return service.save(appointmentId, bloodPressure, temperature, notes);
    }

    @PatchMapping("/{id}/complete")
    public Consultation markComplete(@PathVariable Long id) {
        return service.markComplete(id);
    }

    @GetMapping("/patient/{patientId}")
    public List<Consultation> completedForPatient(@PathVariable Long patientId) {
        return service.completedForPatient(patientId);
    }
}
