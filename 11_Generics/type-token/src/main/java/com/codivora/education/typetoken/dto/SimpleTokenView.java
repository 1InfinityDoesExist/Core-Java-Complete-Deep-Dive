package com.codivora.education.typetoken.dto;

import java.util.List;

public record SimpleTokenView(
    String token, List<String> matchedValues, long skippedValues, String note) {}
