package com.pmgtrade.data;

public record EventRecord(
    String id,
    String name,
    String description,
    String startDate,
    String endDate
) {}