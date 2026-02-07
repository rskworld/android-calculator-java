/**
 * Android Calculator App - Scientific Calculator Activity
 * 
 * Developer: RSK World
 * Website: https://rskworld.in
 * Contact: info@rskworld.com, +91 93305 39277
 * Year: 2026
 * 
 * Description: Advanced scientific calculator with trigonometric, logarithmic,
 * and mathematical functions. Part of the Android Calculator App using Java and Android SDK.
 */

package com.rskworld.calculator;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import java.text.DecimalFormat;
import java.text.NumberFormat;

public class ScientificCalculatorActivity extends AppCompatActivity {
    
    // UI Components
    private TextView displayTextView;
    private TextView expressionTextView;
    private Button btnBack;
    
    // Scientific operation buttons
    private MaterialButton btnSin, btnCos, btnTan, btnLog, btnLn, btnSqrt;
    private MaterialButton btnPow, btnFact, btnPi, btnE, btnParenthesisOpen, btnParenthesisClose;
    private MaterialButton btnDegrees, btnRadians, btnInverse, btnSquare, btnNcr, btnNpr, btnIsPrime;
    
    // Basic calculator buttons
    private MaterialButton[] numberButtons = new MaterialButton[10];
    private MaterialButton btnClear, btnDelete, btnEquals, btnDecimal, btnPlusMinus, btnPercent;
    private MaterialButton btnDivide, btnMultiply, btnSubtract, btnAdd;
    
    // Calculator state
    private String currentNumber = "";
    private String expression = "";
    private double firstOperand = 0;
    private String operator = "";
    private boolean isNewOperation = true;
    private boolean hasDecimal = false;
    private boolean isDegreeMode = true; // Default to degrees
    
    // Memory functions
    private double memoryValue = 0;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppPreferences.applyTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scientific_calculator);
        isDegreeMode = AppPreferences.isAngleModeDegree();
        initializeViews();
        setupClickListeners();
        updateAngleModeButtons();
        updateDisplay();
    }
    
    /**
     * Initialize all UI components
     */
    private void initializeViews() {
        displayTextView = findViewById(R.id.displayTextView);
        expressionTextView = findViewById(R.id.expressionTextView);
        btnBack = findViewById(R.id.btnBack);
        
        // Scientific buttons
        btnSin = findViewById(R.id.btnSin);
        btnCos = findViewById(R.id.btnCos);
        btnTan = findViewById(R.id.btnTan);
        btnLog = findViewById(R.id.btnLog);
        btnLn = findViewById(R.id.btnLn);
        btnSqrt = findViewById(R.id.btnSqrt);
        btnPow = findViewById(R.id.btnPow);
        btnFact = findViewById(R.id.btnFact);
        btnPi = findViewById(R.id.btnPi);
        btnE = findViewById(R.id.btnE);
        btnParenthesisOpen = findViewById(R.id.btnParenthesisOpen);
        btnParenthesisClose = findViewById(R.id.btnParenthesisClose);
        btnDegrees = findViewById(R.id.btnDegrees);
        btnRadians = findViewById(R.id.btnRadians);
        btnInverse = findViewById(R.id.btnInverse);
        btnSquare = findViewById(R.id.btnSquare);
        btnNcr = findViewById(R.id.btnNcr);
        btnNpr = findViewById(R.id.btnNpr);
        btnIsPrime = findViewById(R.id.btnIsPrime);
        
        // Basic calculator buttons
        btnClear = findViewById(R.id.btnClear);
        btnDelete = findViewById(R.id.btnDelete);
        btnEquals = findViewById(R.id.btnEquals);
        btnDecimal = findViewById(R.id.btnDecimal);
        btnPlusMinus = findViewById(R.id.btnPlusMinus);
        btnPercent = findViewById(R.id.btnPercent);
        btnDivide = findViewById(R.id.btnDivide);
        btnMultiply = findViewById(R.id.btnMultiply);
        btnSubtract = findViewById(R.id.btnSubtract);
        btnAdd = findViewById(R.id.btnAdd);
        
        // Number buttons
        numberButtons[0] = findViewById(R.id.btn0);
        numberButtons[1] = findViewById(R.id.btn1);
        numberButtons[2] = findViewById(R.id.btn2);
        numberButtons[3] = findViewById(R.id.btn3);
        numberButtons[4] = findViewById(R.id.btn4);
        numberButtons[5] = findViewById(R.id.btn5);
        numberButtons[6] = findViewById(R.id.btn6);
        numberButtons[7] = findViewById(R.id.btn7);
        numberButtons[8] = findViewById(R.id.btn8);
        numberButtons[9] = findViewById(R.id.btn9);
    }
    
    
    /**
     * Setup click listeners for all buttons
     */
    private void setupClickListeners() {
        // Back button
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> {
                Intent intent = new Intent(ScientificCalculatorActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            });
        }
        
        // Number buttons
        for (int i = 0; i < 10; i++) {
            final int number = i;
            if (numberButtons[i] != null) {
                numberButtons[i].setOnClickListener(v -> onNumberClick(String.valueOf(number)));
            }
        }
        
        // Basic operation buttons
        if (btnClear != null) btnClear.setOnClickListener(v -> onClearClick());
        if (btnDelete != null) btnDelete.setOnClickListener(v -> onDeleteClick());
        if (btnEquals != null) btnEquals.setOnClickListener(v -> onEqualsClick());
        if (btnDecimal != null) btnDecimal.setOnClickListener(v -> onDecimalClick());
        if (btnPlusMinus != null) btnPlusMinus.setOnClickListener(v -> onPlusMinusClick());
        if (btnPercent != null) btnPercent.setOnClickListener(v -> onPercentClick());
        if (btnDivide != null) btnDivide.setOnClickListener(v -> onOperatorClick("÷"));
        if (btnMultiply != null) btnMultiply.setOnClickListener(v -> onOperatorClick("×"));
        if (btnSubtract != null) btnSubtract.setOnClickListener(v -> onOperatorClick("-"));
        if (btnAdd != null) btnAdd.setOnClickListener(v -> onOperatorClick("+"));
        
        // Scientific function buttons
        if (btnSin != null) btnSin.setOnClickListener(v -> onScientificFunctionClick("sin"));
        if (btnCos != null) btnCos.setOnClickListener(v -> onScientificFunctionClick("cos"));
        if (btnTan != null) btnTan.setOnClickListener(v -> onScientificFunctionClick("tan"));
        if (btnLog != null) btnLog.setOnClickListener(v -> onScientificFunctionClick("log"));
        if (btnLn != null) btnLn.setOnClickListener(v -> onScientificFunctionClick("ln"));
        if (btnSqrt != null) btnSqrt.setOnClickListener(v -> onScientificFunctionClick("√"));
        if (btnPow != null) btnPow.setOnClickListener(v -> onOperatorClick("^"));
        if (btnFact != null) btnFact.setOnClickListener(v -> onScientificFunctionClick("!"));
        if (btnPi != null) btnPi.setOnClickListener(v -> onConstantClick(Math.PI));
        if (btnE != null) btnE.setOnClickListener(v -> onConstantClick(Math.E));
        if (btnParenthesisOpen != null) btnParenthesisOpen.setOnClickListener(v -> onParenthesisClick("("));
        if (btnParenthesisClose != null) btnParenthesisClose.setOnClickListener(v -> onParenthesisClick(")"));
        if (btnDegrees != null) btnDegrees.setOnClickListener(v -> onAngleModeClick(true));
        if (btnRadians != null) btnRadians.setOnClickListener(v -> onAngleModeClick(false));
        if (btnInverse != null) btnInverse.setOnClickListener(v -> onScientificFunctionClick("1/x"));
        if (btnSquare != null) btnSquare.setOnClickListener(v -> onScientificFunctionClick("x²"));
        if (btnNcr != null) btnNcr.setOnClickListener(v -> onOperatorClick("nCr"));
        if (btnNpr != null) btnNpr.setOnClickListener(v -> onOperatorClick("nPr"));
        if (btnIsPrime != null) btnIsPrime.setOnClickListener(v -> onScientificFunctionClick("isPrime"));
    }
    
    /**
     * Handle number button clicks
     */
    private void onNumberClick(String number) {
        if (isNewOperation) {
            currentNumber = number;
            isNewOperation = false;
        } else {
            currentNumber += number;
        }
        updateDisplay();
    }
    
    /**
     * Handle operator button clicks
     */
    private void onOperatorClick(String op) {
        if (!currentNumber.isEmpty()) {
            if (!operator.isEmpty()) {
                calculate();
            }
            firstOperand = Double.parseDouble(currentNumber);
            operator = op;
            expression = currentNumber + " " + operator;
            currentNumber = "";
            hasDecimal = false;
            updateDisplay();
        }
    }
    
    /**
     * Handle scientific function clicks
     */
    private void onScientificFunctionClick(String function) {
        if (!currentNumber.isEmpty()) {
            double value = Double.parseDouble(currentNumber);
            double result = 0;
            
            try {
                switch (function) {
                    case "sin":
                        result = Math.sin(isDegreeMode ? Math.toRadians(value) : value);
                        break;
                    case "cos":
                        result = Math.cos(isDegreeMode ? Math.toRadians(value) : value);
                        break;
                    case "tan":
                        result = Math.tan(isDegreeMode ? Math.toRadians(value) : value);
                        break;
                    case "log":
                        result = Math.log10(value);
                        break;
                    case "ln":
                        result = Math.log(value);
                        break;
                    case "√":
                        result = Math.sqrt(value);
                        break;
                    case "1/x":
                        result = 1 / value;
                        break;
                    case "x²":
                        result = value * value;
                        break;
                    case "x³":
                        result = value * value * value;
                        break;
                    case "!":
                        if (value >= 0 && value == (int)value && value <= 170) {
                            result = CalculatorUtils.factorial((int)value);
                        } else {
                            currentNumber = "Error";
                            updateDisplay();
                            return;
                        }
                        break;
                    case "isPrime":
                        result = CalculatorUtils.isPrime((int)value) ? 1 : 0;
                        expression = "isPrime(" + formatNumber(value) + ")";
                        currentNumber = result == 1 ? "Prime" : "Not Prime";
                        isNewOperation = true;
                        updateDisplay();
                        return;
                }
                
                expression = function + "(" + formatNumber(value) + ")";
                currentNumber = formatNumber(result);
                isNewOperation = true;
                hasDecimal = false;
                updateDisplay();
                
            } catch (Exception e) {
                currentNumber = "Error";
                updateDisplay();
            }
        }
    }
    
    /**
     * Handle constant clicks
     */
    private void onConstantClick(double constant) {
        currentNumber = formatNumber(constant);
        isNewOperation = true; // Treating constant as a result of an operation or a fresh input
        updateDisplay();
    }
    
    /**
     * Handle parenthesis clicks
     */
    private void onParenthesisClick(String parenthesis) {
        if (isNewOperation && parenthesis.equals("(")) {
            expression = "(";
            isNewOperation = false;
        } else {
            expression += parenthesis;
        }
        updateDisplay();
    }
    
    /**
     * Handle angle mode clicks — persist and update visual state
     */
    private void onAngleModeClick(boolean degreeMode) {
        isDegreeMode = degreeMode;
        AppPreferences.setAngleModeDegree(degreeMode);
        updateAngleModeButtons();
    }

    private void updateAngleModeButtons() {
        int accent = getResources().getColor(R.color.accent_color, getTheme());
        int surface = getResources().getColor(R.color.surface_variant, getTheme());
        int onAccent = getResources().getColor(R.color.operator_text_color, getTheme());
        int onSurface = getResources().getColor(R.color.primary_text_color, getTheme());
        if (btnDegrees != null) {
            btnDegrees.setBackgroundTintList(ColorStateList.valueOf(isDegreeMode ? accent : surface));
            btnDegrees.setTextColor(isDegreeMode ? onAccent : onSurface);
        }
        if (btnRadians != null) {
            btnRadians.setBackgroundTintList(ColorStateList.valueOf(!isDegreeMode ? accent : surface));
            btnRadians.setTextColor(!isDegreeMode ? onAccent : onSurface);
        }
    }
    
    /**
     * Handle equals button click
     */
    private void onEqualsClick() {
        if (!operator.isEmpty() && !currentNumber.isEmpty()) {
            calculate();
        }
    }
    
    /**
     * Handle clear button click
     */
    private void onClearClick() {
        currentNumber = "";
        expression = "";
        operator = "";
        firstOperand = 0;
        isNewOperation = true;
        hasDecimal = false;
        updateDisplay();
    }
    
    /**
     * Handle delete button click
     */
    private void onDeleteClick() {
        if (!currentNumber.isEmpty()) {
            currentNumber = currentNumber.substring(0, currentNumber.length() - 1);
            if (currentNumber.isEmpty()) {
                isNewOperation = true;
            }
            updateDisplay();
        }
    }
    
    /**
     * Handle decimal button click
     */
    private void onDecimalClick() {
        if (!hasDecimal && !isNewOperation) {
            currentNumber += ".";
            hasDecimal = true;
            updateDisplay();
        } else if (isNewOperation) {
            currentNumber = "0.";
            hasDecimal = true;
            isNewOperation = false;
            updateDisplay();
        }
    }
    
    /**
     * Handle plus/minus button click
     */
    private void onPlusMinusClick() {
        if (!currentNumber.isEmpty()) {
            if (currentNumber.startsWith("-")) {
                currentNumber = currentNumber.substring(1);
            } else {
                currentNumber = "-" + currentNumber;
            }
            updateDisplay();
        }
    }
    
    /**
     * Handle percent button click
     */
    private void onPercentClick() {
        if (!currentNumber.isEmpty()) {
            double value = Double.parseDouble(currentNumber);
            value = value / 100;
            currentNumber = formatNumber(value);
            updateDisplay();
        }
    }
    
    /**
     * Perform calculation based on current operator
     */
    private void calculate() {
        try {
            double secondOperand = Double.parseDouble(currentNumber);
            double result = 0;
            
            switch (operator) {
                case "+":
                    result = firstOperand + secondOperand;
                    break;
                case "-":
                    result = firstOperand - secondOperand;
                    break;
                case "×":
                    result = firstOperand * secondOperand;
                    break;
                case "÷":
                    if (secondOperand != 0) {
                        result = firstOperand / secondOperand;
                    } else {
                        currentNumber = "Error";
                        updateDisplay();
                        return;
                    }
                    break;
                case "^":
                    result = Math.pow(firstOperand, secondOperand);
                    break;
                case "nCr":
                    result = CalculatorUtils.combinations((int)firstOperand, (int)secondOperand);
                    break;
                case "nPr":
                    result = CalculatorUtils.permutations((int)firstOperand, (int)secondOperand);
                    break;
            }
            
            expression = firstOperand + " " + operator + " " + secondOperand + " =";
            currentNumber = formatNumber(result);
            operator = "";
            firstOperand = result;
            isNewOperation = true;
            hasDecimal = false;
            updateDisplay();
            
        } catch (NumberFormatException e) {
            currentNumber = "Error";
            updateDisplay();
        }
    }
    
    /**
     * Format number for display
     */
    private String formatNumber(double number) {
        if (Double.isInfinite(number) || Double.isNaN(number)) {
            return "Error";
        }
        
        if (number == (long) number) {
            return String.valueOf((long) number);
        } else {
            DecimalFormat df = new DecimalFormat("#.##########");
            return df.format(number);
        }
    }
    
    /**
     * Update display TextViews
     */
    private void updateDisplay() {
        if (currentNumber.isEmpty()) {
            displayTextView.setText("0");
        } else {
            displayTextView.setText(currentNumber);
        }
        
        if (expression.isEmpty()) {
            expressionTextView.setText("");
        } else {
            expressionTextView.setText(expression);
        }
    }
}
