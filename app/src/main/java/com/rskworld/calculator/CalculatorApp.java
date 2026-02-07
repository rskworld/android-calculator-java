package com.rskworld.calculator;

import android.app.Application;
import android.util.Log;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;

public class CalculatorApp extends Application {
    
    private static final String TAG = "CalculatorApp";
    
    // Unity Ads Configuration
    private static final String UNITY_GAME_ID = "5958023";
    // IMPORTANT: 
    // - Set TEST_MODE = true to test ads integration (shows test ads)
    // - Set TEST_MODE = false for production (requires app to be published in Unity Ads dashboard)
    // NOTE: "No fill" errors mean Unity Ads doesn't have ads available yet.
    // This is normal if your app isn't published/approved in Unity Ads dashboard.
    private static final boolean TEST_MODE = false; // Set to true for testing, false for production
    
    @Override
    public void onCreate() {
        super.onCreate();
        AppPreferences.init(this);
        AppPreferences.applyTheme(this);
        
        // Initialize Unity Ads
        initializeUnityAds();
    }
    
    private void initializeUnityAds() {
        Log.d(TAG, "Initializing Unity Ads with Game ID: " + UNITY_GAME_ID + ", Test Mode: " + TEST_MODE);
        UnityAds.initialize(this, UNITY_GAME_ID, TEST_MODE, new IUnityAdsInitializationListener() {
            @Override
            public void onInitializationComplete() {
                Log.d(TAG, "Unity Ads initialized successfully");
                // Preload ads after initialization
                AdManager.preloadAds();
            }
            
            @Override
            public void onInitializationFailed(UnityAds.UnityAdsInitializationError error, String message) {
                Log.e(TAG, "Unity Ads initialization failed: " + error + " - " + message);
            }
        });
    }
}

