# Android Calculator App

**Developer:** RSK World  
**Website:** https://rskworld.in  
**Contact:** info@rskworld.com, +91 93305 39277  
**Year:** 2026

A native Android calculator application built with **Java** and **Android SDK**. It includes a main calculator, scientific calculator, unit converter, currency/tip/loan/BMI/age/percentage calculators, simple graphing, settings, and **Unity Ads** integration. The UI follows Material Design 3 and supports light/dark themes.

---

## Features

### Main Calculator
- Basic arithmetic (+, −, ×, ÷), percentage (%), decimal, +/- (sign toggle)
- Memory: MC, MR, M+, M−
- History (list dialog, clear all, copy on tap)
- Expression display; long-press result to copy
- AC (all clear), ⌫ (backspace)
- Shortcuts to Scientific, Graphing, Currency, Tip, Loan, BMI, Age, Percentage

### Scientific Calculator
- Trigonometry (sin, cos, tan, arcsin, arccos, arctan), hyperbolic (sinh, cosh, tanh)
- log10, ln, log2, exp, exp10, exp2; sqrt, cbrt, power (x^y)
- abs, ceil, floor, round; gcd, lcm
- Degree / Radian mode (via Settings)

### Unit Converter
- Categories: Length, Weight, Temperature, Volume, Area, Speed, Energy, Pressure, Power, Time
- From/To units, swap, real-time conversion

### Other Calculators
- **Currency** – Predefined exchange rates, from/to amount
- **Tip** – Bill amount, tip %, split by people
- **Loan** – EMI, total interest, total payment
- **BMI** – Height/weight, multiple units, category
- **Age** – Birth date → age in years, months, days
- **Percentage** – % of, increase by %, decrease by %

### Graphing
- Simple graphing for math functions

### Settings
- Theme (System / Light / Dark), haptic feedback, decimal places, history limit, angle mode (Deg/Rad)

### Unity Ads
- Banner (multi-size fallback), Interstitial (every 5 calculations), Rewarded (integration ready)

---

## Technologies

- **Java 11** · **Android SDK** (min 24, target 36)
- **Material Design 3** · **AndroidX** · **Gradle** (AGP 9.0.0)
- **Unity Ads** 4.12.1

---

## Project structure

```
app/
├── src/main/
│   ├── java/com/rskworld/calculator/
│   │   ├── MainActivity.java
│   │   ├── CalculatorApp.java
│   │   ├── CalculatorUtils.java
│   │   ├── AppPreferences.java
│   │   ├── AdManager.java
│   │   ├── UnitConverterActivity.java
│   │   ├── ScientificCalculatorActivity.java
│   │   ├── SimpleGraphingActivity.java
│   │   ├── SettingsActivity.java
│   │   ├── CurrencyConverterActivity.java
│   │   ├── TipCalculatorActivity.java
│   │   ├── LoanCalculatorActivity.java
│   │   ├── BMICalculatorActivity.java
│   │   ├── AgeCalculatorActivity.java
│   │   └── PercentageCalculatorActivity.java
│   ├── res/layout/   (activity_*.xml)
│   ├── res/values/  (colors, strings, themes)
│   └── AndroidManifest.xml
├── build.gradle
└── proguard-rules.pro
```

---

## Installation

### Prerequisites
- Android Studio (Arctic Fox or later)
- JDK 11 or later
- Android SDK (API 24+)

### Quick start
1. Clone or download the project (open the **root** folder that contains `app/` and `gradlew`).
2. In Android Studio: **File → Open** → select the project root.
3. Wait for **Gradle Sync** to finish.
4. Connect a device or start an emulator, then click **Run**.

### Command line
```bash
./gradlew installDebug        # macOS/Linux
gradlew.bat installDebug      # Windows
```

**Detailed steps:** see [docs/INSTALL.md](docs/INSTALL.md).

---

## Documentation

| Document | Description |
|----------|-------------|
| [docs/INSTALL.md](docs/INSTALL.md) | Detailed installation and troubleshooting |
| [docs/FEATURES.md](docs/FEATURES.md) | Full feature list |
| [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md) | Project architecture and main classes |
| [CHANGELOG.md](CHANGELOG.md) | Version history |
| [CONTRIBUTING.md](CONTRIBUTING.md) | How to contribute |
| [LICENSE](LICENSE) | MIT License |

---

## Usage (summary)

- **Calculator:** Tap numbers and operators, then =; use AC / ⌫; use History from the header.
- **Scientific:** Open from main screen; use trig, log, power, etc.; angle mode from Settings.
- **Unit converter:** Choose category and from/to units, enter value; result updates as you type.
- **Other tools:** Open from main screen shortcuts; fill inputs and use Calculate/Clear as needed.
- **Settings:** Theme, haptic, decimal places, history limit, angle mode.

---

## License

This project is licensed under the **MIT License**. See [LICENSE](LICENSE) for the full text.

---

## Contributing

Contributions and feedback are welcome. See [CONTRIBUTING.md](CONTRIBUTING.md) and contact:

- **Email:** info@rskworld.com  
- **Website:** https://rskworld.in  
- **Phone:** +91 93305 39277  

---

**Developed with ❤️ by RSK World**  
*Empowering developers with quality educational resources*
