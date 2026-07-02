package com.example.myphone;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class Login extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);

        EditText usernameInput = findViewById(R.id.usernameInput);
        EditText folderInput = findViewById(R.id.folderInput);
        Button loginButton = findViewById(R.id.loginButton);

        loginButton.setOnClickListener(v -> {
            String username = usernameInput.getText().toString();
            if (username.isEmpty()) {
                username = "Username";
            }
            Intent intent = new Intent(Login.this, Main.class);
            intent.putExtra("USERNAME", username);
            startActivity(intent);
        });
    }
}