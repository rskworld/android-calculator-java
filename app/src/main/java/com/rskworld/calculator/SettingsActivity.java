package com.rskworld.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class SettingsActivity extends AppCompatActivity {

    private Switch switchHaptic;
    private Spinner spinnerTheme;
    private Spinner spinnerDecimals;
    private Spinner spinnerHistoryLimit;
    private Spinner spinnerAngleMode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppPreferences.init(this);
        AppPreferences.applyTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        Toolbar toolbar = findViewById(R.id.toolbarSettings);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle(R.string.settings_title);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        switchHaptic = findViewById(R.id.switchHaptic);
        spinnerTheme = findViewById(R.id.spinnerTheme);
        spinnerDecimals = findViewById(R.id.spinnerDecimals);
        spinnerHistoryLimit = findViewById(R.id.spinnerHistoryLimit);
        spinnerAngleMode = findViewById(R.id.spinnerAngleMode);

        loadCurrentValues();
        setupSpinners();
    }

    private void loadCurrentValues() {
        switchHaptic.setChecked(AppPreferences.isHapticEnabled());
    }

    private void setupSpinners() {
        // Theme
        String[] themes = {getString(R.string.theme_system), getString(R.string.theme_light), getString(R.string.theme_dark)};
        String[] themeValues = {AppPreferences.THEME_SYSTEM, AppPreferences.THEME_LIGHT, AppPreferences.THEME_DARK};
        setSpinner(spinnerTheme, themes, AppPreferences.getTheme(), themeValues, value -> {
            if (!value.equals(AppPreferences.getTheme())) {
                AppPreferences.setTheme(value);
                Toast.makeText(this, getString(R.string.theme_applied), Toast.LENGTH_SHORT).show();
                recreate();
            }
        });

        // Decimal places
        String[] decLabels = new String[9];
        String[] decValues = new String[9];
        for (int i = 0; i < 9; i++) {
            int n = i + 2;
            decLabels[i] = String.valueOf(n);
            decValues[i] = String.valueOf(n);
        }
        setSpinner(spinnerDecimals, decLabels, String.valueOf(AppPreferences.getDecimalPlaces()), decValues,
            value -> AppPreferences.setDecimalPlaces(Integer.parseInt(value)));

        // History limit
        String[] limits = {"20", "30", "50", "75", "100"};
        setSpinner(spinnerHistoryLimit, limits, String.valueOf(AppPreferences.getHistoryLimit()), limits,
            value -> AppPreferences.setHistoryLimit(Integer.parseInt(value)));

        // Angle mode (Scientific default)
        String[] angleLabels = {getString(R.string.angle_degrees), getString(R.string.angle_radians)};
        String[] angleValues = {"true", "false"};
        setSpinner(spinnerAngleMode, angleLabels, AppPreferences.isAngleModeDegree() ? "true" : "false", angleValues,
            value -> AppPreferences.setAngleModeDegree("true".equals(value)));
    }

    private void setSpinner(Spinner spinner, String[] labels, String currentValue, String[] values, OnSettingSelected listener) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, labels);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        for (int i = 0; i < values.length; i++) {
            if (values[i].equals(currentValue)) {
                spinner.setSelection(i);
                break;
            }
        }
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                listener.onSelected(values[position]);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        switchHaptic.setOnCheckedChangeListener(null);
        switchHaptic.setChecked(AppPreferences.isHapticEnabled());
        switchHaptic.setOnCheckedChangeListener((buttonView, isChecked) -> AppPreferences.setHapticEnabled(isChecked));
    }

    private interface OnSettingSelected {
        void onSelected(String value);
    }
}
