package com.example.cos2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText weightInput;
    private EditText heightInput;
    private Button calculateButton;
    private TextView resultText;

    private TextView wyczysc;

    private TextView resultBmi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        weightInput = findViewById(R.id.weightInput);
        heightInput = findViewById(R.id.heightInput);
        calculateButton = findViewById(R.id.calculateButton);
        resultText = findViewById(R.id.resultText);
        resultBmi = findViewById(R.id.resultBmi);

        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateBmi();
            }
        });
    }

    private void calculateBmi() {
        String weightStr = weightInput.getText().toString();
        String heightStr = heightInput.getText().toString();

        if (weightStr.isEmpty() || heightStr.isEmpty()) {
            Toast.makeText(this, R.string.error_empty_fields, Toast.LENGTH_SHORT).show();
            return;
        }

        float weight = Float.parseFloat(weightStr);
        float heightCm = Float.parseFloat(heightStr);

        if (weight <= 0 || heightCm <= 0) {
            Toast.makeText(this, R.string.error_zero_values, Toast.LENGTH_SHORT).show();
            return;
        }

        float heightM = heightCm / 100.0f;
        float bmi = weight / (heightM * heightM);

        String bmiResultString = String.format("%.2f", bmi);
        String resultPrefix = getResources().getString(R.string.bmi_result_prefix);
        resultText.setText(resultPrefix + " " + bmiResultString);

        if(bmi<18.5){
            String resultbmi1 = getResources().getString(R.string.bmi_under);
            resultBmi.setText(resultbmi1);
        }
        else if(bmi>=18.5 && bmi<=24.9){
            String resultbmi2 = getResources().getString(R.string.bmi_normal);
            resultBmi.setText(resultbmi2);
        }
        else if(bmi>=25 && bmi<=29.9){
            String resultbmi3 = getResources().getString(R.string.bmi_overweight);
            resultBmi.setText(resultbmi3);
        }
        else if(bmi>=30){
            String resultbmi4 = getResources().getString(R.string.bmi_obesity);
            resultBmi.setText(resultbmi4);
        }
    }
}