# Changelog

All notable changes to the Android Calculator App are documented in this file.

**Developer:** RSK World · **Website:** https://rskworld.in

---

## [1.0.0] - 2026

### Added

- **Main Calculator**
  - Basic arithmetic (+, −, ×, ÷)
  - Percentage (%), decimal, positive/negative (+/-)
  - Memory: MC, MR, M+, M−
  - History with list dialog; clear all; copy result on long-press
  - Expression display
  - Division by zero and invalid input handling

- **Scientific Calculator**
  - sin, cos, tan and inverse (arcsin, arccos, arctan)
  - sinh, cosh, tanh
  - log10, ln, log2, exp, exp10, exp2
  - sqrt, cbrt, power (x^y)
  - abs, ceil, floor, round
  - gcd, lcm
  - Degree / Radian angle mode (via Settings)

- **Unit Converter**
  - Categories: Length, Weight, Temperature, Volume, Area, Speed, Energy, Pressure, Power, Time
  - Bidirectional conversion with swap
  - Real-time conversion as you type
  - User-friendly category names

- **Currency Converter**
  - Predefined exchange rates
  - From/To currency selection and amount conversion

- **Tip Calculator**
  - Bill amount, tip percentage (slider), number of people
  - Tip amount, total amount, per-person split

- **Loan Calculator**
  - Loan amount, interest rate (%), tenure (months)
  - EMI, total interest, total payment

- **BMI Calculator**
  - Height and weight in multiple units (metric/imperial)
  - BMI value and category (Underweight, Normal, Overweight, Obese)

- **Age Calculator**
  - Birth date and current date (date pickers)
  - Age in years, months, and days

- **Percentage Calculator**
  - Percentage of a value
  - Increase by percentage, decrease by percentage

- **Graphing**
  - Simple graphing for math functions (SimpleGraphingActivity)

- **Settings**
  - Theme: System / Light / Dark
  - Haptic feedback toggle
  - Decimal places (display)
  - History limit
  - Scientific angle mode (Degrees / Radians)

- **Unity Ads**
  - Banner ads (multi-size fallback: 320×50, 320×90, 300×250)
  - Interstitial ads (shown every 5 calculations)
  - Rewarded ads (integration ready)
  - Game ID and ad unit IDs configurable in code

- **UI/UX**
  - Material Design 3
  - Compact layout so all calculator buttons fit on screen
  - Light and dark theme support (values/colors.xml, values-night)
  - Responsive layouts

### Technical

- Package: `com.rskworld.calculator`
- Min SDK 24, Target SDK 36, Java 11
- Dependencies: AndroidX (core, appcompat, lifecycle), Material, ConstraintLayout, Unity Ads 4.12.1
- Permissions: INTERNET, ACCESS_NETWORK_STATE

---

**Developed with ❤️ by RSK World**
