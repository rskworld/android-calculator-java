/**
 * Android Calculator App - Simple Graphing Activity
 * 
 * Developer: RSK World
 * Website: https://rskworld.in
 * Contact: info@rskworld.com, +91 93305 39277
 * Year: 2026
 * 
 * Description: Simple graphing calculator using custom drawing without external dependencies.
 * Part of the Android Calculator App using Java and Android SDK.
 */

package com.rskworld.calculator;

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SimpleGraphingActivity extends AppCompatActivity {
    
    // UI Components
    private EditText functionInput;
    private TextView infoTextView;
    private Button btnBack, btnPlot, btnClear, btnZoomIn, btnZoomOut, btnReset;
    private GraphView graphView;
    
    // Graph settings
    private double xMin = -10;
    private double xMax = 10;
    private double yMin = -10;
    private double yMax = 10;
    private String currentFunction = "x^2";
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppPreferences.applyTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simple_graphing);
        initializeViews();
        setupClickListeners();
    }
    
    /**
     * Initialize all UI components
     */
    private void initializeViews() {
        functionInput = findViewById(R.id.functionInput);
        infoTextView = findViewById(R.id.infoTextView);
        btnBack = findViewById(R.id.btnBack);
        btnPlot = findViewById(R.id.btnPlot);
        btnClear = findViewById(R.id.btnClear);
        btnZoomIn = findViewById(R.id.btnZoomIn);
        btnZoomOut = findViewById(R.id.btnZoomOut);
        btnReset = findViewById(R.id.btnReset);
        
        // Create and add graph view
        graphView = new GraphView(this);
        LinearLayout graphContainer = findViewById(R.id.graphContainer);
        graphContainer.addView(graphView, new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.MATCH_PARENT));
        
        // Set default function
        functionInput.setText(currentFunction);
        updateInfo();
        plotFunction();
    }
    
    /**
     * Setup click listeners
     */
    private void setupClickListeners() {
        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(SimpleGraphingActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
        
        btnPlot.setOnClickListener(v -> plotFunction());
        btnClear.setOnClickListener(v -> clearGraph());
        btnZoomIn.setOnClickListener(v -> zoomIn());
        btnZoomOut.setOnClickListener(v -> zoomOut());
        btnReset.setOnClickListener(v -> resetView());
    }
    
    /**
     * Plot the mathematical function
     */
    private void plotFunction() {
        String function = functionInput.getText().toString().trim();
        
        if (function.isEmpty()) {
            Toast.makeText(this, getString(R.string.enter_function), Toast.LENGTH_SHORT).show();
            return;
        }
        
        currentFunction = function;
        graphView.setFunction(function);
        graphView.setRange(xMin, xMax, yMin, yMax);
        graphView.invalidate();
        updateInfo();
    }
    
    /**
     * Clear the graph
     */
    private void clearGraph() {
        functionInput.setText("");
        currentFunction = "";
        graphView.setFunction("");
        graphView.invalidate();
        updateInfo();
    }
    
    /**
     * Zoom in the graph
     */
    private void zoomIn() {
        double xRange = xMax - xMin;
        double yRange = yMax - yMin;
        
        xMin += xRange * 0.1;
        xMax -= xRange * 0.1;
        yMin += yRange * 0.1;
        yMax -= yRange * 0.1;
        
        graphView.setRange(xMin, xMax, yMin, yMax);
        graphView.invalidate();
        updateInfo();
    }
    
    /**
     * Zoom out the graph
     */
    private void zoomOut() {
        double xRange = xMax - xMin;
        double yRange = yMax - yMin;
        
        xMin -= xRange * 0.1;
        xMax += xRange * 0.1;
        yMin -= yRange * 0.1;
        yMax += yRange * 0.1;
        
        graphView.setRange(xMin, xMax, yMin, yMax);
        graphView.invalidate();
        updateInfo();
    }
    
    /**
     * Reset the view to default
     */
    private void resetView() {
        xMin = -10;
        xMax = 10;
        yMin = -10;
        yMax = 10;
        
        graphView.setRange(xMin, xMax, yMin, yMax);
        graphView.invalidate();
        updateInfo();
    }
    
    /**
     * Update the information display
     */
    private void updateInfo() {
        String info = String.format("X: [%.1f, %.1f]  Y: [%.1f, %.1f]", xMin, xMax, yMin, yMax);
        infoTextView.setText(info);
    }
    
    /**
     * Custom Graph View for drawing functions
     */
    private class GraphView extends View {
        private Paint axisPaint, gridPaint, functionPaint;
        private String function = "";
        private double xMin = -10, xMax = 10, yMin = -10, yMax = 10;
        
        public GraphView(Context context) {
            super(context);
            initPaints();
        }
        
        private void initPaints() {
            // Axis paint
            axisPaint = new Paint();
            axisPaint.setColor(Color.parseColor("#404040")); // Dim grid
            axisPaint.setStrokeWidth(2f);
            
            // Grid paint
            gridPaint = new Paint();
            gridPaint.setColor(Color.parseColor("#252525")); // Subtler grid
            gridPaint.setStrokeWidth(1f);
            
            // Function paint
            functionPaint = new Paint();
            functionPaint.setColor(Color.parseColor("#00FFFF")); // Cyber Cyan
            functionPaint.setStrokeWidth(4f);
            functionPaint.setAntiAlias(true);
            functionPaint.setShadowLayer(10, 0, 0, Color.parseColor("#00FFFF"));
        }
        
        public void setFunction(String function) {
            this.function = function;
        }
        
        public void setRange(double xMin, double xMax, double yMin, double yMax) {
            this.xMin = xMin;
            this.xMax = xMax;
            this.yMin = yMin;
            this.yMax = yMax;
        }
        
        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            
            if (getWidth() == 0 || getHeight() == 0) return;
            
            // Draw background
            canvas.drawColor(Color.parseColor("#0D0D0D")); // Deep Obsidian
            
            // Draw grid
            drawGrid(canvas);
            
            // Draw axes
            drawAxes(canvas);
            
            // Draw function
            if (!function.isEmpty()) {
                drawFunction(canvas);
            }
        }
        
        private void drawGrid(Canvas canvas) {
            float width = getWidth();
            float height = getHeight();
            
            // Vertical grid lines
            for (int i = 0; i <= 20; i++) {
                float x = width * i / 20f;
                canvas.drawLine(x, 0, x, height, gridPaint);
            }
            
            // Horizontal grid lines
            for (int i = 0; i <= 20; i++) {
                float y = height * i / 20f;
                canvas.drawLine(0, y, width, y, gridPaint);
            }
        }
        
        private void drawAxes(Canvas canvas) {
            float width = getWidth();
            float height = getHeight();
            
            // X-axis (at y=0)
            float yZero = height * (float)(-yMin / (yMax - yMin));
            if (yZero >= 0 && yZero <= height) {
                canvas.drawLine(0, yZero, width, yZero, axisPaint);
            }
            
            // Y-axis (at x=0)
            float xZero = width * (float)(-xMin / (xMax - xMin));
            if (xZero >= 0 && xZero <= width) {
                canvas.drawLine(xZero, 0, xZero, height, axisPaint);
            }
        }
        
        private void drawFunction(Canvas canvas) {
            float width = getWidth();
            float height = getHeight();
            
            float prevX = -1, prevY = -1;
            boolean firstPoint = true;
            
            // Draw function points
            for (int px = 0; px < width; px++) {
                double x = xMin + (xMax - xMin) * px / width;
                double y = evaluateFunction(function, x);
                
                if (!Double.isNaN(y) && !Double.isInfinite(y)) {
                    float py = height - (float)((y - yMin) / (yMax - yMin) * height);
                    
                    if (py >= 0 && py <= height) {
                        if (firstPoint) {
                            prevX = px;
                            prevY = py;
                            firstPoint = false;
                        } else {
                            canvas.drawLine(prevX, prevY, px, py, functionPaint);
                            prevX = px;
                            prevY = py;
                        }
                    } else {
                        firstPoint = true;
                    }
                } else {
                    firstPoint = true;
                }
            }
        }
        
        private double evaluateFunction(String function, double x) {
            try {
                return new ExpressionParser(function.toLowerCase(), x).parse();
            } catch (Exception e) {
                return Double.NaN;
            }
        }
    }

    /**
     * Robust Expression Parser using Recursive Descent
     */
    private static class ExpressionParser {
        private final String str;
        private final double x;
        private int pos = -1, ch;

        public ExpressionParser(String str, double x) {
            this.str = str;
            this.x = x;
        }

        private void nextChar() {
            ch = (++pos < str.length()) ? str.charAt(pos) : -1;
        }

        private boolean eat(int charToEat) {
            while (ch == ' ') nextChar();
            if (ch == charToEat) {
                nextChar();
                return true;
            }
            return false;
        }

        public double parse() {
            nextChar();
            double x = parseExpression();
            if (pos < str.length()) throw new RuntimeException("Unexpected: " + (char)ch);
            return x;
        }

        private double parseExpression() {
            double x = parseTerm();
            for (;;) {
                if      (eat('+')) x += parseTerm();
                else if (eat('-')) x -= parseTerm();
                else return x;
            }
        }

        private double parseTerm() {
            double x = parseFactor();
            for (;;) {
                if      (eat('*')) x *= parseFactor();
                else if (eat('/')) x /= parseFactor();
                else return x;
            }
        }

        private double parseFactor() {
            if (eat('+')) return parseFactor();
            if (eat('-')) return -parseFactor();

            double x;
            int startPos = this.pos;
            if (eat('(')) {
                x = parseExpression();
                eat(')');
            } else if ((ch >= '0' && ch <= '9') || ch == '.') {
                while ((ch >= '0' && ch <= '9') || ch == '.') nextChar();
                x = Double.parseDouble(str.substring(startPos, this.pos));
            } else if (ch >= 'a' && ch <= 'z') {
                while (ch >= 'a' && ch <= 'z') nextChar();
                String func = str.substring(startPos, this.pos);
                if (func.equals("x")) {
                    x = this.x;
                } else if (func.equals("pi")) {
                    x = Math.PI;
                } else if (func.equals("e")) {
                    x = Math.E;
                } else {
                    x = parseFactor();
                    if (func.equals("sqrt")) x = Math.sqrt(x);
                    else if (func.equals("sin")) x = Math.sin(x);
                    else if (func.equals("cos")) x = Math.cos(x);
                    else if (func.equals("tan")) x = Math.tan(x);
                    else if (func.equals("log")) x = Math.log10(x);
                    else if (func.equals("ln")) x = Math.log(x);
                    else if (func.equals("abs")) x = Math.abs(x);
                    else throw new RuntimeException("Unknown function: " + func);
                }
            } else {
                throw new RuntimeException("Unexpected: " + (char)ch);
            }

            if (eat('^')) x = Math.pow(x, parseFactor());

            return x;
        }
    }
}
