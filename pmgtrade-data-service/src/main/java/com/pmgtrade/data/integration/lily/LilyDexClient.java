package com.pmgtrade.data.integration.lily;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import com.pmgtrade.data.integration.lily.dto;

@Component
public class LilyDexClient implements Client {
    // Implementation of the LilyDexClient class
    private static final String ROOT_URL = "https://mknepprath.github.io/lily-dex-api/";
    private static final String POKEDEX_URL = ROOT_URL + "pokedex.json";
    private static final String EVENTS_URL = ROOT_URL + "events.json";
    private final RestClient restClient;

    public LilyDexClient(RestClient restClient) {
        // Constructor logic if needed
        this.restClient = restClient;
    }

    @Override
    public String getPokemonData() {
        return restClient.get().uri(POKEDEX_URL).retrieve().body(String.class);
    }

    @Override
    public String getEventData() {
        return restClient.get().uri(EVENTS_URL).retrieve().body(String.class);
    }
}  