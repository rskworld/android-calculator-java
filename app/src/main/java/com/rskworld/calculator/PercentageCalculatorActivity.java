/**
 * Android Calculator App - Percentage Calculator Activity
 * 
 * Developer: RSK World
 * Website: https://rskworld.in
 * Contact: info@rskworld.com, +91 93305 39277
 * Year: 2026
 * 
 * Description: Percentage calculator for various percentage calculations.
 * Part of the Android Calculator App using Java and Android SDK.
 */

package com.rskworld.calculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.DecimalFormat;

public class PercentageCalculatorActivity extends AppCompatActivity {
    
    private EditText value1EditText;
    private EditText value2EditText;
    private Spinner operationSpinner;
    private TextView resultTextView;
    private Button calculateButton;
    private Button clearButton;
    
    private String[] operations = {"Percentage Of", "Increase By", "Decrease By"};
    private int selectedOperation = 0;
    
    private DecimalFormat df = new DecimalFormat("#.00");
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppPreferences.applyTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_percentage_calculator);
        
        initializeViews();
        setupSpinner();
        setupListeners();
    }
    
    private void initializeViews() {
        value1EditText = findViewById(R.id.value1EditText);
        value2EditText = findViewById(R.id.value2EditText);
        operationSpinner = findViewById(R.id.operationSpinner);
        resultTextView = findViewById(R.id.resultTextView);
        calculateButton = findViewById(R.id.calculateButton);
        clearButton = findViewById(R.id.clearButton);
        
        Button btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> {
                startActivity(new Intent(this, MainActivity.class));
                finish();
            });
        }
    }
    
    private void setupSpinner() {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
            android.R.layout.simple_spinner_item, operations);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        operationSpinner.setAdapter(adapter);
        
        operationSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedOperation = position;
                updateLabels();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }
    
    private void updateLabels() {
        TextView label1 = findViewById(R.id.label1TextView);
        TextView label2 = findViewById(R.id.label2TextView);
        
        switch (selectedOperation) {
            case 0: // Percentage Of
                label1.setText(getString(R.string.percentage_of));
                label2.setText(getString(R.string.percentage_value));
                break;
            case 1: // Increase By
                label1.setText(getString(R.string.percentage_of));
                label2.setText(getString(R.string.increase_by));
                break;
            case 2: // Decrease By
                label1.setText(getString(R.string.percentage_of));
                label2.setText(getString(R.string.decrease_by));
                break;
        }
    }
    
    private void setupListeners() {
        calculateButton.setOnClickListener(v -> calculatePercentage());
        clearButton.setOnClickListener(v -> clearFields());
    }
    
    private void calculatePercentage() {
        try {
            String val1Str = value1EditText.getText().toString().trim();
            String val2Str = value2EditText.getText().toString().trim();
            
            if (val1Str.isEmpty() || val2Str.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            
            double value1 = Double.parseDouble(val1Str);
            double value2 = Double.parseDouble(val2Str);
            
            double result = 0;
            
            switch (selectedOperation) {
                case 0: // Percentage Of
                    result = (value2 / 100.0) * value1;
                    break;
                case 1: // Increase By
                    result = value1 + (value2 / 100.0) * value1;
                    break;
                case 2: // Decrease By
                    result = value1 - (value2 / 100.0) * value1;
                    break;
            }
            
            resultTextView.setText(df.format(result));
            
        } catch (NumberFormatException e) {
            Toast.makeText(this, getString(R.string.invalid_number), Toast.LENGTH_SHORT).show();
        }
    }
    
    private void clearFields() {
        value1EditText.setText("");
        value2EditText.setText("");
        resultTextView.setText("0.00");
    }
}
