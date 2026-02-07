/**
 * Android Calculator App - Currency Converter Activity
 * 
 * Developer: RSK World
 * Website: https://rskworld.in
 * Contact: info@rskworld.com, +91 93305 39277
 * Year: 2026
 * 
 * Description: Currency converter with exchange rate support.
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
import java.util.HashMap;
import java.util.Map;

public class CurrencyConverterActivity extends AppCompatActivity {
    
    private EditText amountEditText;
    private TextView resultTextView;
    private TextView rateTextView;
    private Spinner fromCurrencySpinner;
    private Spinner toCurrencySpinner;
    private Button convertButton;
    private Button swapButton;
    private Button clearButton;
    
    // Exchange rates (base: USD = 1.0)
    private static final Map<String, Double> EXCHANGE_RATES = new HashMap<>();
    
    static {
        EXCHANGE_RATES.put("USD", 1.0);
        EXCHANGE_RATES.put("EUR", 0.92);
        EXCHANGE_RATES.put("GBP", 0.79);
        EXCHANGE_RATES.put("JPY", 150.0);
        EXCHANGE_RATES.put("INR", 83.0);
        EXCHANGE_RATES.put("CNY", 7.2);
        EXCHANGE_RATES.put("AUD", 1.52);
        EXCHANGE_RATES.put("CAD", 1.35);
        EXCHANGE_RATES.put("CHF", 0.88);
        EXCHANGE_RATES.put("AED", 3.67);
    }
    
    private String[] currencies = {"USD", "EUR", "GBP", "JPY", "INR", "CNY", "AUD", "CAD", "CHF", "AED"};
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppPreferences.applyTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_currency_converter);
        
        initializeViews();
        setupSpinners();
        setupClickListeners();
    }
    
    private void initializeViews() {
        amountEditText = findViewById(R.id.amountEditText);
        resultTextView = findViewById(R.id.resultTextView);
        rateTextView = findViewById(R.id.rateTextView);
        fromCurrencySpinner = findViewById(R.id.fromCurrencySpinner);
        toCurrencySpinner = findViewById(R.id.toCurrencySpinner);
        convertButton = findViewById(R.id.convertButton);
        swapButton = findViewById(R.id.swapButton);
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
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, 
            android.R.layout.simple_spinner_item, currencies);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        
        fromCurrencySpinner.setAdapter(adapter);
        toCurrencySpinner.setAdapter(adapter);
        
        // Set default selections
        fromCurrencySpinner.setSelection(0); // USD
        toCurrencySpinner.setSelection(4); // INR
    }
    
    private void setupClickListeners() {
        convertButton.setOnClickListener(v -> performConversion());
        swapButton.setOnClickListener(v -> swapCurrencies());
        clearButton.setOnClickListener(v -> clearFields());
    }
    
    private void performConversion() {
        String amountStr = amountEditText.getText().toString().trim();
        
        if (amountStr.isEmpty()) {
            Toast.makeText(this, getString(R.string.enter_value), Toast.LENGTH_SHORT).show();
            return;
        }
        
        try {
            double amount = Double.parseDouble(amountStr);
            String fromCurrency = currencies[fromCurrencySpinner.getSelectedItemPosition()];
            String toCurrency = currencies[toCurrencySpinner.getSelectedItemPosition()];
            
            // Convert to USD first, then to target currency
            double usdAmount = amount / EXCHANGE_RATES.get(fromCurrency);
            double result = usdAmount * EXCHANGE_RATES.get(toCurrency);
            
            // Calculate exchange rate
            double rate = EXCHANGE_RATES.get(toCurrency) / EXCHANGE_RATES.get(fromCurrency);
            
            DecimalFormat df = new DecimalFormat("#,###.00");
            resultTextView.setText(df.format(result) + " " + toCurrency);
            rateTextView.setText("1 " + fromCurrency + " = " + df.format(rate) + " " + toCurrency);
            
        } catch (NumberFormatException e) {
            Toast.makeText(this, getString(R.string.invalid_number), Toast.LENGTH_SHORT).show();
        }
    }
    
    private void swapCurrencies() {
        int fromPos = fromCurrencySpinner.getSelectedItemPosition();
        int toPos = toCurrencySpinner.getSelectedItemPosition();
        
        fromCurrencySpinner.setSelection(toPos);
        toCurrencySpinner.setSelection(fromPos);
        
        if (!amountEditText.getText().toString().trim().isEmpty()) {
            performConversion();
        }
    }
    
    private void clearFields() {
        amountEditText.setText("");
        resultTextView.setText("0.00");
        rateTextView.setText("");
    }
}
