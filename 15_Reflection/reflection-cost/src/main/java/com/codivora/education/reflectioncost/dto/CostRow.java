package com.codivora.education.reflectioncost.dto;

public record CostRow(String strategy, double nanosPerCall, double relativeToDirect) {}
