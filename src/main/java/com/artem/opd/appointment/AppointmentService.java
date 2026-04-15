package com.artem.opd.appointment;

import com.artem.opd.patient.Patient;
import com.artem.opd.patient.PatientRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepo;
    private final PatientRepository patientRepo;

    public AppointmentService(AppointmentRepository appointmentRepo, PatientRepository patientRepo) {
        this.appointmentRepo = appointmentRepo;
        this.patientRepo = patientRepo;
    }

    public Appointment book(Long patientId, String doctor, LocalDateTime dateTime) {
        Patient patient = patientRepo.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found: " + patientId));
        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setDateTime(dateTime);
        return appointmentRepo.save(appointment);
    }

    public List<Appointment> listToday() {
        LocalDate today = LocalDate.now();
        return appointmentRepo.findByDateTimeBetween(
                today.atStartOfDay(), today.plusDays(1).atStartOfDay());
    }
}
