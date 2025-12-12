package com.example.pokedexdecarlos;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.pokedexdecarlos.R;
import com.example.pokedexdecarlos.Models.PokemonEntity;
import java.util.List;

public class PokemonAdapter extends RecyclerView.Adapter<PokemonAdapter.ViewHolder> {
    private List<PokemonEntity> pokemonList;
    private Context context;

    public PokemonAdapter(List<PokemonEntity> pokemonList, Context context) {
        this.pokemonList = pokemonList;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pokemon, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PokemonEntity pokemon = pokemonList.get(position);
        holder.tvName.setText(pokemon.getName());
        holder.tvPower.setText("Poder: " + pokemon.getBaseStat());

        Glide.with(context).load(pokemon.getImageUrl()).into(holder.ivImage);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, PokemonDetailActivity.class);
            intent.putExtra("POKEMON_ID", pokemon.getApiId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() { return pokemonList.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvPower;
        ImageView ivImage;
        public ViewHolder(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvPower = itemView.findViewById(R.id.tvPower);
            ivImage = itemView.findViewById(R.id.ivPokemon);
        }
    }
}