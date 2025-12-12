package com.example.pokedexdecarlos.Repositories;


import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.pokedexdecarlos.Dao.PokemonDao;
import com.example.pokedexdecarlos.Dao.UserDao;
import com.example.pokedexdecarlos.Database.AppDatabase;
import com.example.pokedexdecarlos.Models.PokemonEntity;
import com.example.pokedexdecarlos.Models.User;
import com.example.pokedexdecarlos.Network.PokeApiService;
import com.example.pokedexdecarlos.Network.PokemonApiResponse;
import com.example.pokedexdecarlos.Network.RetrofitClient;

import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PokemonRepository {

    private UserDao userDao;
    private PokemonDao pokemonDao;
    private PokeApiService apiService;

    public PokemonRepository(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        userDao = db.userDao();
        pokemonDao = db.pokemonDao();
        apiService = RetrofitClient.getService();
    }


    public User login(String username, String password) {
        return userDao.login(username, password);
    }

    public boolean register(String username, String password) {
        if (userDao.checkUserExists(username) != null) {
            return false; // Usuario ya existe
        }
        User newUser = new User(username, password);
        userDao.insertUser(newUser);
        return true;
    }

    public List<PokemonEntity> getMyPokemons(int userId) {
        return pokemonDao.getUserPokemons(userId);
    }

    public void searchRandomPokemon(int randomId, final ApiCallback<PokemonApiResponse> callback) {
        apiService.getPokemonDetail(String.valueOf(randomId)).enqueue(new Callback<PokemonApiResponse>() {
            @Override
            public void onResponse(Call<PokemonApiResponse> call, Response<PokemonApiResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Error en la API");
                }
            }
            @Override
            public void onFailure(Call<PokemonApiResponse> call, Throwable t) {
                callback.onError(t.getMessage());
            }
        });
    }

    public void savePokemon(PokemonEntity pokemon) {
        pokemonDao.insertPokemon(pokemon);
    }

    public int getTotalPower(int userId) {
        return pokemonDao.getUserTotalPower(userId);
    }

    public boolean hasPokemon(int userId, int apiId) {
        return pokemonDao.countPokemonByUser(userId, apiId) > 0;
    }

    public interface ApiCallback<T> {
        void onSuccess(T result);
        void onError(String error);
    }
}