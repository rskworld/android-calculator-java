/**
 * Android Calculator App
 * 
 * Developer: RSK World
 * Website: https://rskworld.in
 * Contact: info@rskworld.com, +91 93305 39277
 * Year: 2026
 * 
 * Description: Native Android calculator using Java and Android SDK.
 * Features basic arithmetic operations, unit conversions, and material design.
 * Perfect for learning Java mobile development, Android SDK, and mobile app architecture.
 */

package com.rskworld.calculator;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import com.google.android.material.button.MaterialButton;
import android.widget.FrameLayout;
import com.unity3d.services.banners.BannerView;
import com.unity3d.services.banners.UnityBannerSize;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "CalculatorHistory";
    private static final String HISTORY_KEY = "history_list";
    private static final String MEMORY_KEY = "memory_value";

    private TextView displayTextView;
    private TextView expressionTextView;
    private MaterialButton btnClear, btnDelete, btnEquals, btnDecimal, btnPlusMinus, btnPercent;
    private MaterialButton btnDivide, btnMultiply, btnSubtract, btnAdd;
    private MaterialButton btnMC, btnMR, btnMMinus, btnMPlus;
    private ImageButton btnHistory;
    private MaterialButton[] numberButtons = new MaterialButton[10];
    private BannerView bannerAdView;
    
    // Banner size fallback when one gets "no fill": try next size
    private static final int[][] BANNER_SIZES = {{320, 50}, {320, 90}, {300, 250}};
    private int currentBannerSizeIndex = 0;

    private String currentNumber = "";
    private String expression = "";
    private String operator = "";
    private double firstOperand = 0;
    private boolean isNewOperation = true;
    private boolean hasDecimal = false;
    private List<String> historyList = new ArrayList<>();

    @Override
    @SuppressWarnings("deprecation")
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppPreferences.init(this);
        AppPreferences.applyTheme(this);
        setContentView(R.layout.activity_main);

        // Ensure window insets are handled properly - using modern API
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);
            
            // Use modern WindowInsetsController API (API 30+) instead of deprecated setSystemUiVisibility
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
            } else {
                // Fallback for older APIs (deprecated but needed for API < 30)
                int flags = View.SYSTEM_UI_FLAG_LAYOUT_STABLE | 
                            View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN;
                getWindow().getDecorView().setSystemUiVisibility(flags);
            }
        }

        loadHistory();
        initializeViews();
        ensureButtonsVisible();
        setupClickListeners();
        setupDisplayLongPress();
        updateDisplay();
        
        // Initialize Unity Ads
        initializeAds();
    }
    
    /**
     * Initialize Unity Ads (Banner and preload others)
     */
    private void initializeAds() {
        // Check if Unity Ads is initialized, if not, wait a bit and retry
        if (!AdManager.isInitialized()) {
            // Retry after a short delay (Unity Ads initialization is asynchronous)
            android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper());
            handler.postDelayed(() -> {
                if (AdManager.isInitialized()) {
                    initializeBannerAd();
                    AdManager.preloadAds();
                } else {
                    android.util.Log.w("MainActivity", "Unity Ads not initialized yet, ads will not show");
                }
            }, 1000); // Wait 1 second for initialization
            return;
        }
        
        // Preload interstitial and rewarded ads
        AdManager.preloadAds();
        
        // Initialize banner ad
        initializeBannerAd();
    }
    
    /**
     * Initialize banner ad - tries current size from BANNER_SIZES
     */
    private void initializeBannerAd() {
        if (!AdManager.isInitialized()) {
            return;
        }
        
        FrameLayout bannerContainer = findViewById(R.id.bannerAdContainer);
        if (bannerContainer == null) {
            return;
        }
        
        // Remove previous banner if retrying with different size
        if (bannerAdView != null) {
            try {
                bannerAdView.destroy();
            } catch (Exception ignored) {}
            bannerContainer.removeAllViews();
            bannerAdView = null;
        }
        
        if (currentBannerSizeIndex >= BANNER_SIZES.length) {
            android.util.Log.d("MainActivity", "Banner: all sizes tried, no fill. Retry later.");
            currentBannerSizeIndex = 0;
            scheduleBannerRetry();
            return;
        }
        
        int w = BANNER_SIZES[currentBannerSizeIndex][0];
        int h = BANNER_SIZES[currentBannerSizeIndex][1];
        android.util.Log.d("MainActivity", "Banner ad loading with size " + w + "x" + h);
        
        try {
            bannerAdView = new BannerView(this, AdManager.getBannerAdUnitId(), new UnityBannerSize(w, h));
            bannerAdView.setListener(new com.unity3d.services.banners.BannerView.IListener() {
                @Override
                public void onBannerLoaded(BannerView bv) {
                    android.util.Log.d("MainActivity", "Banner ad loaded successfully (" + w + "x" + h + ")");
                    if (bannerContainer != null) {
                        bannerContainer.setVisibility(View.VISIBLE);
                    }
                }
                
                @Override
                public void onBannerShown(BannerView bv) {
                    android.util.Log.d("MainActivity", "Banner ad shown");
                }
                
                @Override
                public void onBannerClick(BannerView bv) {
                    android.util.Log.d("MainActivity", "Banner ad clicked");
                }
                
                @Override
                public void onBannerFailedToLoad(BannerView bv, com.unity3d.services.banners.BannerErrorInfo errorInfo) {
                    boolean noFill = (errorInfo.errorCode == com.unity3d.services.banners.BannerErrorCode.NO_FILL);
                    if (bannerContainer != null) {
                        bannerContainer.setVisibility(View.GONE);
                    }
                    if (noFill) {
                        android.util.Log.d("MainActivity", "Banner no fill for " + w + "x" + h + ", trying next size...");
                        currentBannerSizeIndex++;
                        initializeBannerAd(); // Try next size
                    } else {
                        android.util.Log.e("MainActivity", "Banner ad failed: " + errorInfo.errorMessage);
                        android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper());
                        handler.postDelayed(() -> {
                            if (AdManager.isInitialized() && MainActivity.this.bannerAdView != null) {
                                MainActivity.this.bannerAdView.load();
                            }
                        }, 30000);
                    }
                }
                
                @Override
                public void onBannerLeftApplication(BannerView bv) {
                    android.util.Log.d("MainActivity", "User left app after clicking banner");
                }
            });
            bannerContainer.addView(bannerAdView);
            bannerAdView.load();
        } catch (Exception e) {
            android.util.Log.e("MainActivity", "Error initializing banner ad: " + e.getMessage());
            currentBannerSizeIndex++;
            initializeBannerAd();
        }
    }
    
    /** Retry banner load from first size after a delay (e.g. when all sizes got no fill). */
    private void scheduleBannerRetry() {
        android.os.Handler handler = new android.os.Handler(android.os.Looper.getMainLooper());
        handler.postDelayed(() -> {
            if (AdManager.isInitialized() && !isFinishing()) {
                currentBannerSizeIndex = 0;
                initializeBannerAd();
            }
        }, 60000); // Retry after 1 minute
    }
    
    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Clean up banner ad
        if (bannerAdView != null) {
            bannerAdView.destroy();
        }
    }
    
    @Override
    protected void onPause() {
        super.onPause();
        // Don't destroy banner on pause - just pause it
        // This prevents "No fill" errors when returning to the activity
        if (bannerAdView != null) {
            // Only destroy if activity is finishing
            if (isFinishing()) {
                bannerAdView.destroy();
                bannerAdView = null;
            }
        }
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        // Reinitialize banner ad if needed
        if (AdManager.isInitialized() && bannerAdView == null) {
            initializeBannerAd();
        }
    }
    
    /**
     * Ensure all buttons are visible
     */
    private void ensureButtonsVisible() {
        // Ensure all number buttons are visible
        for (int i = 0; i < 10; i++) {
            if (numberButtons[i] != null) {
                numberButtons[i].setVisibility(View.VISIBLE);
            }
        }
        // Ensure operator buttons are visible
        if (btnClear != null) btnClear.setVisibility(View.VISIBLE);
        if (btnDelete != null) btnDelete.setVisibility(View.VISIBLE);
        if (btnEquals != null) btnEquals.setVisibility(View.VISIBLE);
        if (btnDecimal != null) btnDecimal.setVisibility(View.VISIBLE);
        if (btnPlusMinus != null) btnPlusMinus.setVisibility(View.VISIBLE);
        if (btnPercent != null) btnPercent.setVisibility(View.VISIBLE);
        if (btnDivide != null) btnDivide.setVisibility(View.VISIBLE);
        if (btnMultiply != null) btnMultiply.setVisibility(View.VISIBLE);
        if (btnSubtract != null) btnSubtract.setVisibility(View.VISIBLE);
        if (btnAdd != null) btnAdd.setVisibility(View.VISIBLE);
        if (btnMC != null) btnMC.setVisibility(View.VISIBLE);
        if (btnMR != null) btnMR.setVisibility(View.VISIBLE);
        if (btnMMinus != null) btnMMinus.setVisibility(View.VISIBLE);
        if (btnMPlus != null) btnMPlus.setVisibility(View.VISIBLE);
    }
    
    /**
     * Initialize all UI components
     */
    private void initializeViews() {
        displayTextView = findViewById(R.id.displayTextView);
        expressionTextView = findViewById(R.id.expressionTextView);
        btnHistory = findViewById(R.id.btnHistory);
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
        btnMC = findViewById(R.id.btnMC);
        btnMR = findViewById(R.id.btnMR);
        btnMMinus = findViewById(R.id.btnMMinus);
        btnMPlus = findViewById(R.id.btnMPlus);
        
        // Initialize number buttons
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

    private void performHaptic(View view) {
        if (view != null && AppPreferences.isHapticEnabled()) {
            view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY);
        }
    }

    private void setupDisplayLongPress() {
        displayTextView.setOnLongClickListener(v -> {
            String toCopy = currentNumber.isEmpty() || currentNumber.equals("Error") ? "0" : currentNumber;
            ClipboardManager cm = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            if (cm != null) {
                cm.setPrimaryClip(ClipData.newPlainText("result", toCopy));
                Toast.makeText(this, getString(R.string.copied_to_clipboard), Toast.LENGTH_SHORT).show();
                performHaptic(v);
            }
            return true;
        });
    }
    
    
    /**
     * Setup click listeners for all buttons
     */
    private void setupClickListeners() {
        for (int i = 0; i < 10; i++) {
            final int n = i;
            if (numberButtons[i] != null) {
                numberButtons[i].setOnClickListener(v -> { performHaptic(v); onNumberClick(String.valueOf(n)); });
            }
        }
        setClickWithHaptic(btnClear, this::onClearClick);
        setClickWithHaptic(btnDelete, this::onDeleteClick);
        setClickWithHaptic(btnEquals, this::onEqualsClick);
        setClickWithHaptic(btnDecimal, this::onDecimalClick);
        setClickWithHaptic(btnPlusMinus, this::onPlusMinusClick);
        setClickWithHaptic(btnPercent, this::onPercentClick);
        setClickWithHaptic(btnDivide, () -> onOperatorClick("÷"));
        setClickWithHaptic(btnMultiply, () -> onOperatorClick("×"));
        setClickWithHaptic(btnSubtract, () -> onOperatorClick("-"));
        setClickWithHaptic(btnAdd, () -> onOperatorClick("+"));
        if (btnHistory != null) btnHistory.setOnClickListener(v -> { performHaptic(v); showHistoryDialog(); });

        View btnSettings = findViewById(R.id.btnSettings);
        if (btnSettings != null) btnSettings.setOnClickListener(v -> {
            performHaptic(v);
            startActivity(new Intent(this, SettingsActivity.class));
        });
        Button btnConverter = findViewById(R.id.btnConverter);
        if (btnConverter != null) btnConverter.setOnClickListener(v -> { performHaptic(v); startActivity(new Intent(this, UnitConverterActivity.class)); });
        Button btnScientific = findViewById(R.id.btnScientific);
        if (btnScientific != null) btnScientific.setOnClickListener(v -> { performHaptic(v); startActivity(new Intent(this, ScientificCalculatorActivity.class)); });
        Button btnGraphing = findViewById(R.id.btnGraphing);
        if (btnGraphing != null) btnGraphing.setOnClickListener(v -> { performHaptic(v); startActivity(new Intent(this, SimpleGraphingActivity.class)); });
        Button btnCurrency = findViewById(R.id.btnCurrency);
        if (btnCurrency != null) btnCurrency.setOnClickListener(v -> { performHaptic(v); startActivity(new Intent(this, CurrencyConverterActivity.class)); });
        Button btnTip = findViewById(R.id.btnTip);
        if (btnTip != null) btnTip.setOnClickListener(v -> { performHaptic(v); startActivity(new Intent(this, TipCalculatorActivity.class)); });
        Button btnLoan = findViewById(R.id.btnLoan);
        if (btnLoan != null) btnLoan.setOnClickListener(v -> { performHaptic(v); startActivity(new Intent(this, LoanCalculatorActivity.class)); });
        Button btnBMI = findViewById(R.id.btnBMI);
        if (btnBMI != null) btnBMI.setOnClickListener(v -> { performHaptic(v); startActivity(new Intent(this, BMICalculatorActivity.class)); });
        Button btnAge = findViewById(R.id.btnAge);
        if (btnAge != null) btnAge.setOnClickListener(v -> { performHaptic(v); startActivity(new Intent(this, AgeCalculatorActivity.class)); });
        Button btnPercentage = findViewById(R.id.btnPercentage);
        if (btnPercentage != null) btnPercentage.setOnClickListener(v -> { performHaptic(v); startActivity(new Intent(this, PercentageCalculatorActivity.class)); });

        setClickWithHaptic(btnMC, this::onMCClick);
        setClickWithHaptic(btnMR, this::onMRClick);
        setClickWithHaptic(btnMMinus, this::onMMinusClick);
        setClickWithHaptic(btnMPlus, this::onMPlusClick);
    }

    private void setClickWithHaptic(View view, Runnable action) {
        if (view != null) view.setOnClickListener(v -> { performHaptic(v); action.run(); });
    }

    private void onMCClick() {
        getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit().remove(MEMORY_KEY).apply();
        Toast.makeText(this, getString(R.string.memory_cleared), Toast.LENGTH_SHORT).show();
    }

    private void onMRClick() {
        double mem = getSharedPreferences(PREFS_NAME, MODE_PRIVATE).getFloat(MEMORY_KEY, 0f);
        currentNumber = formatNumber(mem);
        isNewOperation = true;
        updateDisplay();
    }

    private void onMMinusClick() {
        try {
            double val = currentNumber.isEmpty() || currentNumber.equals("Error") ? 0 : Double.parseDouble(currentNumber);
            SharedPreferences p = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
            float m = p.getFloat(MEMORY_KEY, 0f);
            p.edit().putFloat(MEMORY_KEY, (float) (m - val)).apply();
        } catch (NumberFormatException ignored) {}
    }

    private void onMPlusClick() {
        try {
            double val = currentNumber.isEmpty() || currentNumber.equals("Error") ? 0 : Double.parseDouble(currentNumber);
            SharedPreferences p = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
            float m = p.getFloat(MEMORY_KEY, 0f);
            p.edit().putFloat(MEMORY_KEY, (float) (m + val)).apply();
        } catch (NumberFormatException ignored) {}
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
            try {
                firstOperand = Double.parseDouble(currentNumber);
                operator = op;
                expression = currentNumber + " " + operator;
                currentNumber = "";
                hasDecimal = false;
                updateDisplay();
            } catch (NumberFormatException e) {
                currentNumber = "Error";
                updateDisplay();
            }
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
        if (!currentNumber.isEmpty() && !currentNumber.equals("Error")) {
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
        if (!currentNumber.isEmpty() && !currentNumber.equals("Error")) {
            try {
                double value = Double.parseDouble(currentNumber);
                value = value / 100;
                currentNumber = formatNumber(value);
                updateDisplay();
            } catch (NumberFormatException e) {
                currentNumber = "Error";
                updateDisplay();
            }
        }
    }
    
    /**
     * Perform calculation based on current operator
     */
    private void calculate() {
        try {
            double secondOperand = Double.parseDouble(currentNumber);
            double result = 0;
            boolean error = false;
            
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
                        error = true;
                    }
                    break;
            }
            
            if (error) {
                currentNumber = "Error";
            } else {
                String fullExpression = firstOperand + " " + operator + " " + secondOperand + " = " + formatNumber(result);
                saveHistoryItem(fullExpression);
                
                // Show interstitial ad after calculation (with frequency control)
                AdManager.showInterstitial(this);
                
                expression = firstOperand + " " + operator + " " + secondOperand + " =";
                currentNumber = formatNumber(result);
                firstOperand = result;
            }
            
            operator = "";
            isNewOperation = true;
            hasDecimal = false;
            updateDisplay();
            
        } catch (NumberFormatException e) {
            currentNumber = "Error";
            updateDisplay();
        }
    }
    
    private String formatNumber(double number) {
        try {
            int decimals = AppPreferences.getDecimalPlaces();
            if (decimals < 2) decimals = 6;
            if (decimals > 10) decimals = 10;
            String pattern = "#." + "#".repeat(decimals);
            DecimalFormat df = new DecimalFormat(pattern);
            return df.format(number);
        } catch (Exception e) {
            DecimalFormat df = new DecimalFormat("#.######");
            return df.format(number);
        }
    }
    
    /**
     * Update display TextViews - ensure text is always visible
     */
    private void updateDisplay() {
        if (displayTextView != null) {
            String displayText = currentNumber.isEmpty() ? "0" : currentNumber;
            displayTextView.setText(displayText);
            displayTextView.setVisibility(View.VISIBLE);
            displayTextView.requestLayout();
            displayTextView.invalidate();
            // Force redraw
            displayTextView.post(() -> {
                displayTextView.invalidate();
                displayTextView.requestLayout();
            });
        }
        if (expressionTextView != null) {
            expressionTextView.setText(expression);
            expressionTextView.setVisibility(expression.isEmpty() ? View.INVISIBLE : View.VISIBLE);
            expressionTextView.requestLayout();
            expressionTextView.invalidate();
        }
    }
    
    // --- History Logic ---
    
    private void loadHistory() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        Set<String> set = prefs.getStringSet(HISTORY_KEY, new HashSet<>());
        historyList = new ArrayList<>(set);
    }
    
    private void saveHistoryItem(String item) {
        historyList.add(0, item);
        int limit = AppPreferences.getHistoryLimit();
        while (historyList.size() > limit) historyList.remove(historyList.size() - 1);
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        prefs.edit().putStringSet(HISTORY_KEY, new HashSet<>(historyList)).apply();
    }

    private void showHistoryDialog() {
        if (historyList.isEmpty()) {
            Toast.makeText(this, getString(R.string.history_empty), Toast.LENGTH_SHORT).show();
            return;
        }
        String[] items = historyList.toArray(new String[0]);
        
        // Create a custom ListView with better spacing
        android.widget.ListView listView = new android.widget.ListView(this);
        listView.setPadding(0, 16, 0, 16);
        
        android.widget.ArrayAdapter<String> adapter = new android.widget.ArrayAdapter<String>(this,
            android.R.layout.simple_list_item_1, items) {
            @Override
            public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View view = super.getView(position, convertView, parent);
                android.widget.TextView textView = (android.widget.TextView) view.findViewById(android.R.id.text1);
                textView.setTextSize(16f);
                textView.setPadding(48, 24, 48, 24);
                textView.setMaxLines(2);
                textView.setEllipsize(android.text.TextUtils.TruncateAt.END);
                return view;
            }
        };
        listView.setAdapter(adapter);
        listView.setDividerHeight(1);
        
        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle(R.string.history_title)
                .setView(listView)
                .setPositiveButton(getString(android.R.string.ok), null)
                .setNeutralButton("Clear All", (d, which) -> {
                    historyList.clear();
                    getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit().remove(HISTORY_KEY).apply();
                    Toast.makeText(MainActivity.this, getString(R.string.history_cleared), Toast.LENGTH_SHORT).show();
                })
                .create();
        
        listView.setOnItemClickListener((parent, view, position, id) -> {
            String selected = items[position];
            if (selected.contains("=")) {
                currentNumber = selected.split("=")[1].trim();
                isNewOperation = false;
                updateDisplay();
            }
            dialog.dismiss();
        });
        
        dialog.show();
    }
}
