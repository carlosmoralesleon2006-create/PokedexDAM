package com.example.pokedexdecarlos.ViewModels;


import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import com.example.pokedexdecarlos.Repositories.PokemonRepository;
import com.example.pokedexdecarlos.Models.PokemonEntity;
import com.example.pokedexdecarlos.Network.PokemonApiResponse;

import java.util.Random;

public class GameViewModel extends AndroidViewModel {

    private PokemonRepository repository;

    public MutableLiveData<PokemonApiResponse> wildPokemon = new MutableLiveData<>();
    public MutableLiveData<String> errorMessage = new MutableLiveData<>();
    public MutableLiveData<String> captureStatus = new MutableLiveData<>();
    public MutableLiveData<Boolean> canCapture = new MutableLiveData<>();
    private int currentUserId = -1;

    public GameViewModel(@NonNull Application application) {
        super(application);
        repository = new PokemonRepository(application);
    }

    public void setCurrentUserId(int id) { this.currentUserId = id; }

    public void searchRandom() {
        int randomId = new Random().nextInt(898) + 1;

        repository.searchRandomPokemon(randomId, new PokemonRepository.ApiCallback<PokemonApiResponse>() {
            @Override
            public void onSuccess(PokemonApiResponse result) {
                wildPokemon.postValue(result);
                checkCaptureRules(result);
            }

            @Override
            public void onError(String error) {
                errorMessage.postValue(error);
            }
        });
    }

    private void checkCaptureRules(PokemonApiResponse wildPoke) {
        if (currentUserId == -1) return;

        boolean alreadyHasIt = repository.hasPokemon(currentUserId, wildPoke.id);
        if (alreadyHasIt) {
            captureStatus.postValue("¡Ya tienes este Pokémon!");
            canCapture.postValue(false);
            return;
        }

        int userTotalPower = repository.getTotalPower(currentUserId);

        int wildPower = 0;
        if (wildPoke.stats != null && !wildPoke.stats.isEmpty()) {
            wildPower = wildPoke.stats.get(0).baseStat;
        }

        if (userTotalPower == 0) {
            canCapture.postValue(true);
            captureStatus.postValue("¡Es tu primer Pokémon! Puedes capturarlo.");
        } else if (userTotalPower >= wildPower) {
            canCapture.postValue(true);
            captureStatus.postValue("¡Eres fuerte! Puedes capturarlo.");
        } else {
            canCapture.postValue(false);
            captureStatus.postValue("Es demasiado fuerte (" + wildPower + " vs tu " + userTotalPower + ")");
        }
    }

    public void captureCurrentPokemon() {
        PokemonApiResponse wild = wildPokemon.getValue();
        if (wild != null && Boolean.TRUE.equals(canCapture.getValue())) {

            int power = (wild.stats != null && !wild.stats.isEmpty()) ? wild.stats.get(0).baseStat : 0;
            String type = (wild.types != null && !wild.types.isEmpty()) ? wild.types.get(0).type.name : "normal";
            String image = (wild.sprites != null) ? wild.sprites.frontDefault : "";

            PokemonEntity newPokemon = new PokemonEntity(
                    wild.id,
                    wild.name,
                    power,
                    image,
                    type,
                    currentUserId
            );

            repository.savePokemon(newPokemon);
            captureStatus.postValue("¡Capturado exitosamente!");
            canCapture.postValue(false);
        }
    }
}