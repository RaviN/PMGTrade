package com.pmgtrade.data;

public record PokemonRecord(
    String id,
    int number,
    String primaryType,
    String secondaryType,
    String name,
    String regularSprite,
    String shinySprite,
    boolean isTradeable,
    boolean isReleased,
    String region,
    String category
) {}