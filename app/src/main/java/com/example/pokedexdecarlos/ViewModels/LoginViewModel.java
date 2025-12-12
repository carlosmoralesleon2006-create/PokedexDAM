package com.example.pokedexdecarlos.ViewModels;


import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.example.pokedexdecarlos.Repositories.PokemonRepository;
import com.example.pokedexdecarlos.Models.User;

public class LoginViewModel extends AndroidViewModel {
    private PokemonRepository repository;
    public MutableLiveData<User> userLoggedIn = new MutableLiveData<>();
    public MutableLiveData<String> errorMsg = new MutableLiveData<>();

    public LoginViewModel(@NonNull Application application) {
        super(application);
        repository = new PokemonRepository(application);
    }

    public void login(String username, String password) {
        User user = repository.login(username, password);
        if (user != null) {
            userLoggedIn.postValue(user);
        } else {
            errorMsg.postValue("Credenciales incorrectas");
        }
    }

    public void register(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            errorMsg.postValue("Rellena todos los campos");
            return;
        }
        boolean success = repository.register(username, password);
        if (success) {
            login(username, password);
        } else {
            errorMsg.postValue("El usuario ya existe");
        }
    }
}
