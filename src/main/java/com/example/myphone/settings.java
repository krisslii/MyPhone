package com.example.myphone;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Settings extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.settings);

        Switch switchCalls = findViewById(R.id.switchCalls);
        Switch switchDnd = findViewById(R.id.switchDnd);
        Switch switchAutoRenew = findViewById(R.id.switchAutoRenew);
        Button resetButton = findViewById(R.id.resetButton);

        resetButton.setOnClickListener(v -> {
            switchCalls.setChecked(false);
            switchDnd.setChecked(false);
            switchAutoRenew.setChecked(false);
            Toast.makeText(Settings.this, "Настройки сброшены", Toast.LENGTH_SHORT).show();
        });
    }
}