package com.example.myphone;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Main extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main);

        String username = getIntent().getStringExtra("USERNAME");
        if (username == null || username.isEmpty()) {
            username = "Username";
        }

        TextView greetingText = findViewById(R.id.greetingText);
        greetingText.setText("Добрый день, " + username + "!");

        Button settingsButton = findViewById(R.id.settingsButton);
        settingsButton.setOnClickListener(v -> {
            Intent intent = new Intent(Main.this, Settings.class);
            startActivity(intent);
        });

        Button callButton = findViewById(R.id.callButton);
        callButton.setOnClickListener(v -> {
            Toast.makeText(this, "Набор номера", Toast.LENGTH_SHORT).show();
        });
    }
}