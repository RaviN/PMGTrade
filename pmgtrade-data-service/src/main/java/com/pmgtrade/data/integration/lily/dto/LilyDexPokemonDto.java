package com.pmgtrade.data.integration.lily.dto;

import java.util.Map;

public record LilyDexPokemonDto(
    String id,
    int dexNr,
    LilyDexPokemonTypeDto primaryType,
    LilyDexPokemonTypeDto secondaryType,
    Map<String, String> names,
    LilyDexPixelSpritesDto pixelSprites,
    boolean released,
    String pokemonClass
) {}