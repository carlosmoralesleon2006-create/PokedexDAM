package com.example.pokedexdecarlos.Dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.example.pokedexdecarlos.Models.PokemonEntity;
import java.util.List;

@Dao
public interface PokemonDao {
    @Insert
    void insertPokemon(PokemonEntity pokemon);

    @Query("SELECT * FROM pokemons WHERE ownerId = :userId")
    List<PokemonEntity> getUserPokemons(int userId);

    @Query("SELECT SUM(baseStat) FROM pokemons WHERE ownerId = :userId")
    int getUserTotalPower(int userId);

    @Query("SELECT count(*) FROM pokemons WHERE ownerId = :userId AND apiId = :apiPokemonId")
    int countPokemonByUser(int userId, int apiPokemonId);
}