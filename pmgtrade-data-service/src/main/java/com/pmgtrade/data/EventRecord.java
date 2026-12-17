package com.pmgtrade.data;


public record EventRecord(
    String id,
    String eventType,
    String startDate,
    String endDate,
    String title,
    String imageUrl
) {}