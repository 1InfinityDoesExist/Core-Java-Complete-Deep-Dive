package com.codivora.education.abstraction.domain;

public record DeliveryOutcome(String channel, int attempts, boolean delivered) {}
