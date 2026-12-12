package com.codivora.education.abstraction.dto;

import com.codivora.education.abstraction.domain.DeliveryOutcome;
import java.util.List;

public record AbstractionView(
    DeliveryOutcome outcome,
    List<Long> backoffSchedule,
    String trace,
    List<CapabilityRow> comparison,
    String guidance) {}
