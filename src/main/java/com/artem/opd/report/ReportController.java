package com.artem.opd.report;

import com.artem.opd.appointment.Appointment;
import com.artem.opd.appointment.AppointmentRepository;
import com.artem.opd.consultation.Consultation;
import com.artem.opd.consultation.ConsultationRepository;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final AppointmentRepository appointmentRepo;
    private final ConsultationRepository consultationRepo;

    public ReportController(AppointmentRepository appointmentRepo, ConsultationRepository consultationRepo) {
        this.appointmentRepo = appointmentRepo;
        this.consultationRepo = consultationRepo;
    }

    @GetMapping("/daily-summary")
    public DailySummary dailySummary(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        List<Appointment> appointments = appointmentRepo.findByDateTimeBetween(
                date.atStartOfDay(), date.plusDays(1).atStartOfDay());
        List<Consultation> consultations = consultationRepo.findByAppointmentIn(appointments);
        long completed = consultations.stream().filter(Consultation::isCompleted).count();
        return new DailySummary(date, appointments.size(), completed, appointments.size() - completed);
    }

    @GetMapping("/patient-history/{patientId}")
    public List<PatientHistoryItem> patientHistory(@PathVariable Long patientId) {
        List<Appointment> appointments = appointmentRepo.findByPatientIdOrderByDateTimeDesc(patientId);
        Map<Long, Consultation> consultationMap = consultationRepo.findByAppointmentIn(appointments)
                .stream().collect(Collectors.toMap(c -> c.getAppointment().getId(), c -> c));
        return appointments.stream().map(a -> {
            Consultation c = consultationMap.get(a.getId());
            return new PatientHistoryItem(
                    a.getDateTime(), a.getDoctor(),
                    c != null ? c.getBloodPressure() : null,
                    c != null ? c.getTemperature() : null,
                    c != null ? c.getNotes() : null,
                    c != null && c.isCompleted());
        }).toList();
    }
}
