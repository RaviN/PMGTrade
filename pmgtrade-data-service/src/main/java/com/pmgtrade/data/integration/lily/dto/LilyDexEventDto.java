package com.pmgtrade.data.integration.lily.dto;

public record LilyDexEventDto(
    String id,
    String name,
    String description,
    String startDate,
    String endDate
) {}