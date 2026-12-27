package com.example.rs_lemonade;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.ImageView;
import android.widget.TextView;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private static final int STAGE_SELECT = 1;
    private static final int STAGE_SQUEEZE = 2;
    private static final int STAGE_DRINK = 3;
    private static final int STAGE_RESTART = 4;

    private int currentStage = STAGE_SELECT;
    private int squeezeCount = 0;

    private TextView actionText;
    private ImageView lemonImage;
    private Random random;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        actionText = findViewById(R.id.text_action);
        lemonImage = findViewById(R.id.image_lemon_state);
        random = new Random();

        updateUi();

        lemonImage.setOnClickListener(v -> handleImageClick());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void handleImageClick() {
        switch (currentStage) {
            case STAGE_SELECT:
                currentStage = STAGE_SQUEEZE;
                // Random number of squeezes between 2 and 5
                squeezeCount = random.nextInt(4) + 2;
                break;

            case STAGE_SQUEEZE:
                squeezeCount--;
                if (squeezeCount <= 0) {
                    currentStage = STAGE_DRINK;
                }
                break;

            case STAGE_DRINK:
                currentStage = STAGE_RESTART;
                break;

            case STAGE_RESTART:
                currentStage = STAGE_SELECT;
                break;
        }

        updateUi();
    }

    private void updateUi() {
        switch (currentStage) {
            case STAGE_SELECT:
                actionText.setText(R.string.tap_select_lemon);
                lemonImage.setImageResource(R.drawable.lemon_tree);
                lemonImage.setContentDescription(getString(R.string.lemon_tree_desc));
                break;

            case STAGE_SQUEEZE:
                actionText.setText(R.string.tap_squeeze_lemon);
                lemonImage.setImageResource(R.drawable.lemon_squeeze);
                lemonImage.setContentDescription(getString(R.string.lemon_desc));
                break;

            case STAGE_DRINK:
                actionText.setText(R.string.tap_drink_lemonade);
                lemonImage.setImageResource(R.drawable.lemon_drink);
                lemonImage.setContentDescription(getString(R.string.glass_of_lemonade_desc));
                break;

            case STAGE_RESTART:
                actionText.setText(R.string.tap_start_again);
                lemonImage.setImageResource(R.drawable.lemon_restart);
                lemonImage.setContentDescription(getString(R.string.empty_glass_desc));
                break;
        }
    }

}