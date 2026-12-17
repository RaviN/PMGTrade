package com.pmgtrade.data;

import java.util.List;

import org.springframework.stereotype.Service;
import com.pmgtrade.data.integration.Client;
import com.pmgtrade.data.db.DBService;

@Service
public class DataSyncService {
    private final Client client;
    private final DBService dbService;

    public DataSyncService(Client client, DBService dbService) {
        this.client = client;
        this.dbService = dbService;
    }

    public void syncData() {
        System.out.println("Starting data synchronization...");

        var lastUpdated = dbService.getLastUpdatedTimestamp();

        if (lastUpdated.isAfter(java.time.LocalDateTime.now().minusDays(1))) {
            System.out.println("Data is already up-to-date, No updates needed. Last updated: " + lastUpdated);
            return;
        }
        else {
            System.out.println("Data is outdated. Last updated: " + lastUpdated);

            List<PokemonRecord> pokemonData = client.getPokemonData();
            List<EventRecord> eventData = client.getEventData();

            // Process and store the data as needed
            System.out.println("Fetched " + pokemonData.size() + " Pokémon records.");
            System.out.println("Fetched " + eventData.size() + " Event records.");

            try {
                dbService.insertUpdatePokemonRecord(pokemonData);
                // You can also implement a similar method for event data if needed
                System.out.println("Data synchronization completed successfully.");
            } catch (Exception e) {
                System.err.println("Error while inserting/updating Pokémon records: " + e.getMessage());
                e.printStackTrace();
            }
        }
        
    }
}