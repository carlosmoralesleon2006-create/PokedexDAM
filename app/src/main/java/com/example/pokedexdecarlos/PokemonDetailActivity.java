package com.example.pokedexdecarlos;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import com.example.pokedexdecarlos.Network.PokeApiService;
import com.example.pokedexdecarlos.Network.PokemonApiResponse;
import com.example.pokedexdecarlos.Network.RetrofitClient;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PokemonDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_capture);

        ImageView iv = findViewById(R.id.ivWildPokemon);
        TextView tvName = findViewById(R.id.tvWildName);
        TextView tvStats = findViewById(R.id.tvWildStats);

        findViewById(R.id.btnCapture).setVisibility(android.view.View.GONE);
        findViewById(R.id.tvStatusMessage).setVisibility(android.view.View.GONE);

        int pokeId = getIntent().getIntExtra("POKEMON_ID", 1);

        PokeApiService service = RetrofitClient.getService();
        service.getPokemonDetail(String.valueOf(pokeId)).enqueue(new Callback<PokemonApiResponse>() {
            @Override
            public void onResponse(Call<PokemonApiResponse> call, Response<PokemonApiResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    PokemonApiResponse p = response.body();
                    tvName.setText(p.name);
                    String type = p.types.isEmpty() ? "?" : p.types.get(0).type.name;
                    int power = p.stats.isEmpty() ? 0 : p.stats.get(0).baseStat;

                    tvStats.setText("Tipo: " + type + "\nPoder: " + power);
                    Glide.with(PokemonDetailActivity.this).load(p.sprites.frontDefault).into(iv);
                }
            }
            @Override
            public void onFailure(Call<PokemonApiResponse> call, Throwable t) {}
        });
    }
}