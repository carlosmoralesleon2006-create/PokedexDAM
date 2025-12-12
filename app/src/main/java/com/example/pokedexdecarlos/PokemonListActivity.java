package com.example.pokedexdecarlos;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.pokedexdecarlos.R;
import com.example.pokedexdecarlos.Repositories.PokemonRepository;
import com.example.pokedexdecarlos.Models.PokemonEntity;
import java.util.List;

public class PokemonListActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private PokemonRepository repository;
    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pokemon_list);

        userId = getIntent().getIntExtra("USER_ID", -1);
        repository = new PokemonRepository(this);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        Button btnSearch = findViewById(R.id.btnSearchPokemon);
        btnSearch.setOnClickListener(v -> {
            Intent intent = new Intent(this, CaptureActivity.class);
            intent.putExtra("USER_ID", userId);
            startActivity(intent);
        });
        android.widget.ImageButton btnProfile = findViewById(R.id.btnProfile);
        btnProfile.setOnClickListener(v -> {
            Intent intent = new Intent(PokemonListActivity.this, ProfileActivity.class);
            intent.putExtra("USER_ID", userId);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {

        List<PokemonEntity> myPokemons = repository.getMyPokemons(userId);
        PokemonAdapter adapter = new PokemonAdapter(myPokemons, this);
        recyclerView.setAdapter(adapter);
        if (myPokemons.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            findViewById(R.id.tvEmptyView).setVisibility(View.VISIBLE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            findViewById(R.id.tvEmptyView).setVisibility(View.GONE);
        }
    }
}