/**
 * Android Calculator App - Age Calculator Activity
 * 
 * Developer: RSK World
 * Website: https://rskworld.in
 * Contact: info@rskworld.com, +91 93305 39277
 * Year: 2026
 * 
 * Description: Age calculator for calculating age from birth date.
 * Part of the Android Calculator App using Java and Android SDK.
 */

package com.rskworld.calculator;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class AgeCalculatorActivity extends AppCompatActivity {
    
    private TextView birthDateTextView;
    private TextView currentDateTextView;
    private TextView ageResultTextView;
    private Button selectBirthDateButton;
    private Button selectCurrentDateButton;
    private Button calculateButton;
    private Button clearButton;
    
    private Calendar birthDate = null;
    private Calendar currentDate = Calendar.getInstance();
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppPreferences.applyTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_age_calculator);
        
        initializeViews();
        setupListeners();
        updateCurrentDateDisplay();
    }
    
    private void initializeViews() {
        birthDateTextView = findViewById(R.id.birthDateTextView);
        currentDateTextView = findViewById(R.id.currentDateTextView);
        ageResultTextView = findViewById(R.id.ageResultTextView);
        selectBirthDateButton = findViewById(R.id.selectBirthDateButton);
        selectCurrentDateButton = findViewById(R.id.selectCurrentDateButton);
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
    
    private void setupListeners() {
        selectBirthDateButton.setOnClickListener(v -> showBirthDatePicker());
        selectCurrentDateButton.setOnClickListener(v -> showCurrentDatePicker());
        calculateButton.setOnClickListener(v -> calculateAge());
        clearButton.setOnClickListener(v -> clearFields());
    }
    
    private void showBirthDatePicker() {
        Calendar calendar = birthDate != null ? birthDate : Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
            (view, year, month, dayOfMonth) -> {
                birthDate = Calendar.getInstance();
                birthDate.set(year, month, dayOfMonth);
                updateBirthDateDisplay();
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH));
        datePickerDialog.show();
    }
    
    private void showCurrentDatePicker() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
            (view, year, month, dayOfMonth) -> {
                currentDate = Calendar.getInstance();
                currentDate.set(year, month, dayOfMonth);
                updateCurrentDateDisplay();
            },
            currentDate.get(Calendar.YEAR),
            currentDate.get(Calendar.MONTH),
            currentDate.get(Calendar.DAY_OF_MONTH));
        datePickerDialog.show();
    }
    
    private void updateBirthDateDisplay() {
        if (birthDate != null) {
            String dateStr = String.format("%02d/%02d/%04d",
                birthDate.get(Calendar.DAY_OF_MONTH),
                birthDate.get(Calendar.MONTH) + 1,
                birthDate.get(Calendar.YEAR));
            birthDateTextView.setText(dateStr);
        }
    }
    
    private void updateCurrentDateDisplay() {
        String dateStr = String.format("%02d/%02d/%04d",
            currentDate.get(Calendar.DAY_OF_MONTH),
            currentDate.get(Calendar.MONTH) + 1,
            currentDate.get(Calendar.YEAR));
        currentDateTextView.setText(dateStr);
    }
    
    private void calculateAge() {
        if (birthDate == null) {
            Toast.makeText(this, "Please select birth date", Toast.LENGTH_SHORT).show();
            return;
        }
        
        if (birthDate.after(currentDate)) {
            Toast.makeText(this, "Birth date cannot be after current date", Toast.LENGTH_SHORT).show();
            return;
        }
        
        int years = currentDate.get(Calendar.YEAR) - birthDate.get(Calendar.YEAR);
        int months = currentDate.get(Calendar.MONTH) - birthDate.get(Calendar.MONTH);
        int days = currentDate.get(Calendar.DAY_OF_MONTH) - birthDate.get(Calendar.DAY_OF_MONTH);
        
        if (days < 0) {
            months--;
            Calendar temp = Calendar.getInstance();
            temp.set(currentDate.get(Calendar.YEAR), currentDate.get(Calendar.MONTH), 1);
            temp.add(Calendar.DAY_OF_MONTH, -1);
            days += temp.get(Calendar.DAY_OF_MONTH);
        }
        
        if (months < 0) {
            years--;
            months += 12;
        }
        
        String ageStr = String.format("%d %s, %d %s, %d %s",
            years, getString(R.string.years),
            months, getString(R.string.months),
            days, getString(R.string.days));
        
        ageResultTextView.setText(ageStr);
    }
    
    private void clearFields() {
        birthDate = null;
        currentDate = Calendar.getInstance();
        birthDateTextView.setText(getString(R.string.select_date));
        updateCurrentDateDisplay();
        ageResultTextView.setText("");
    }
}
