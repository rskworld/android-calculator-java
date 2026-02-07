/**
 * Android Calculator App - Unit Converter Activity
 * 
 * Developer: RSK World
 * Website: https://rskworld.in
 * Contact: info@rskworld.com, +91 93305 39277
 * Year: 2026
 * 
 * Description: Unit conversion functionality for the Android Calculator App.
 * Supports length, weight, temperature, and volume conversions using Java and Android SDK.
 */

package com.rskworld.calculator;

import android.os.Bundle;
import android.content.Intent;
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

public class UnitConverterActivity extends AppCompatActivity {
    
    // UI Components
    private EditText inputValueEditText;
    private TextView resultTextView;
    private Spinner categorySpinner;
    private Spinner fromUnitSpinner;
    private Spinner toUnitSpinner;
    private Button convertButton;
    private Button clearButton;
    private Button swapButton;
    
    // Current conversion state
    private String selectedCategory = "";
    private String selectedFromUnit = "";
    private String selectedToUnit = "";
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppPreferences.applyTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_unit_converter);
        initializeViews();
        setupSpinners();
        setupClickListeners();
    }
    
    /**
     * Initialize all UI components
     */
    private void initializeViews() {
        inputValueEditText = findViewById(R.id.inputValueEditText);
        resultTextView = findViewById(R.id.resultTextView);
        categorySpinner = findViewById(R.id.categorySpinner);
        fromUnitSpinner = findViewById(R.id.fromUnitSpinner);
        toUnitSpinner = findViewById(R.id.toUnitSpinner);
        convertButton = findViewById(R.id.convertButton);
        clearButton = findViewById(R.id.clearButton);
        swapButton = findViewById(R.id.swapButton);
        
        // Set default result text
        resultTextView.setText("0.00");
    }
    
    /**
     * Setup spinners with data
     */
    private void setupSpinners() {
        // Setup category spinner
        String[] categories = CalculatorUtils.getConversionCategories();
        String[] displayCategories = new String[categories.length];
        for (int i = 0; i < categories.length; i++) {
            displayCategories[i] = formatCategoryName(categories[i]);
        }
        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(this, 
            android.R.layout.simple_spinner_item, displayCategories);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorySpinner.setAdapter(categoryAdapter);
        
        // Setup category selection listener
        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedCategory = categories[position];
                updateUnitSpinners();
            }
            
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });
        
        // Setup unit spinners selection listeners
        fromUnitSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (fromUnitSpinner.getSelectedItem() != null) {
                    selectedFromUnit = fromUnitSpinner.getSelectedItem().toString();
                }
            }
            
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });
        
        toUnitSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (toUnitSpinner.getSelectedItem() != null) {
                    selectedToUnit = toUnitSpinner.getSelectedItem().toString();
                }
            }
            
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Do nothing
            }
        });
        
        // Initialize with first category
        if (categories.length > 0) {
            selectedCategory = categories[0];
            updateUnitSpinners();
        }
    }
    
    /**
     * Update unit spinners based on selected category
     */
    private void updateUnitSpinners() {
        String[] units = CalculatorUtils.getAvailableUnits(selectedCategory);
        
        ArrayAdapter<String> fromUnitAdapter = new ArrayAdapter<>(this, 
            android.R.layout.simple_spinner_item, units);
        fromUnitAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        fromUnitSpinner.setAdapter(fromUnitAdapter);
        
        ArrayAdapter<String> toUnitAdapter = new ArrayAdapter<>(this, 
            android.R.layout.simple_spinner_item, units);
        toUnitAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        toUnitSpinner.setAdapter(toUnitAdapter);
        
        // Set default selections
        if (units.length > 0) {
            selectedFromUnit = units[0];
            selectedToUnit = units.length > 1 ? units[1] : units[0];
            fromUnitSpinner.setSelection(0);
            toUnitSpinner.setSelection(units.length > 1 ? 1 : 0);
        }
    }
    
    /**
     * Setup click listeners
     */
    private void setupClickListeners() {
        convertButton.setOnClickListener(v -> performConversion());
        clearButton.setOnClickListener(v -> clearFields());
        swapButton.setOnClickListener(v -> swapUnits());
        
        // Back button
        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> {
            // Return to main activity
            Intent intent = new Intent(UnitConverterActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
    
    /**
     * Perform unit conversion
     */
    private void performConversion() {
        String inputValueStr = inputValueEditText.getText().toString().trim();
        
        if (inputValueStr.isEmpty()) {
            Toast.makeText(this, getString(R.string.enter_value), Toast.LENGTH_SHORT).show();
            return;
        }
        if (!CalculatorUtils.isValidNumber(inputValueStr)) {
            Toast.makeText(this, getString(R.string.invalid_number), Toast.LENGTH_SHORT).show();
            return;
        }
        
        try {
            double inputValue = Double.parseDouble(inputValueStr);
            double result = CalculatorUtils.convertUnits(inputValue, selectedFromUnit, selectedToUnit, selectedCategory);
            
            DecimalFormat df = new DecimalFormat("#.##########");
            String resultText = df.format(inputValue) + " " + selectedFromUnit + " = " + 
                               df.format(result) + " " + selectedToUnit;
            
            resultTextView.setText(resultText);
            
        } catch (IllegalArgumentException e) {
            Toast.makeText(this, "Conversion error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "An error occurred during conversion", Toast.LENGTH_SHORT).show();
        }
    }
    
    /**
     * Clear all input fields
     */
    private void clearFields() {
        inputValueEditText.setText("");
        resultTextView.setText("0.00");
    }
    
    /**
     * Swap from and to units
     */
    private void swapUnits() {
        int fromPosition = fromUnitSpinner.getSelectedItemPosition();
        int toPosition = toUnitSpinner.getSelectedItemPosition();
        
        fromUnitSpinner.setSelection(toPosition);
        toUnitSpinner.setSelection(fromPosition);
        
        // Update selected units
        selectedFromUnit = fromUnitSpinner.getSelectedItem().toString();
        selectedToUnit = toUnitSpinner.getSelectedItem().toString();
        
        // Perform conversion if there's a value
        if (!inputValueEditText.getText().toString().trim().isEmpty()) {
            performConversion();
        }
    }
    
    /**
     * Format category name for display
     */
    private String formatCategoryName(String category) {
        switch (category) {
            case "length": return "Length";
            case "weight": return "Weight";
            case "temperature": return "Temperature";
            case "volume": return "Volume";
            case "area": return "Area";
            case "speed": return "Speed";
            case "energy": return "Energy";
            case "pressure": return "Pressure";
            case "power": return "Power";
            case "time": return "Time";
            default: return category.substring(0, 1).toUpperCase() + category.substring(1);
        }
    }
}
