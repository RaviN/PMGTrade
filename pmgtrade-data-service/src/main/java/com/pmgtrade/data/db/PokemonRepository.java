package com.pmgtrade.data.db;

import java.util.List;

import com.pmgtrade.data.db.PokemonEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PokemonRepository extends JpaRepository<PokemonEntity, String> {
    // Additional query methods can be defined here if needed
    List<PokemonEntity> findByRegion(String region);

    List<PokemonEntity> findByPrimaryTypeOrSecondaryType(
        String primaryType,
        String secondaryType
    );

    List<PokemonEntity> findByIsReleased(boolean isReleased);

    List<PokemonEntity> findByIsTradeable(boolean isTradeable);

    List<PokemonEntity> findByCategory(String category);

    List<PokemonEntity> findByPrimaryTypeAndSecondaryType(
        String primaryType,
        String secondaryType
    );
}