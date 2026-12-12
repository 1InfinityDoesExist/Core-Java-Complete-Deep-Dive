package com.codivora.education.nestmates.dto;

import java.util.List;

public record NestView(
    String nestHost,
    List<String> nestMembers,
    boolean innerIsNestmate,
    boolean staticNestedIsNestmate,
    String note) {}
