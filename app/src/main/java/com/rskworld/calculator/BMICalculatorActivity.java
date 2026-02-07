/**
 * Android Calculator App - BMI Calculator Activity
 * 
 * Developer: RSK World
 * Website: https://rskworld.in
 * Contact: info@rskworld.com, +91 93305 39277
 * Year: 2026
 * 
 * Description: BMI calculator for health calculations.
 * Part of the Android Calculator App using Java and Android SDK.
 */

package com.rskworld.calculator;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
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

public class BMICalculatorActivity extends AppCompatActivity {
    
    private EditText heightEditText;
    private EditText weightEditText;
    private Spinner heightUnitSpinner;
    private Spinner weightUnitSpinner;
    private TextView bmiResultTextView;
    private TextView bmiCategoryTextView;
    private Button calculateButton;
    private Button clearButton;
    
    private String[] heightUnits = {"cm", "m", "ft"};
    private String[] weightUnits = {"kg", "lbs"};
    private boolean heightInCm = true;
    private boolean weightInKg = true;
    
    private DecimalFormat df = new DecimalFormat("#.0");
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppPreferences.applyTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bmi_calculator);
        
        initializeViews();
        setupSpinners();
        setupListeners();
    }
    
    private void initializeViews() {
        heightEditText = findViewById(R.id.heightEditText);
        weightEditText = findViewById(R.id.weightEditText);
        heightUnitSpinner = findViewById(R.id.heightUnitSpinner);
        weightUnitSpinner = findViewById(R.id.weightUnitSpinner);
        bmiResultTextView = findViewById(R.id.bmiResultTextView);
        bmiCategoryTextView = findViewById(R.id.bmiCategoryTextView);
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
    
    private void setupSpinners() {
        ArrayAdapter<String> heightAdapter = new ArrayAdapter<>(this,
            android.R.layout.simple_spinner_item, heightUnits);
        heightAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        heightUnitSpinner.setAdapter(heightAdapter);
        
        ArrayAdapter<String> weightAdapter = new ArrayAdapter<>(this,
            android.R.layout.simple_spinner_item, weightUnits);
        weightAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        weightUnitSpinner.setAdapter(weightAdapter);
        
        heightUnitSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                heightInCm = position == 0;
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
        
        weightUnitSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                weightInKg = position == 0;
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }
    
    private void setupListeners() {
        calculateButton.setOnClickListener(v -> calculateBMI());
        clearButton.setOnClickListener(v -> clearFields());
    }
    
    private void calculateBMI() {
        try {
            String heightStr = heightEditText.getText().toString().trim();
            String weightStr = weightEditText.getText().toString().trim();
            
            if (heightStr.isEmpty() || weightStr.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            
            double height = Double.parseDouble(heightStr);
            double weight = Double.parseDouble(weightStr);
            
            // Convert to metric (meters and kg)
            if (!heightInCm) {
                if (heightUnitSpinner.getSelectedItemPosition() == 1) {
                    // meters - already in meters
                } else {
                    // feet to meters
                    height = height * 0.3048;
                }
            } else {
                // cm to meters
                height = height / 100.0;
            }
            
            if (!weightInKg) {
                // lbs to kg
                weight = weight * 0.453592;
            }
            
            if (height <= 0 || weight <= 0) {
                Toast.makeText(this, "Please enter valid values", Toast.LENGTH_SHORT).show();
                return;
            }
            
            double bmi = weight / (height * height);
            String category = getBMICategory(bmi);
            
            bmiResultTextView.setText(df.format(bmi));
            bmiCategoryTextView.setText(category);
            
        } catch (NumberFormatException e) {
            Toast.makeText(this, getString(R.string.invalid_number), Toast.LENGTH_SHORT).show();
        }
    }
    
    private String getBMICategory(double bmi) {
        if (bmi < 18.5) {
            return getString(R.string.underweight);
        } else if (bmi < 25) {
            return getString(R.string.normal_weight);
        } else if (bmi < 30) {
            return getString(R.string.overweight);
        } else {
            return getString(R.string.obese);
        }
    }
    
    private void clearFields() {
        heightEditText.setText("");
        weightEditText.setText("");
        bmiResultTextView.setText("0.0");
        bmiCategoryTextView.setText("");
    }
}
