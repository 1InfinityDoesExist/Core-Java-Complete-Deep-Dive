package com.codivora.education.casting.service;

import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class CastingService {
  public Map<String, Object> demonstrate() {
    int source = 100;
    long widenedLong = source;
    double widenedDouble = source;

    double fraction = 3.9;
    int narrowedTruncated = (int) fraction;

    long tooBigForInt = 4_000_000_000L;
    int narrowedOverflow = (int) tooBigForInt;

    byte negativeByte = -1;
    char reinterpreted = (char) negativeByte;
    char letterFromCode = 65;

    int integerDivision = 5 / 2;
    double floatingDivision = 5.0 / 2;

    return Map.of(
        "widening",
        Map.of(
            "int", source,
            "toLong", widenedLong,
            "toDouble", widenedDouble,
            "note", "implicit and lossless"),
        "narrowingTruncation",
        Map.of(
            "double", fraction,
            "toInt", narrowedTruncated,
            "note", "explicit cast truncates toward zero, it does not round"),
        "narrowingOverflow",
        Map.of(
            "long", tooBigForInt,
            "toInt", narrowedOverflow,
            "note", "high-order bits are discarded"),
        "charUnsigned",
        Map.of(
            "byte",
            negativeByte,
            "toCharCodeUnit",
            (int) reinterpreted,
            "letterFromCode65",
            String.valueOf(letterFromCode),
            "note",
            "char is the only unsigned integer type, range 0..65535"),
        "integerDivision",
        Map.of(
            "fiveOverTwoInt", integerDivision,
            "fiveOverTwoDouble", floatingDivision,
            "note", "integer division truncates the fractional part"));
  }
}
