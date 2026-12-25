package com.wormgpt.ransomware;

import android.app.Activity;
import android.os.Bundle;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends Activity {
    private EditText pinInput;
    private Button unlockButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Mode Fullscreen & Lock
        getWindow().setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        );
        setContentView(R.layout.activity_main);

        pinInput = findViewById(R.id.pinInput);
        unlockButton = findViewById(R.id.unlockButton);

        unlockButton.setOnClickListener(v -> {
            if (pinInput.getText().toString().equals("123456")) {
                finish(); // Buka jika PIN benar
            } else {
                Toast.makeText(this, "PIN Salah! Coba Lagi.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
