package com.pmgtrade.data.graphql;

import com.pmgtrade.data.PokemonRecord;
import com.pmgtrade.data.db.DBService;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class PokemonGraphQLController {
    private final DBService dbService;

    public PokemonGraphQLController(DBService dbService) {
        this.dbService = dbService;
    }

    @QueryMapping
    public PokemonRecord pokemonById(@Argument String id) {
        return dbService.getPokemonById(id);
    }

    @QueryMapping
    public java.util.List<PokemonRecord> pokemonByRegion(@Argument String region) {
        return dbService.getPokemonByRegion(region);
    }

    @QueryMapping
    public java.util.List<PokemonRecord> pokemonByType(@Argument String type) {
        return dbService.getPokemonByType(type);
    }

}