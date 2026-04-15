package com.artem.opd.patient;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) { this.service = service; }

    @PostMapping
    public Patient add(@RequestBody Patient patient) { return service.add(patient); }

    @GetMapping
    public List<Patient> list() { return service.list(); }

    @GetMapping("/search")
    public List<Patient> search(@RequestParam String query) { return service.search(query); }
}
