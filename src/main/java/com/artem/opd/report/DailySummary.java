package com.artem.opd.report;

import java.time.LocalDate;

public record DailySummary(LocalDate date, int totalAppointments, long completed, long pending) {}
