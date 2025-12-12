package com.example.pokedexdecarlos.Network;


import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface PokeApiService {
    @GET("pokemon/{id}")
    Call<PokemonApiResponse> getPokemonDetail(@Path("id") String idOrName);
}