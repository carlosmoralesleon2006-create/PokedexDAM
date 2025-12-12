package com.example.pokedexdecarlos.Network;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class PokemonApiResponse {
    public int id;
    public String name;

    @SerializedName("sprites")
    public Sprites sprites;

    @SerializedName("stats")
    public List<StatSlot> stats;

    @SerializedName("types")
    public List<TypeSlot> types;


    public static class Sprites {
        @SerializedName("front_default")
        public String frontDefault;
    }

    public static class StatSlot {
        @SerializedName("base_stat")
        public int baseStat;

        @SerializedName("stat")
        public StatInfo stat;
    }

    public static class StatInfo {
        public String name;
    }

    public static class TypeSlot {
        @SerializedName("type")
        public TypeInfo type;
    }

    public static class TypeInfo {
        public String name;
    }
}