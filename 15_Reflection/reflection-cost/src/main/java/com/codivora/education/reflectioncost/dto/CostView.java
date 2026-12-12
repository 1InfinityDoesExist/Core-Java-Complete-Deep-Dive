package com.codivora.education.reflectioncost.dto;

import java.util.List;

public record CostView(long iterations, List<CostRow> results, long checksum, String note) {}
