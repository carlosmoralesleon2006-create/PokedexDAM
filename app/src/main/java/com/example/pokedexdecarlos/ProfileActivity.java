package com.example.pokedexdecarlos;



import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pokedexdecarlos.R;
import com.example.pokedexdecarlos.Database.AppDatabase;
import com.example.pokedexdecarlos.Dao.UserDao;
import com.example.pokedexdecarlos.Models.User;

public class ProfileActivity extends AppCompatActivity {
    private UserDao userDao;
    private User currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        userDao = AppDatabase.getInstance(this).userDao();
        int userId = getIntent().getIntExtra("USER_ID", -1);

        currentUser = userDao.getUserById(userId);

        TextView tvTitle = findViewById(R.id.tvUsernameTitle);
        if (currentUser != null) {
            tvTitle.setText("Usuario: " + currentUser.getUsername());
        }

        EditText etPass = findViewById(R.id.etNewPassword);
        Button btnUpdate = findViewById(R.id.btnUpdatePass);
        Button btnLogout = findViewById(R.id.btnLogout);
        Button btnDelete = findViewById(R.id.btnDeleteAccount);

        btnUpdate.setOnClickListener(v -> {
            String newPass = etPass.getText().toString();
            if (!newPass.isEmpty() && currentUser != null) {
                currentUser.setPassword(newPass);
                userDao.updateUser(currentUser);
                Toast.makeText(this, "Contraseña actualizada", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "La contraseña no puede estar vacía", Toast.LENGTH_SHORT).show();
            }
        });

        btnLogout.setOnClickListener(v -> navigateToLogin());

        btnDelete.setOnClickListener(v -> {
            if (currentUser != null) {
                userDao.deleteUser(currentUser);
                Toast.makeText(this, "Cuenta eliminada", Toast.LENGTH_SHORT).show();
                navigateToLogin();
            }
        });
    }

    private void navigateToLogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}