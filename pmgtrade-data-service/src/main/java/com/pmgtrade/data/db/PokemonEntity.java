package com.pmgtrade.data.db;

import jakarta.persistence.*;

import java.time.LocalDateTime;

import com.pmgtrade.data.PokemonRecord;

@Entity
@Table(name = "pokemon")
public class PokemonEntity {
    @Id
    private String id;

    @Column(name = "number", nullable = false)
    private int number;

    @Column(name = "primary_type", nullable = false)
    private String primaryType;

    @Column(name = "secondary_type")
    private String secondaryType;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "regular_sprite")
    private String regularSprite;

    @Column(name = "shiny_sprite")
    private String shinySprite;

    @Column(name = "is_tradeable", nullable = false)
    private boolean isTradeable;

    @Column(name = "is_released", nullable = false)
    private boolean isReleased;

    @Column(name = "region")
    private String region;

    @Column(name = "category")
    private String category;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    protected PokemonEntity() {
        // Default constructor for JPA
    }

    public PokemonEntity(String id, int number, String primaryType, String secondaryType, String name,
                         String regularSprite, String shinySprite, boolean isTradeable, boolean isReleased,
                         String region, String category) {
        this.id = id;
        this.number = number;
        this.primaryType = primaryType;
        this.secondaryType = secondaryType;
        this.name = name;
        this.regularSprite = regularSprite;
        this.shinySprite = shinySprite;
        this.isTradeable = isTradeable;
        this.isReleased = isReleased;
        this.region = region;
        this.category = category;
        this.updatedAt = LocalDateTime.now();
    }

    public void updateFrom(PokemonRecord record) {
        this.number = record.number();
        this.primaryType = record.primaryType();
        this.secondaryType = record.secondaryType();
        this.name = record.name();
        this.regularSprite = record.regularSprite();
        this.shinySprite = record.shinySprite();
        this.isTradeable = record.isTradeable();
        this.isReleased = record.isReleased();
        this.region = record.region();
        this.category = record.category();
        this.updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public static PokemonRecord toRecord(PokemonEntity entity) {
        return new PokemonRecord(
            entity.id,
            entity.number,
            entity.primaryType,
            entity.secondaryType,
            entity.name,
            entity.regularSprite,
            entity.shinySprite,
            entity.isTradeable,
            entity.isReleased,
            entity.region,
            entity.category
        );
    }
}