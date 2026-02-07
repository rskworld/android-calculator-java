/**
 * Android Calculator App - Tip Calculator Activity
 * 
 * Developer: RSK World
 * Website: https://rskworld.in
 * Contact: info@rskworld.com, +91 93305 39277
 * Year: 2026
 * 
 * Description: Tip calculator for calculating tips and splitting bills.
 * Part of the Android Calculator App using Java and Android SDK.
 */

package com.rskworld.calculator;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.DecimalFormat;

public class TipCalculatorActivity extends AppCompatActivity {
    
    private EditText billAmountEditText;
    private SeekBar tipPercentageSeekBar;
    private EditText numberOfPeopleEditText;
    private TextView tipPercentageTextView;
    private TextView tipAmountTextView;
    private TextView totalAmountTextView;
    private TextView perPersonTextView;
    private Button clearButton;
    
    private DecimalFormat df = new DecimalFormat("#.00");
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppPreferences.applyTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tip_calculator);
        
        initializeViews();
        setupListeners();
        updateCalculations();
    }
    
    private void initializeViews() {
        billAmountEditText = findViewById(R.id.billAmountEditText);
        tipPercentageSeekBar = findViewById(R.id.tipPercentageSeekBar);
        numberOfPeopleEditText = findViewById(R.id.numberOfPeopleEditText);
        tipPercentageTextView = findViewById(R.id.tipPercentageTextView);
        tipAmountTextView = findViewById(R.id.tipAmountTextView);
        totalAmountTextView = findViewById(R.id.totalAmountTextView);
        perPersonTextView = findViewById(R.id.perPersonTextView);
        clearButton = findViewById(R.id.clearButton);
        
        Button btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> {
                startActivity(new Intent(this, MainActivity.class));
                finish();
            });
        }
        
        // Set default values
        tipPercentageSeekBar.setProgress(15);
        numberOfPeopleEditText.setText("1");
    }
    
    private void setupListeners() {
        billAmountEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                updateCalculations();
            }
        });
        
        tipPercentageSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tipPercentageTextView.setText(progress + "%");
                updateCalculations();
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
        
        numberOfPeopleEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                updateCalculations();
            }
        });
        
        clearButton.setOnClickListener(v -> clearFields());
    }
    
    private void updateCalculations() {
        try {
            String billStr = billAmountEditText.getText().toString().trim();
            if (billStr.isEmpty()) {
                resetResults();
                return;
            }
            
            double billAmount = Double.parseDouble(billStr);
            int tipPercentage = tipPercentageSeekBar.getProgress();
            String peopleStr = numberOfPeopleEditText.getText().toString().trim();
            int numberOfPeople = peopleStr.isEmpty() ? 1 : Integer.parseInt(peopleStr);
            
            if (numberOfPeople <= 0) numberOfPeople = 1;
            
            double tipAmount = billAmount * tipPercentage / 100.0;
            double totalAmount = billAmount + tipAmount;
            double perPerson = totalAmount / numberOfPeople;
            
            tipAmountTextView.setText("$" + df.format(tipAmount));
            totalAmountTextView.setText("$" + df.format(totalAmount));
            perPersonTextView.setText("$" + df.format(perPerson) + " / " + numberOfPeople + " " + getString(R.string.per_person));
            
        } catch (NumberFormatException e) {
            resetResults();
        }
    }
    
    private void resetResults() {
        tipAmountTextView.setText("$0.00");
        totalAmountTextView.setText("$0.00");
        perPersonTextView.setText("$0.00");
    }
    
    private void clearFields() {
        billAmountEditText.setText("");
        tipPercentageSeekBar.setProgress(15);
        numberOfPeopleEditText.setText("1");
        resetResults();
    }
}
