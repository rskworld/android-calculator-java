package com.rskworld.calculator;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.widget.Toast;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.UnityAdsShowOptions;

/**
 * AdManager - Handles Unity Ads integration
 * Manages interstitial, rewarded, and banner ads
 */
public class AdManager {
    
    private static final String TAG = "AdManager";
    
    // Unity Ads Ad Unit IDs
    private static final String INTERSTITIAL_AD_UNIT_ID = "Interstitial_Android";
    private static final String REWARDED_AD_UNIT_ID = "Rewarded_Android";
    private static final String BANNER_AD_UNIT_ID = "Banner_Android";
    
    // Counter to control ad frequency (show interstitial every N calculations)
    private static int calculationCount = 0;
    private static final int INTERSTITIAL_FREQUENCY = 5; // Show ad every 5 calculations
    
    // Track ad load states (since isReady() was removed in SDK 4.0+)
    private static boolean interstitialAdLoaded = false;
    private static boolean rewardedAdLoaded = false;
    
    /**
     * Check if Unity Ads is initialized and ready
     */
    public static boolean isInitialized() {
        return UnityAds.isInitialized();
    }
    
    /**
     * Load Interstitial Ad
     */
    public static void loadInterstitial() {
        if (!isInitialized()) {
            Log.w(TAG, "Unity Ads not initialized, cannot load interstitial ad");
            return;
        }
        
        Log.d(TAG, "Loading interstitial ad: " + INTERSTITIAL_AD_UNIT_ID);
        UnityAdsLoadOptions loadOptions = new UnityAdsLoadOptions();
        UnityAds.load(INTERSTITIAL_AD_UNIT_ID, loadOptions, new IUnityAdsLoadListener() {
            @Override
            public void onUnityAdsAdLoaded(String placementId) {
                Log.d(TAG, "Interstitial ad loaded successfully: " + placementId);
                interstitialAdLoaded = true;
            }
            
            @Override
            public void onUnityAdsFailedToLoad(String placementId, UnityAds.UnityAdsLoadError error, String message) {
                Log.e(TAG, "Interstitial ad failed to load - Placement: " + placementId + ", Error: " + error + ", Message: " + message);
                interstitialAdLoaded = false;
            }
        });
    }
    
    /**
     * Show Interstitial Ad (after calculations, with frequency control)
     */
    public static void showInterstitial(Activity activity) {
        if (!isInitialized()) {
            Log.w(TAG, "Unity Ads not initialized, cannot show interstitial ad");
            return;
        }
        
        calculationCount++;
        Log.d(TAG, "Calculation count: " + calculationCount + "/" + INTERSTITIAL_FREQUENCY);
        
        // Only show ad every N calculations to avoid annoying users
        if (calculationCount < INTERSTITIAL_FREQUENCY) {
            return;
        }
        
        // Reset counter
        calculationCount = 0;
        
        // Check if ad is loaded (tracked via load callback)
        if (!interstitialAdLoaded) {
            Log.w(TAG, "Interstitial ad not loaded yet, loading for next time");
            // Load ad for next time
            loadInterstitial();
            return;
        }
        
        Log.d(TAG, "Showing interstitial ad: " + INTERSTITIAL_AD_UNIT_ID);
        
        // Mark as not loaded before showing (will be reloaded after show)
        interstitialAdLoaded = false;
        
        UnityAdsShowOptions showOptions = new UnityAdsShowOptions();
        UnityAds.show(activity, INTERSTITIAL_AD_UNIT_ID, showOptions, new IUnityAdsShowListener() {
            @Override
            public void onUnityAdsShowFailure(String placementId, UnityAds.UnityAdsShowError error, String message) {
                Log.e(TAG, "Interstitial ad show failed - Placement: " + placementId + ", Error: " + error + ", Message: " + message);
                // Try to reload
                loadInterstitial();
            }
            
            @Override
            public void onUnityAdsShowStart(String placementId) {
                Log.d(TAG, "Interstitial ad started: " + placementId);
            }
            
            @Override
            public void onUnityAdsShowClick(String placementId) {
                Log.d(TAG, "Interstitial ad clicked: " + placementId);
            }
            
            @Override
            public void onUnityAdsShowComplete(String placementId, UnityAds.UnityAdsShowCompletionState state) {
                Log.d(TAG, "Interstitial ad completed: " + placementId + ", State: " + state);
                // Load next ad
                loadInterstitial();
            }
        });
    }
    
    /**
     * Load Rewarded Ad
     */
    public static void loadRewarded() {
        if (!isInitialized()) {
            Log.w(TAG, "Unity Ads not initialized");
            return;
        }
        
        UnityAdsLoadOptions loadOptions = new UnityAdsLoadOptions();
        UnityAds.load(REWARDED_AD_UNIT_ID, loadOptions, new IUnityAdsLoadListener() {
            @Override
            public void onUnityAdsAdLoaded(String placementId) {
                Log.d(TAG, "Rewarded ad loaded: " + placementId);
                rewardedAdLoaded = true;
            }
            
            @Override
            public void onUnityAdsFailedToLoad(String placementId, UnityAds.UnityAdsLoadError error, String message) {
                Log.e(TAG, "Rewarded ad failed to load: " + message);
                rewardedAdLoaded = false;
            }
        });
    }
    
    /**
     * Show Rewarded Ad with callback
     */
    public static void showRewarded(Activity activity, RewardedAdCallback callback) {
        if (!isInitialized()) {
            if (callback != null) {
                callback.onAdFailed("Unity Ads not initialized");
            }
            return;
        }
        
        // Check if ad is loaded (tracked via load callback)
        if (!rewardedAdLoaded) {
            // Load ad for next time
            loadRewarded();
            if (callback != null) {
                callback.onAdFailed("Ad not ready");
            }
            return;
        }
        
        // Mark as not loaded before showing (will be reloaded after show)
        rewardedAdLoaded = false;
        
        UnityAdsShowOptions showOptions = new UnityAdsShowOptions();
        UnityAds.show(activity, REWARDED_AD_UNIT_ID, showOptions, new IUnityAdsShowListener() {
            @Override
            public void onUnityAdsShowFailure(String placementId, UnityAds.UnityAdsShowError error, String message) {
                Log.e(TAG, "Rewarded ad show failed: " + message);
                if (callback != null) {
                    callback.onAdFailed(message);
                }
                // Try to reload
                loadRewarded();
            }
            
            @Override
            public void onUnityAdsShowStart(String placementId) {
                Log.d(TAG, "Rewarded ad started: " + placementId);
            }
            
            @Override
            public void onUnityAdsShowClick(String placementId) {
                Log.d(TAG, "Rewarded ad clicked: " + placementId);
            }
            
            @Override
            public void onUnityAdsShowComplete(String placementId, UnityAds.UnityAdsShowCompletionState state) {
                Log.d(TAG, "Rewarded ad completed: " + placementId + ", state: " + state);
                if (state == UnityAds.UnityAdsShowCompletionState.COMPLETED && callback != null) {
                    callback.onAdRewarded();
                } else if (callback != null) {
                    callback.onAdFailed("Ad not completed");
                }
                // Load next ad
                loadRewarded();
            }
        });
    }
    
    /**
     * Get Banner Ad Unit ID
     */
    public static String getBannerAdUnitId() {
        return BANNER_AD_UNIT_ID;
    }
    
    /**
     * Preload all ads on app start
     */
    public static void preloadAds() {
        loadInterstitial();
        loadRewarded();
    }
    
    /**
     * Callback interface for rewarded ads
     */
    public interface RewardedAdCallback {
        void onAdRewarded();
        void onAdFailed(String message);
    }
}
