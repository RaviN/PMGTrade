package com.pmgtrade.data;

import java.util.List;

import org.springframework.stereotype.Service;
import com.pmgtrade.data.integration.Client;

@Service
public class DataSyncService {
    private final Client client;

    public DataSyncService(Client client) {
        this.client = client;
    }

    public void syncData() {
        List<PokemonRecord> pokemonData = client.getPokemonData();
        List<EventRecord> eventData = client.getEventData();

        // Process and store the data as needed
        System.out.println("Fetched " + pokemonData.size() + " Pokémon records.");
        System.out.println("Fetched " + eventData.size() + " Event records.");

        System.out.println(pokemonData.get(808));
    }
}