package com.pmgtrade.data.db;

import java.util.List;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import com.pmgtrade.data.PokemonRecord;
import com.pmgtrade.data.db.PokemonRepository;

@Service
public class DBService {
    private final PokemonRepository pokemonRepository;

    public DBService(PokemonRepository pokemonRepository) {
        this.pokemonRepository = pokemonRepository;
    }


    @Transactional
    public void insertUpdatePokemonRecord(List<PokemonRecord> pokemonRecords) {
        // Placeholder for inserting or updating a Pokemon record in the database.
        // Actual implementation would involve database operations.
        for (PokemonRecord record : pokemonRecords) {
            // Here you would typically convert the PokemonRecord to an entity and save it using the repository.
            // For example:
            var entity = this.pokemonRepository.findById(record.id())
                .orElseGet(() -> new PokemonEntity(record.id(), record.number(), record.primaryType(), record.secondaryType(), record.name(), record.regularSprite(),
                record.shinySprite(), record.isTradeable(), record.isReleased(), record.region(), record.category()));

            entity.updateFrom(record);

            pokemonRepository.save(entity);
            System.out.println("Inserted/Updated Pokémon record: " + record.name());
        }
    }

    @Transactional
    public LocalDateTime getLastUpdatedTimestamp() {
        // Placeholder for retrieving the last updated timestamp from the database.
        // Actual implementation would involve querying the database.
        return this.pokemonRepository.findAll().stream()
                .map(PokemonEntity::getUpdatedAt)
                .max(LocalDateTime::compareTo)
                .orElse(LocalDateTime.now().minusDays(1)); // Default to 1 day ago if no records exist
    }

    @Transactional
    public PokemonRecord getPokemonById(String id) {
        var entity = this.pokemonRepository.findById(id);
        return entity.map(PokemonEntity::toRecord).orElse(null);
    }

    @Transactional
    public List<PokemonRecord> getPokemonByRegion(String region) {
        var entities = this.pokemonRepository.findByRegion(region);
        return entities.stream().map(PokemonEntity::toRecord).toList();
    }

    @Transactional
    public List<PokemonRecord> getPokemonByType(String type) {
        var entities = this.pokemonRepository.findByPrimaryTypeOrSecondaryType(type, type);
        return entities.stream().map(PokemonEntity::toRecord).toList();
    }

    @Transactional
    public List<PokemonRecord> getPokemonByReleased(boolean isReleased) {
        var entities = this.pokemonRepository.findByIsReleased(isReleased);
        return entities.stream().map(PokemonEntity::toRecord).toList();
    }

    @Transactional
    public List<PokemonRecord> getPokemonByIsTradeable(boolean isTradeable) {
        var entities = this.pokemonRepository.findByIsTradeable(isTradeable);
        return entities.stream().map(PokemonEntity::toRecord).toList();
    }

    @Transactional
    public List<PokemonRecord> getPokemonByClass(String pokemonClass) {
        var entities = this.pokemonRepository.findByCategory(pokemonClass);
        return entities.stream().map(PokemonEntity::toRecord).toList();
    }
    
    @Transactional
    public List<PokemonRecord> getPokemonByDualType(String primaryType, String secondaryType) {
        var entities = this.pokemonRepository.findByPrimaryTypeAndSecondaryType(primaryType, secondaryType);
        return entities.stream().map(PokemonEntity::toRecord).toList();   
    }

}