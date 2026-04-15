package com.artem.opd.consultation;

import com.artem.opd.appointment.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ConsultationRepository extends JpaRepository<Consultation, Long> {
    List<Consultation> findByAppointment_PatientIdAndCompleted(Long patientId, boolean completed);
    List<Consultation> findByAppointmentIn(List<Appointment> appointments);
}
