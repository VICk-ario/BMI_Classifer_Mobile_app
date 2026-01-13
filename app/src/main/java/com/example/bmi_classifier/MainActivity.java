package com.example.bmi_classifier;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText weight;
    private EditText height;
    private TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        weight = (EditText) findViewById(R.id.editTextNumber);
        height = (EditText) findViewById(R.id.editTextNumber2);
        Button BMI = (Button) findViewById(R.id.button);
        result = (TextView) findViewById(R.id.textView);


        BMI.setOnClickListener(v -> {
            String weightStr = weight.getText().toString();
            String heightStr = height.getText().toString();

            // 1. Check if inputs are empty to prevent NumberFormatException
            if (weightStr.isEmpty() || heightStr.isEmpty()) {
                result.setText(R.string.please_enter_both_weight_and_height);
                return; // Exit the function early
            }

            try {
                // 2. Use Double.parseDouble instead of Integer.parseInt
                double w1 = Double.parseDouble(weightStr);
                double h1 = Double.parseDouble(heightStr);

                // 3. Check for zero to avoid math errors
                if (h1 == 0) {
                    result.setText(R.string.height_cannot_be_zero);
                    return;
                }

                double bmi = w1 / Math.pow(h1, 2);

                // 4. Formatting the BMI to 1 decimal place (optional but looks better)
                String formattedBMI = String.format("%.1f", bmi);

                // Note: Use \n (backslash) for a new line, not /n (forward slash)
                String baseText = "Your BMI is " + formattedBMI + ".\nVerdict: ";

                if (bmi < 18.5) {
                    result.setText(String.format("%sUnderweight.", baseText));
                } else if (bmi < 25) {
                    result.setText(String.format("%sNormal.", baseText));
                } else if (bmi < 30) {
                    result.setText(String.format("%sOverweight.", baseText));
                } else {
                    result.setText(String.format("%sObese.", baseText));
                }

            } catch (NumberFormatException e) {
                result.setText(R.string.invalid_input);
            }
        });



    }
}