package com.pmgtrade.data.integration.lily;

import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;

import com.pmgtrade.data.integration.Client;
import com.pmgtrade.data.PokemonRecord;
import com.pmgtrade.data.EventRecord;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.core.ParameterizedTypeReference;

import com.pmgtrade.data.integration.lily.dto.LilyDexPokemonDto;
import com.pmgtrade.data.integration.lily.dto.LilyDexEventDto;

@Component
public class LilyDexClient implements Client {
    // Implementation of the LilyDexClient class
    private static final String ROOT_URL = "https://mknepprath.github.io/lily-dex-api/";
    private static final String POKEDEX_URL = ROOT_URL + "pokedex.json";
    private static final String EVENTS_URL = ROOT_URL + "events.json";

    private static final int[] AllowedMythicalTradeableDexNumbers = { 808, 809 };
    private static final int[] DisallowedTradesDexNumbers = { 718, 890 };
    
    private final RestClient restClient;

    public LilyDexClient(RestClient restClient) {
        // Constructor logic if needed
        this.restClient = restClient;
    }

    @Override
    public List<PokemonRecord> getPokemonData() {
        var lilyMon = restClient.get().uri(POKEDEX_URL).retrieve().body(new ParameterizedTypeReference<List<LilyDexPokemonDto>>() {});
        var pokemonRecords = lilyMon.stream().map(this::convertToPokemonRecord).toList();
        return new ArrayList<PokemonRecord>(pokemonRecords);
    }

    @Override
    public List<EventRecord> getEventData() {
        var lilyEvents = restClient.get().uri(EVENTS_URL).retrieve().body(new ParameterizedTypeReference<List<LilyDexEventDto>>() {});
        var eventRecords = lilyEvents.stream().map(this::convertToEventRecord).toList();
        return new ArrayList<EventRecord>(eventRecords);
    }

    private PokemonRecord convertToPokemonRecord(LilyDexPokemonDto lilyDexPokemonDto) {
        // Conversion logic from LilyDexPokemonDto to PokemonRecord
        return new PokemonRecord(
            lilyDexPokemonDto.id(),
            lilyDexPokemonDto.dexNr(),
            TypeNormalization(lilyDexPokemonDto.primaryType().type()),
            lilyDexPokemonDto.secondaryType() != null ? TypeNormalization(lilyDexPokemonDto.secondaryType().type()) : null,
            lilyDexPokemonDto.names().getOrDefault("English", lilyDexPokemonDto.id().toString()),
            lilyDexPokemonDto.pixelSprites().image(),
            lilyDexPokemonDto.pixelSprites().shinyImage(),
            isTradeable(lilyDexPokemonDto),
            lilyDexPokemonDto.released(),
            getRegion(lilyDexPokemonDto),
            ClassNormalization(lilyDexPokemonDto.pokemonClass())
        );
    }

    private EventRecord convertToEventRecord(LilyDexEventDto lilyDexEventDto) {
        // Conversion logic from LilyDexEventDto to EventRecord
        return new EventRecord(
            lilyDexEventDto.id(),
            lilyDexEventDto.description(),
            lilyDexEventDto.startDate(),
            lilyDexEventDto.endDate(),
            lilyDexEventDto.title(),
            lilyDexEventDto.imageUrl()
        );
    }

    private boolean isTradeable(LilyDexPokemonDto lilyDexPokemonDto) {
        // Logic to determine if the Pokémon is tradeable based on LilyDexPokemonDto
        var dexNumber = lilyDexPokemonDto.dexNr();
        if (lilyDexPokemonDto.pokemonClass() != null 
            && lilyDexPokemonDto.pokemonClass().equalsIgnoreCase("MYTHICAL")
            && !(Arrays.asList(AllowedMythicalTradeableDexNumbers).contains(dexNumber))) {
            return false;
        }
        return !Arrays.stream(DisallowedTradesDexNumbers).anyMatch(n -> n == dexNumber);
    }

    private String getRegion(LilyDexPokemonDto lilyDexPokemonDto) {
        // Logic to determine the region of the Pokémon based on LilyDexPokemonDto
        var dexNumber = lilyDexPokemonDto.dexNr();
        if (dexNumber >= 1 && dexNumber <= 151) {
            return "Kanto";
        } else if (dexNumber >= 152 && dexNumber <= 251) {
            return "Johto";
        } else if (dexNumber >= 252 && dexNumber <= 386) {
            return "Hoenn";
        } else if (dexNumber >= 387 && dexNumber <= 493) {
            return "Sinnoh";
        } else if (dexNumber >= 494 && dexNumber <= 649) {
            return "Unova";
        } else if (dexNumber >= 650 && dexNumber <= 721) {
            return "Kalos";
        } else if (dexNumber >= 722 && dexNumber <= 809) {
            return "Alola";
        } else if (dexNumber >= 810 && dexNumber <= 898) {
            return "Galar";
        } else if (dexNumber >= 899 && dexNumber <= 905) {
            return "Hisui";
        } else if (dexNumber >= 906 && dexNumber <= 1008) {
            return "Paldea";
        } else {
            return "Unknown";
        }
    }

    private String TypeNormalization(String type) {
        // Logic to normalize the type string
        if (type == null) {
            return null;
        }
        return type.replace("POKEMON_TYPE_", "").toLowerCase();
    }

    private String ClassNormalization(String pokemonClass) {
        // Logic to normalize the class string
        if (pokemonClass == null) {
            return null;
        }
        return pokemonClass.replace("POKEMON_CLASS_", "").toLowerCase();
    }

}  