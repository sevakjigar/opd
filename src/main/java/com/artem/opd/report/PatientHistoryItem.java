package com.artem.opd.report;

import java.time.LocalDateTime;

public record PatientHistoryItem(
        LocalDateTime date,
        String doctor,
        String bloodPressure,
        String temperature,
        String notes,
        boolean completed) {}
