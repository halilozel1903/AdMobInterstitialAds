# AdMob Interstitial Ad

[![CI](https://github.com/halilozel1903/AdMobInterstitialAds/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/AdMobInterstitialAds/actions/workflows/ci.yml)

How to load and show a full-screen interstitial ad with the Google Mobile Ads SDK, in Java.

| The ad is loaded | Google's test ad |
| :---: | :---: |
| <img src="docs/screenshots/loaded.png" width="220" alt="The ad is loaded"> | <img src="docs/screenshots/interstitial.png" width="220" alt="Google's test ad"> |

## How it works

1. The manifest holds the AdMob **app ID** in a `com.google.android.gms.ads.APPLICATION_ID` entry.
2. `MobileAds.initialize` starts the SDK on a background thread.
3. `InterstitialAd.load` fetches an ad ahead of time. The button is enabled when the ad is ready.
4. An interstitial can be shown once, so a `FullScreenContentCallback` loads the next one when the user closes it.

Show an interstitial at a natural pause, such as between two levels of a game, and never while the user is in the middle of something.

## Use your own ads

The project uses Google's public sample IDs, so it always shows a test ad. Before you publish an app, create it in the [AdMob console](https://apps.admob.com) and replace both IDs. Keep the sample IDs while you develop, because clicks on your own live ads can get your account suspended. In the EEA and the UK you must also ask for consent, for example with the [User Messaging Platform](https://developers.google.com/admob/android/privacy).

For a banner, see [AdMobApps](https://github.com/halilozel1903/AdMobApps).

## Run it

Open the project in a current Android Studio and run the `app` configuration, or build it from the command line with JDK 21:

```bash
git clone https://github.com/halilozel1903/AdMobInterstitialAds.git
cd AdMobInterstitialAds
./gradlew installDebug
```

The app needs Android 7.0 (API 24) or newer.
