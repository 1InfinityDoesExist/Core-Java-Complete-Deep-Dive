package com.codivora.education.nestmates.dto;

import java.util.List;

public record InnerStaticView(
    String innerClass,
    boolean nonStaticInnerClass,
    List<String> staticFields,
    String innerStaticConstant,
    String note) {}
