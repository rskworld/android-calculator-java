/**
 * Android Calculator App - Loan Calculator Activity
 * 
 * Developer: RSK World
 * Website: https://rskworld.in
 * Contact: info@rskworld.com, +91 93305 39277
 * Year: 2026
 * 
 * Description: Loan calculator for EMI and loan calculations.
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
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.DecimalFormat;

public class LoanCalculatorActivity extends AppCompatActivity {
    
    private EditText loanAmountEditText;
    private EditText interestRateEditText;
    private EditText loanTenureEditText;
    private TextView emiAmountTextView;
    private TextView totalInterestTextView;
    private TextView totalPaymentTextView;
    private Button calculateButton;
    private Button clearButton;
    
    private DecimalFormat df = new DecimalFormat("#,###.00");
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppPreferences.applyTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loan_calculator);
        
        initializeViews();
        setupListeners();
    }
    
    private void initializeViews() {
        loanAmountEditText = findViewById(R.id.loanAmountEditText);
        interestRateEditText = findViewById(R.id.interestRateEditText);
        loanTenureEditText = findViewById(R.id.loanTenureEditText);
        emiAmountTextView = findViewById(R.id.emiAmountTextView);
        totalInterestTextView = findViewById(R.id.totalInterestTextView);
        totalPaymentTextView = findViewById(R.id.totalPaymentTextView);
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
        calculateButton.setOnClickListener(v -> calculateLoan());
        clearButton.setOnClickListener(v -> clearFields());
    }
    
    private void calculateLoan() {
        try {
            String loanStr = loanAmountEditText.getText().toString().trim();
            String rateStr = interestRateEditText.getText().toString().trim();
            String tenureStr = loanTenureEditText.getText().toString().trim();
            
            if (loanStr.isEmpty() || rateStr.isEmpty() || tenureStr.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            
            double loanAmount = Double.parseDouble(loanStr);
            double interestRate = Double.parseDouble(rateStr);
            int tenureMonths = Integer.parseInt(tenureStr);
            
            if (loanAmount <= 0 || interestRate <= 0 || tenureMonths <= 0) {
                Toast.makeText(this, "Please enter valid values", Toast.LENGTH_SHORT).show();
                return;
            }
            
            // Calculate EMI using formula: EMI = [P x R x (1+R)^N] / [(1+R)^N - 1]
            double monthlyRate = interestRate / 12 / 100;
            double emi = (loanAmount * monthlyRate * Math.pow(1 + monthlyRate, tenureMonths)) 
                        / (Math.pow(1 + monthlyRate, tenureMonths) - 1);
            
            double totalPayment = emi * tenureMonths;
            double totalInterest = totalPayment - loanAmount;
            
            emiAmountTextView.setText("$" + df.format(emi));
            totalInterestTextView.setText("$" + df.format(totalInterest));
            totalPaymentTextView.setText("$" + df.format(totalPayment));
            
        } catch (NumberFormatException e) {
            Toast.makeText(this, getString(R.string.invalid_number), Toast.LENGTH_SHORT).show();
        }
    }
    
    private void clearFields() {
        loanAmountEditText.setText("");
        interestRateEditText.setText("");
        loanTenureEditText.setText("");
        emiAmountTextView.setText("$0.00");
        totalInterestTextView.setText("$0.00");
        totalPaymentTextView.setText("$0.00");
    }
}
