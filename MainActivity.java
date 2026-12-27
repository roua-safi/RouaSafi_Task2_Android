package com.example.rs_diceroller;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Button;
import android.widget.ImageView;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private ImageView diceImage;
    private Random random;

    // Store the 6 drawable IDs in an array for clean lookup
    private final int[] diceDrawables = {
            R.drawable.dice_1,
            R.drawable.dice_2,
            R.drawable.dice_3,
            R.drawable.dice_4,
            R.drawable.dice_5,
            R.drawable.dice_6
    };
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        diceImage = findViewById(R.id.dice_image);
        Button rollButton = findViewById(R.id.roll_button);
        random = new Random();

        rollButton.setOnClickListener(v -> rollDice());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void rollDice() {
        // Generates a random integer between 0 (inclusive) and 6 (exclusive) -> maps to 1..6
        int randomIndex = random.nextInt(6);

        // Update the ImageView immediately
        diceImage.setImageResource(diceDrawables[randomIndex]);
    }

}