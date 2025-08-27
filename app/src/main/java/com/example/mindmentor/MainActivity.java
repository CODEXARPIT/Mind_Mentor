package com.example.mindmentor;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String OPERATION_KEY = "operation";
    private static final int ADDITION = 0;
    private static final int SUBTRACTION = 1;
    private static final int MULTIPLICATION = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button startAddButton = findViewById(R.id.buttonadd);
        Button startSubButton = findViewById(R.id.Buttonsub);
        Button startMulButton = findViewById(R.id.buttonmul);

        startAddButton.setOnClickListener(v -> startGame(ADDITION));
        startSubButton.setOnClickListener(v -> startGame(SUBTRACTION));
        startMulButton.setOnClickListener(v -> startGame(MULTIPLICATION));
    }

    private void startGame(int operation) {
        Intent intent = new Intent(MainActivity.this, Game.class);
        intent.putExtra(OPERATION_KEY, operation);
        startActivity(intent);
        finish();
    }
}
