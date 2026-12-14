package com.pmgtrade.data.integration;

import java.util.List;

import com.pmgtrade.data.EventRecord;
import com.pmgtrade.data.PokemonRecord;

public interface Client {
    
    List<PokemonRecord> getPokemonData();
    List<EventRecord> getEventData();
}