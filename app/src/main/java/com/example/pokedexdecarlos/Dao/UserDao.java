package com.example.pokedexdecarlos.Dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.example.pokedexdecarlos.Models.User;

@Dao
public interface UserDao {
    @Insert
    long insertUser(User user);

    @Query("SELECT * FROM users WHERE username = :username AND password = :password LIMIT 1")
    User login(String username, String password);

    @Query("SELECT * FROM users WHERE username = :username LIMIT 1")
    User checkUserExists(String username);


    @androidx.room.Update
    void updateUser(User user);

    @androidx.room.Delete
    void deleteUser(User user);

    @Query("SELECT * FROM users WHERE id = :id")
    User getUserById(int id);
}
