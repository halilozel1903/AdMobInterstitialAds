package com.halil.ozel.admobinterstitialads;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";

    // Google's sample ad unit. It always returns a test ad.
    private static final String AD_UNIT_ID = "ca-app-pub-3940256099942544/1033173712";

    private InterstitialAd interstitialAd;
    private Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Light icons on the dark app bar, dark icons on the light content at the bottom.
        EdgeToEdge.enable(this,
                SystemBarStyle.dark(Color.TRANSPARENT),
                SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT));
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        button = findViewById(R.id.button);
        button.setOnClickListener(view -> showAd());

        // Initialize the SDK away from the main thread, then load the first ad.
        new Thread(() -> MobileAds.initialize(this, status -> runOnUiThread(this::loadAd))).start();
    }

    private void loadAd() {
        if (isDestroyed()) {
            return;
        }
        setButton(false, R.string.loading_ad);
        InterstitialAd.load(this, AD_UNIT_ID, new AdRequest.Builder().build(), new InterstitialAdLoadCallback() {
            @Override
            public void onAdLoaded(@NonNull InterstitialAd ad) {
                interstitialAd = ad;
                setButton(true, R.string.show_ad);
            }

            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError error) {
                Log.w(TAG, "The interstitial did not load: " + error.getMessage());
                interstitialAd = null;
                setButton(true, R.string.try_again);
            }
        });
    }

    private void showAd() {
        if (interstitialAd == null) {
            loadAd();
            return;
        }
        interstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
            @Override
            public void onAdDismissedFullScreenContent() {
                // An interstitial can only be shown once, so load the next one.
                interstitialAd = null;
                loadAd();
            }

            @Override
            public void onAdFailedToShowFullScreenContent(@NonNull AdError error) {
                Log.w(TAG, "The interstitial did not open: " + error.getMessage());
                interstitialAd = null;
                loadAd();
            }
        });
        interstitialAd.show(this);
    }

    private void setButton(boolean enabled, int text) {
        button.setEnabled(enabled);
        button.setText(text);
    }
}
