package com.artem.opd.patient;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PatientService {

    private final PatientRepository repo;

    public PatientService(PatientRepository repo) { this.repo = repo; }

    public Patient add(Patient patient) { return repo.save(patient); }

    public List<Patient> list() { return repo.findAll(); }

    public List<Patient> search(String query) {
        return repo.findByNameContainingIgnoreCaseOrPhone(query, query);
    }
}
