package com.example.pokedexdecarlos;


import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.Glide;
import com.example.pokedexdecarlos.ViewModels.GameViewModel;

public class CaptureActivity extends AppCompatActivity {
    private GameViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_capture);

        int userId = getIntent().getIntExtra("USER_ID", -1);

        viewModel = new ViewModelProvider(this).get(GameViewModel.class);
        viewModel.setCurrentUserId(userId);

        ImageView ivPoke = findViewById(R.id.ivWildPokemon);
        TextView tvName = findViewById(R.id.tvWildName);
        TextView tvStats = findViewById(R.id.tvWildStats);
        TextView tvStatus = findViewById(R.id.tvStatusMessage);
        Button btnCapture = findViewById(R.id.btnCapture);

        viewModel.searchRandom();

        viewModel.wildPokemon.observe(this, poke -> {
            tvName.setText(poke.name.toUpperCase());
            if(!poke.stats.isEmpty()){
                tvStats.setText("Poder Salvaje: " + poke.stats.get(0).baseStat);
            }
            Glide.with(this).load(poke.sprites.frontDefault).into(ivPoke);
        });

        viewModel.canCapture.observe(this, canCapture -> {
            btnCapture.setEnabled(canCapture);
        });

        viewModel.captureStatus.observe(this, message -> {
            tvStatus.setText(message);
        });

        btnCapture.setOnClickListener(v -> {
            viewModel.captureCurrentPokemon();
            Toast.makeText(this, "Capturado. Volviendo...", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}