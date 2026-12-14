package com.pmgtrade.data;

public record PokemonRecord(
    String id,
    int number,
    PokemonType primaryType,
    PokemonType secondaryType,
    String name,
    String regularSprite,
    String shinySprite
) {}

public record PokemonType(
    String id
) {}