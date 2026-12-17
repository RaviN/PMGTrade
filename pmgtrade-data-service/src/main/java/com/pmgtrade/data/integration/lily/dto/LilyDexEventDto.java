package com.pmgtrade.data.integration.lily.dto;


public record LilyDexEventDto(
    String id,
    String description,
    String startDate,
    String endDate,
    String title,
    String imageUrl
) {}