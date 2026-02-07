/**
 * Android Calculator App - Utility Class
 * 
 * Developer: RSK World
 * Website: https://rskworld.in
 * Contact: info@rskworld.com, +91 93305 39277
 * Year: 2026
 * 
 * Description: Utility class for unit conversions and helper functions.
 * Part of the Android Calculator App using Java and Android SDK.
 */

package com.rskworld.calculator;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

/**
 * Utility class for calculator operations and unit conversions
 */
public class CalculatorUtils {
    
    // Unit conversion factors
    private static final Map<String, Map<String, Double>> CONVERSION_FACTORS = new HashMap<>();
    
    static {
        // Length conversions (to meters)
        Map<String, Double> lengthConversions = new HashMap<>();
        lengthConversions.put("meter", 1.0);
        lengthConversions.put("kilometer", 0.001);
        lengthConversions.put("centimeter", 100.0);
        lengthConversions.put("millimeter", 1000.0);
        lengthConversions.put("mile", 0.000621371);
        lengthConversions.put("yard", 1.09361);
        lengthConversions.put("foot", 3.28084);
        lengthConversions.put("inch", 39.3701);
        CONVERSION_FACTORS.put("length", lengthConversions);
        
        // Weight conversions (to kilograms)
        Map<String, Double> weightConversions = new HashMap<>();
        weightConversions.put("kilogram", 1.0);
        weightConversions.put("gram", 1000.0);
        weightConversions.put("milligram", 1000000.0);
        weightConversions.put("pound", 2.20462);
        weightConversions.put("ounce", 35.274);
        weightConversions.put("ton", 0.001);
        CONVERSION_FACTORS.put("weight", weightConversions);
        
        // Temperature conversions (special handling)
        Map<String, Double> tempConversions = new HashMap<>();
        tempConversions.put("celsius", 1.0);
        tempConversions.put("fahrenheit", 1.0);
        tempConversions.put("kelvin", 1.0);
        CONVERSION_FACTORS.put("temperature", tempConversions);
        
        // Volume conversions (to liters)
        Map<String, Double> volumeConversions = new HashMap<>();
        volumeConversions.put("liter", 1.0);
        volumeConversions.put("milliliter", 1000.0);
        volumeConversions.put("gallon", 0.264172);
        volumeConversions.put("quart", 1.05669);
        volumeConversions.put("pint", 2.11338);
        volumeConversions.put("cup", 4.22675);
        volumeConversions.put("fluid_ounce", 33.814);
        CONVERSION_FACTORS.put("volume", volumeConversions);
        
        // Area conversions (to square meters)
        Map<String, Double> areaConversions = new HashMap<>();
        areaConversions.put("square_meter", 1.0);
        areaConversions.put("square_kilometer", 0.000001);
        areaConversions.put("square_centimeter", 10000.0);
        areaConversions.put("square_mile", 0.000000386102);
        areaConversions.put("acre", 0.000247105);
        areaConversions.put("hectare", 0.0001);
        areaConversions.put("square_foot", 10.7639);
        areaConversions.put("square_inch", 1550.0);
        CONVERSION_FACTORS.put("area", areaConversions);
        
        // Speed conversions (to meters per second)
        Map<String, Double> speedConversions = new HashMap<>();
        speedConversions.put("meter_per_second", 1.0);
        speedConversions.put("kilometer_per_hour", 3.6);
        speedConversions.put("mile_per_hour", 2.23694);
        speedConversions.put("foot_per_second", 3.28084);
        speedConversions.put("knot", 1.94384);
        CONVERSION_FACTORS.put("speed", speedConversions);
        
        // Energy conversions (to joules)
        Map<String, Double> energyConversions = new HashMap<>();
        energyConversions.put("joule", 1.0);
        energyConversions.put("kilojoule", 0.001);
        energyConversions.put("calorie", 0.239006);
        energyConversions.put("kilocalorie", 0.000239006);
        energyConversions.put("watt_hour", 0.000277778);
        energyConversions.put("kilowatt_hour", 0.000000277778);
        energyConversions.put("btu", 0.000947817);
        CONVERSION_FACTORS.put("energy", energyConversions);
        
        // Pressure conversions (to pascals)
        Map<String, Double> pressureConversions = new HashMap<>();
        pressureConversions.put("pascal", 1.0);
        pressureConversions.put("kilopascal", 0.001);
        pressureConversions.put("bar", 0.00001);
        pressureConversions.put("psi", 0.000145038);
        pressureConversions.put("atmosphere", 0.00000986923);
        pressureConversions.put("torr", 0.00750062);
        CONVERSION_FACTORS.put("pressure", pressureConversions);
        
        // Power conversions (to watts)
        Map<String, Double> powerConversions = new HashMap<>();
        powerConversions.put("watt", 1.0);
        powerConversions.put("kilowatt", 0.001);
        powerConversions.put("horsepower", 0.00134102);
        powerConversions.put("btu_per_hour", 3.41214);
        CONVERSION_FACTORS.put("power", powerConversions);
        
        // Time conversions (to seconds)
        Map<String, Double> timeConversions = new HashMap<>();
        timeConversions.put("second", 1.0);
        timeConversions.put("minute", 0.0166667);
        timeConversions.put("hour", 0.000277778);
        timeConversions.put("day", 0.0000115741);
        timeConversions.put("week", 0.00000165344);
        timeConversions.put("month", 0.000000380517);
        timeConversions.put("year", 0.0000000317098);
        CONVERSION_FACTORS.put("time", timeConversions);
    }
    
    /**
     * Convert units within the same category
     */
    public static double convertUnits(double value, String fromUnit, String toUnit, String category) {
        if (category.equals("temperature")) {
            return convertTemperature(value, fromUnit, toUnit);
        }
        
        Map<String, Double> conversions = CONVERSION_FACTORS.get(category);
        if (conversions == null) {
            throw new IllegalArgumentException("Unknown conversion category: " + category);
        }
        
        Double fromFactor = conversions.get(fromUnit.toLowerCase());
        Double toFactor = conversions.get(toUnit.toLowerCase());
        
        if (fromFactor == null || toFactor == null) {
            throw new IllegalArgumentException("Unknown unit for conversion");
        }
        
        // Convert to base unit, then to target unit
        double baseValue = value / fromFactor;
        return baseValue * toFactor;
    }
    
    /**
     * Convert temperature units (special handling)
     */
    private static double convertTemperature(double value, String fromUnit, String toUnit) {
        fromUnit = fromUnit.toLowerCase();
        toUnit = toUnit.toLowerCase();
        
        // Convert to Celsius first
        double celsius;
        switch (fromUnit) {
            case "celsius":
                celsius = value;
                break;
            case "fahrenheit":
                celsius = (value - 32) * 5 / 9;
                break;
            case "kelvin":
                celsius = value - 273.15;
                break;
            default:
                throw new IllegalArgumentException("Unknown temperature unit: " + fromUnit);
        }
        
        // Convert from Celsius to target unit
        switch (toUnit) {
            case "celsius":
                return celsius;
            case "fahrenheit":
                return celsius * 9 / 5 + 32;
            case "kelvin":
                return celsius + 273.15;
            default:
                throw new IllegalArgumentException("Unknown temperature unit: " + toUnit);
        }
    }
    
    /**
     * Format number for display
     */
    public static String formatNumber(double number) {
        if (number == (long) number) {
            return String.valueOf((long) number);
        } else {
            DecimalFormat df = new DecimalFormat("#.##########");
            return df.format(number);
        }
    }
    
    /**
     * Validate if a string represents a valid number
     */
    public static boolean isValidNumber(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }
        
        try {
            Double.parseDouble(input);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    /**
     * Get available units for a category
     */
    public static String[] getAvailableUnits(String category) {
        Map<String, Double> conversions = CONVERSION_FACTORS.get(category);
        if (conversions == null) {
            return new String[0];
        }
        
        return conversions.keySet().toArray(new String[0]);
    }
    
    /**
     * Get all available conversion categories
     */
    public static String[] getConversionCategories() {
        return CONVERSION_FACTORS.keySet().toArray(new String[0]);
    }
    
    /**
     * Calculate percentage
     */
    public static double calculatePercentage(double value, double percentage) {
        return value * (percentage / 100);
    }
    
    /**
     * Calculate square root
     */
    public static double squareRoot(double value) {
        if (value < 0) {
            throw new IllegalArgumentException("Cannot calculate square root of negative number");
        }
        return Math.sqrt(value);
    }
    
    /**
     * Calculate power
     */
    public static double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }
    
    /**
     * Calculate factorial
     */
    public static double factorial(int n) {
        if (n < 0) return 0;
        if (n == 0 || n == 1) return 1;
        
        double result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    
    /**
     * Check if a number is prime
     */
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n <= 3) {
            return true;
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }
        
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Calculate Permutations (nPr)
     */
    public static double permutations(int n, int r) {
        if (n < r || n < 0 || r < 0) return 0;
        double result = 1;
        for (int i = 0; i < r; i++) {
            result *= (n - i);
        }
        return result;
    }
    
    /**
     * Calculate Combinations (nCr)
     */
    public static double combinations(int n, int r) {
        if (n < r || n < 0 || r < 0) return 0;
        if (r == 0 || r == n) return 1;
        if (r > n / 2) r = n - r;
        
        double result = 1;
        for (int i = 1; i <= r; i++) {
            result *= (n - i + 1);
            result /= i;
        }
        return Math.round(result);
    }
    
    /**
     * Calculate inverse sine (arcsin)
     */
    public static double arcsin(double value) {
        if (value < -1 || value > 1) {
            throw new IllegalArgumentException("Value must be between -1 and 1");
        }
        return Math.asin(value);
    }
    
    /**
     * Calculate inverse cosine (arccos)
     */
    public static double arccos(double value) {
        if (value < -1 || value > 1) {
            throw new IllegalArgumentException("Value must be between -1 and 1");
        }
        return Math.acos(value);
    }
    
    /**
     * Calculate inverse tangent (arctan)
     */
    public static double arctan(double value) {
        return Math.atan(value);
    }
    
    /**
     * Calculate hyperbolic sine
     */
    public static double sinh(double value) {
        return Math.sinh(value);
    }
    
    /**
     * Calculate hyperbolic cosine
     */
    public static double cosh(double value) {
        return Math.cosh(value);
    }
    
    /**
     * Calculate hyperbolic tangent
     */
    public static double tanh(double value) {
        return Math.tanh(value);
    }
    
    /**
     * Calculate natural logarithm (base e)
     */
    public static double ln(double value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Value must be positive");
        }
        return Math.log(value);
    }
    
    /**
     * Calculate logarithm base 10
     */
    public static double log10(double value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Value must be positive");
        }
        return Math.log10(value);
    }
    
    /**
     * Calculate logarithm base 2
     */
    public static double log2(double value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Value must be positive");
        }
        return Math.log(value) / Math.log(2);
    }
    
    /**
     * Calculate e raised to the power of x
     */
    public static double exp(double value) {
        return Math.exp(value);
    }
    
    /**
     * Calculate 10 raised to the power of x
     */
    public static double exp10(double value) {
        return Math.pow(10, value);
    }
    
    /**
     * Calculate 2 raised to the power of x
     */
    public static double exp2(double value) {
        return Math.pow(2, value);
    }
    
    /**
     * Calculate cube root
     */
    public static double cbrt(double value) {
        return Math.cbrt(value);
    }
    
    /**
     * Calculate absolute value
     */
    public static double abs(double value) {
        return Math.abs(value);
    }
    
    /**
     * Calculate ceiling (round up)
     */
    public static double ceil(double value) {
        return Math.ceil(value);
    }
    
    /**
     * Calculate floor (round down)
     */
    public static double floor(double value) {
        return Math.floor(value);
    }
    
    /**
     * Calculate round
     */
    public static long round(double value) {
        return Math.round(value);
    }
    
    /**
     * Calculate greatest common divisor (GCD)
     */
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return Math.abs(a);
    }
    
    /**
     * Calculate least common multiple (LCM)
     */
    public static int lcm(int a, int b) {
        return Math.abs(a * b) / gcd(a, b);
    }
}
