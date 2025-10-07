package com.example.kalkulatorbmi;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private EditText weightInput, heightInput;
    private TextView resultText, interpretationText;
    private Button calculateButton, clearButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Powiązanie elementów z XML
        weightInput = findViewById(R.id.weightInput);
        heightInput = findViewById(R.id.heightInput);
        resultText = findViewById(R.id.resultText);
        interpretationText = findViewById(R.id.interpretationText);
        calculateButton = findViewById(R.id.calculateButton);
        clearButton = findViewById(R.id.clearButton);

        // Obsługa przycisku "Oblicz"
        calculateButton.setOnClickListener(v -> calculateBmi());

        // Obsługa przycisku "Wyczyść"
        clearButton.setOnClickListener(v -> {
            weightInput.setText("");
            heightInput.setText("");
            resultText.setText("");
            interpretationText.setText("");
        });
    }

    private void calculateBmi() {
        String weightStr = weightInput.getText().toString().trim();
        String heightStr = heightInput.getText().toString().trim();

        // Walidacja pól
        if (weightStr.isEmpty() || heightStr.isEmpty()) {
            new AlertDialog.Builder(this)
                    .setTitle("Błąd walidacji")
                    .setMessage(getString(R.string.error_empty_fields))
                    .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                    .show();
            return;
        }

        double weight = Double.parseDouble(weightStr);
        double height = Double.parseDouble(heightStr);

        if (height <= 0) {
            new AlertDialog.Builder(this)
                    .setTitle("Błąd danych")
                    .setMessage("Wzrost musi być większy od zera.")
                    .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                    .show();
            return;
        }

        double bmi = weight / (height * height);
        resultText.setText(String.format("Twoje BMI: %.2f", bmi));

        // Interpretacja BMI + kolorowanie
        if (bmi < 18.5) {
            interpretationText.setText(getString(R.string.bmi_underweight));
            interpretationText.setTextColor(getResources().getColor(R.color.status_warning, null));
        } else if (bmi < 25.0) {
            interpretationText.setText(getString(R.string.bmi_normal));
            interpretationText.setTextColor(getResources().getColor(R.color.status_good, null));
        } else if (bmi < 30.0) {
            interpretationText.setText(getString(R.string.bmi_overweight));
            interpretationText.setTextColor(getResources().getColor(R.color.status_warning, null));
        } else {
            interpretationText.setText(getString(R.string.bmi_obesity));
            interpretationText.setTextColor(getResources().getColor(R.color.status_bad, null));
        }
    }
}