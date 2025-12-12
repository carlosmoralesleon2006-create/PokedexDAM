package com.example.pokedexdecarlos.Models;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

import static androidx.room.ForeignKey.CASCADE;

@Entity(tableName = "pokemons",
        foreignKeys = @ForeignKey(entity = User.class,
                parentColumns = "id",
                childColumns = "ownerId",
                onDelete = CASCADE))
public class PokemonEntity {
    @PrimaryKey(autoGenerate = true)
    private int id;

    private int apiId;
    private String name;
    private int baseStat;
    private String imageUrl;
    private String type;

    private int ownerId;


    public PokemonEntity(int apiId, String name, int baseStat, String imageUrl, String type, int ownerId) {
        this.apiId = apiId;
        this.name = name;
        this.baseStat = baseStat;
        this.imageUrl = imageUrl;
        this.type = type;
        this.ownerId = ownerId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getApiId() { return apiId; }
    public void setApiId(int apiId) { this.apiId = apiId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getBaseStat() { return baseStat; }
    public void setBaseStat(int baseStat) { this.baseStat = baseStat; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public int getOwnerId() { return ownerId; }
    public void setOwnerId(int ownerId) { this.ownerId = ownerId; }
}