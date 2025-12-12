package com.example.pokedexdecarlos;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.example.pokedexdecarlos.R;
import com.example.pokedexdecarlos.ViewModels.LoginViewModel;

public class LoginActivity extends AppCompatActivity {
    private LoginViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        viewModel = new ViewModelProvider(this).get(LoginViewModel.class);
        EditText etUser = findViewById(R.id.etUsername);
        EditText etPass = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnRegister = findViewById(R.id.btnRegister);

        btnLogin.setOnClickListener(v ->
                viewModel.login(etUser.getText().toString(), etPass.getText().toString()));

        btnRegister.setOnClickListener(v ->
                viewModel.register(etUser.getText().toString(), etPass.getText().toString()));


        viewModel.userLoggedIn.observe(this, user -> {
            Intent intent = new Intent(LoginActivity.this, PokemonListActivity.class);
            intent.putExtra("USER_ID", user.getId());
            startActivity(intent);
            finish();
        });

        viewModel.errorMsg.observe(this, msg ->
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show());
    }
}