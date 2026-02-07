/**
 * Android Calculator App - Graphing Calculator Activity (Deprecated)
 * 
 * Developer: RSK World
 * Website: https://rskworld.in
 * Contact: info@rskworld.com, +91 93305 39277
 * Year: 2026
 * 
 * Description: This class is deprecated. Use SimpleGraphingActivity instead.
 * Part of the Android Calculator App using Java and Android SDK.
 */

package com.rskworld.calculator;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

/**
 * @deprecated This class uses external dependencies that have been removed.
 * Use {@link SimpleGraphingActivity} instead for a dependency-free graphing calculator.
 */
@Deprecated
public class GraphingCalculatorActivity extends Activity {
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Redirect to the working implementation
        Intent intent = new Intent(this, SimpleGraphingActivity.class);
        startActivity(intent);
        finish();
    }
}
