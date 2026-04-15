package com.artem.opd.consultation;

import com.artem.opd.appointment.Appointment;
import com.artem.opd.appointment.AppointmentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ConsultationService {

    private final ConsultationRepository consultationRepo;
    private final AppointmentRepository appointmentRepo;

    public ConsultationService(ConsultationRepository consultationRepo, AppointmentRepository appointmentRepo) {
        this.consultationRepo = consultationRepo;
        this.appointmentRepo = appointmentRepo;
    }

    public Consultation save(Long appointmentId, String bloodPressure, String temperature, String notes) {
        Appointment appointment = appointmentRepo.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Appointment not found: " + appointmentId));
        Consultation consultation = consultationRepo
                .findById(appointmentId)
                .filter(c -> c.getAppointment().getId().equals(appointmentId))
                .orElse(new Consultation());
        consultation.setAppointment(appointment);
        consultation.setBloodPressure(bloodPressure);
        consultation.setTemperature(temperature);
        consultation.setNotes(notes);
        return consultationRepo.save(consultation);
    }

    public Consultation markComplete(Long consultationId) {
        Consultation consultation = consultationRepo.findById(consultationId)
                .orElseThrow(() -> new RuntimeException("Consultation not found: " + consultationId));
        consultation.setCompleted(true);
        return consultationRepo.save(consultation);
    }

    public List<Consultation> completedForPatient(Long patientId) {
        return consultationRepo.findByAppointment_PatientIdAndCompleted(patientId, true);
    }
}
