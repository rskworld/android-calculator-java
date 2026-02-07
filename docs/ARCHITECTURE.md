# Architecture – Android Calculator App

High-level structure of the project.

**Developer:** RSK World · **Website:** https://rskworld.in

---

## Overview

- **Single-module** Android app.
- **Package:** `com.rskworld.calculator`
- **UI:** One Activity per screen; XML layouts; Material Design 3.
- **Logic:** Shared in utility classes and preferences.

---

## Application class

| Class | Role |
|-------|------|
| **CalculatorApp** | Extends `Application`. Initializes `AppPreferences` (theme), applies theme on launch, initializes **Unity Ads** (Game ID, test mode). |

---

## Activities and layouts

| Activity | Layout | Purpose |
|----------|--------|--------|
| MainActivity | activity_main.xml | Main calculator, memory, history, shortcuts to other screens. |
| ScientificCalculatorActivity | activity_scientific_calculator.xml | Scientific functions. |
| UnitConverterActivity | activity_unit_converter.xml | Unit conversion (all categories). |
| SimpleGraphingActivity | activity_simple_graphing.xml | Graphing. |
| SettingsActivity | activity_settings.xml | Theme, haptic, decimals, history limit, angle mode. |
| CurrencyConverterActivity | activity_currency_converter.xml | Currency conversion. |
| TipCalculatorActivity | activity_tip_calculator.xml | Tip and split. |
| LoanCalculatorActivity | activity_loan_calculator.xml | EMI and totals. |
| BMICalculatorActivity | activity_bmi_calculator.xml | BMI. |
| AgeCalculatorActivity | activity_age_calculator.xml | Age from dates. |
| PercentageCalculatorActivity | activity_percentage_calculator.xml | Percentage operations. |

---

## Core classes

| Class | Role |
|-------|------|
| **CalculatorUtils** | Math operations, unit conversion factors and logic, scientific functions (trig, log, etc.). Used by MainActivity, ScientificCalculatorActivity, UnitConverterActivity, and other calculators. |
| **AppPreferences** | SharedPreferences wrapper: theme (system/light/dark), haptic on/off, decimal places, history limit, angle mode (deg/rad). Used by CalculatorApp and activities. |
| **AdManager** | Unity Ads: load/show interstitial and rewarded; track load state (no `isReady` in SDK 4.x); banner size fallback (320×50, 320×90, 300×250); preload on init. |

---

## Resources

- **res/layout/** – Activity layouts (activity_*.xml).
- **res/values/** – colors.xml, strings.xml, themes.xml.
- **res/values-night/** – Dark theme colors.
- **res/drawable/** – Icons, backgrounds (e.g. ic_settings_sliders, rounded_button_background).
- **res/xml/** – backup_rules, data_extraction_rules.

---

## Build and SDK

- **Build:** Gradle (AGP 9.0.0), Java 11.
- **Min SDK:** 24. **Target/Compile SDK:** 36.
- **Dependencies:** AndroidX (core, appcompat, lifecycle), Material, ConstraintLayout, Unity Ads 4.12.1.

---

## Permissions

- `INTERNET` and `ACCESS_NETWORK_STATE` (for Unity Ads).

---

**RSK World** – https://rskworld.in · info@rskworld.com
