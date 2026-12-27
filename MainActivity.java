package com.example.rs_calculatetip;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.textfield.TextInputEditText;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText billAmountEditText;
    private TextInputEditText tipPercentageEditText;
    private SwitchMaterial roundUpSwitch;
    private TextView tipResultTextView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        billAmountEditText = findViewById(R.id.bill_amount_edit_text);
        tipPercentageEditText = findViewById(R.id.tip_percentage_edit_text);
        roundUpSwitch = findViewById(R.id.round_up_switch);
        tipResultTextView = findViewById(R.id.tip_result);

        TextWatcher liveInputWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };

        billAmountEditText.addTextChangedListener(liveInputWatcher);
        tipPercentageEditText.addTextChangedListener(liveInputWatcher);

        roundUpSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> calculateTip());

        // Initialize display with $0.00
        calculateTip();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void calculateTip() {
        double billAmount = parseDoubleOrZero(
                billAmountEditText.getText() != null ? billAmountEditText.getText().toString() : ""
        );
        double tipPercentage = parseDoubleOrZero(
                tipPercentageEditText.getText() != null ? tipPercentageEditText.getText().toString() : ""
        );

        double tip = billAmount * (tipPercentage / 100.0);

        if (roundUpSwitch.isChecked()) {
            tip = Math.ceil(tip);
        }

        // Use US currency ($82.80) to match the reference screenshot;
        // use NumberFormat.getCurrencyInstance() to use the device's default locale.
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.US);
        String formattedTip = currencyFormat.format(tip);

        tipResultTextView.setText(getString(R.string.tip_amount, formattedTip));
    }

    private double parseDoubleOrZero(String input) {
        String trimmed = input.trim();
        if (trimmed.isEmpty() || trimmed.equals(".")) {
            return 0.0;
        }
        try {
            return Double.parseDouble(trimmed);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

}