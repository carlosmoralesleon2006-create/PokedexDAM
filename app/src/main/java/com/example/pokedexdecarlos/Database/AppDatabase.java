package com.example.pokedexdecarlos.Database;


import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.example.pokedexdecarlos.Dao.PokemonDao;
import com.example.pokedexdecarlos.Dao.UserDao;
import com.example.pokedexdecarlos.Models.PokemonEntity;
import com.example.pokedexdecarlos.Models.User;

@Database(entities = {User.class, PokemonEntity.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance;
    public abstract UserDao userDao();
    public abstract PokemonDao pokemonDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "pokedam_database")
                    .fallbackToDestructiveMigration()
                    .allowMainThreadQueries()
                    .build();
        }
        return instance;
    }
}