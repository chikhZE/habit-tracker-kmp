package com.zineddine.habittracker.mainStructure.data

import android.app.Activity
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

actual class RewardedAdController actual constructor() {
    private val _state = MutableStateFlow(RewardAdState.IDLE)
    actual val state: StateFlow<RewardAdState> = _state.asStateFlow()

    private var rewardedAd: RewardedAd? = null
    private var isLoading = false
    private val adUnitId: String = "ca-app-pub-3940256099942544/5224354917"

    actual fun preload(activity: Any?) {
        val act = activity as? Activity ?: return
        if (isLoading || rewardedAd != null) return

        isLoading = true
        _state.value = RewardAdState.LOADING

        RewardedAd.load(
            act,
            adUnitId,
            AdRequest.Builder().build(),
            object : RewardedAdLoadCallback() {
                override fun onAdFailedToLoad(loadAdError: LoadAdError) {
                    isLoading = false
                    rewardedAd = null
                    _state.value = RewardAdState.UNAVAILABLE
                }

                override fun onAdLoaded(ad: RewardedAd) {
                    isLoading = false
                    rewardedAd = ad
                    _state.value = RewardAdState.READY
                }
            }
        )
    }

    actual fun showAd(
        activity: Any?,
        onRewardEarned: (amount: Int, type: String) -> Unit,
        onClosedOrFailed: () -> Unit
    ) {
        val act = activity as? Activity
        val ad = rewardedAd

        if (act == null || ad == null) {
            preload(activity)
            onClosedOrFailed()
            return
        }

        var earnedReward = false

        ad.fullScreenContentCallback = object : FullScreenContentCallback() {
            override fun onAdDismissedFullScreenContent() {
                rewardedAd = null
                _state.value = RewardAdState.IDLE
                preload(activity)
                if (!earnedReward) {
                    onClosedOrFailed()
                }
            }

            override fun onAdFailedToShowFullScreenContent(adError: AdError) {
                rewardedAd = null
                _state.value = RewardAdState.UNAVAILABLE
                preload(activity)
                onClosedOrFailed()
            }
        }

        ad.show(act) { rewardItem ->
            earnedReward = true
            onRewardEarned(rewardItem.amount, rewardItem.type)
        }
    }
}
