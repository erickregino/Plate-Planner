package com.example.plate_planner;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText nameEditText;
    private EditText passwordEditText;
    private Button loginButton;
    private Button signupButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        //the main buttons
        nameEditText = findViewById(R.id.editTextName);
        passwordEditText = findViewById(R.id.editTextPassword);
        loginButton = findViewById(R.id.buttonLogin);
        signupButton = findViewById(R.id.buttonSignup);

        loginButton.setOnClickListener(v -> {
            String name = nameEditText.getText().toString();
            String password = passwordEditText.getText().toString();

            //validate
            //if (!name.isEmpty() && !password.isEmpty()) {
                //startActivity(new Intent(LoginActivity.this, CalendarActivity.class));
                //finish();
            //}
            String savedName = getSharedPreferences("user_prefs", MODE_PRIVATE).getString("username", "");
            String savedPassword = getSharedPreferences("user_prefs", MODE_PRIVATE).getString("password", "");

            if (name.equals(savedName) && password.equals(savedPassword)) {
                startActivity(new Intent(LoginActivity.this, CalendarActivity.class));
                finish();
            }
        });

        signupButton.setOnClickListener(v -> {
            //signup
            //new
            String name = nameEditText.getText().toString();
            String password = passwordEditText.getText().toString();

            if (!name.isEmpty() && !password.isEmpty()) {
                // Save to SharedPreferences
                getSharedPreferences("user_prefs", MODE_PRIVATE)
                        .edit()
                        .putString("username", name)
                        .putString("password", password)
                        .apply();
            }
        });
    }
}