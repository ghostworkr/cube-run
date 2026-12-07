package cube.run

import android.app.Activity
import android.util.Log
import android.os.SystemClock
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest
import com.google.android.libraries.ads.mobile.sdk.common.PreloadConfiguration
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAdEventCallback
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAdPreloader
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAdPreloader

/**
 * Google Mobile Ads Next-Gen test inventory for CUBE RUSH.
 * Rewards are granted only from Google's rewarded callback.
 */
object CubeRushAds {
    private const val TAG = "CubeRushAds"
    private const val INTERSTITIAL_ID = "ca-app-pub-3940256099942544/1033173712"
    private const val REWARDED_ID = "ca-app-pub-3940256099942544/5224354917"
    @Volatile private var initialized = false
    @Volatile private var lastInterstitialAt = 0L
    @Volatile private var rewardedShowing = false
    private const val INTERSTITIAL_COOLDOWN_MS = 90_000L

    fun initializeAfterSdk() {
        if (initialized) return
        initialized = true
        runCatching {
            InterstitialAdPreloader.start(
                INTERSTITIAL_ID,
                PreloadConfiguration(AdRequest.Builder(INTERSTITIAL_ID).build())
            )
            RewardedAdPreloader.start(
                REWARDED_ID,
                PreloadConfiguration(AdRequest.Builder(REWARDED_ID).build())
            )
        }.onFailure {
            initialized = false
            Log.w(TAG, "Ad preloading could not start", it)
        }
    }

    /** Shows an interstitial when ready; otherwise continues without blocking the game. */
    fun showInterstitial(activity: Activity, placement: String, onFinished: () -> Unit = {}) {
        if (activity.isFinishing || activity.isDestroyed) {
            onFinished()
            return
        }
        val now = SystemClock.elapsedRealtime()
        if (lastInterstitialAt != 0L && now - lastInterstitialAt < INTERSTITIAL_COOLDOWN_MS) {
            onFinished()
            return
        }
        val ad = runCatching { InterstitialAdPreloader.pollAd(INTERSTITIAL_ID) }.getOrNull()
        if (ad == null) {
            Log.d(TAG, "No interstitial available at $placement")
            onFinished()
            return
        }
        lastInterstitialAt = now
        var finished = false
        fun finishOnce() {
            if (finished) return
            finished = true
            onFinished()
        }
        ad.adEventCallback = object : InterstitialAdEventCallback {
            override fun onAdDismissedFullScreenContent() = finishOnce()
            override fun onAdFailedToShowFullScreenContent(fullScreenContentError: com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError) {
                Log.w(TAG, "Interstitial failed at $placement: ${fullScreenContentError.message}")
                finishOnce()
            }
        }
        runCatching { ad.show(activity) }.onFailure {
            Log.w(TAG, "Interstitial show failed at $placement", it)
            finishOnce()
        }
    }

    /** Returns false when no rewarded ad is ready; never grants a reward in that case. */
    fun showRewarded(
        activity: Activity,
        placement: String,
        onReward: (Int) -> Unit,
        onFinished: () -> Unit = {},
    ): Boolean {
        if (activity.isFinishing || activity.isDestroyed || rewardedShowing) return false
        rewardedShowing = true
        val ad = runCatching { RewardedAdPreloader.pollAd(REWARDED_ID) }.getOrNull()
        if (ad == null) {
            rewardedShowing = false
            return false
        }
        var finished = false
        fun finishOnce() {
            if (finished) return
            finished = true
            rewardedShowing = false
            activity.runOnUiThread { onFinished() }
        }
        ad.adEventCallback = object : com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAdEventCallback {
            override fun onAdDismissedFullScreenContent() = finishOnce()
            override fun onAdFailedToShowFullScreenContent(fullScreenContentError: com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError) {
                Log.w(TAG, "Rewarded ad failed at $placement: ${fullScreenContentError.message}")
                finishOnce()
            }
        }
        return runCatching {
            ad.show(activity) { rewardItem ->
                Log.d(TAG, "Rewarded ad completed at $placement: ${rewardItem.amount}")
                activity.runOnUiThread { onReward(rewardItem.amount) }
            }
            true
        }.getOrElse {
            Log.w(TAG, "Rewarded show failed at $placement", it)
            finishOnce()
            false
        }
    }
}
