package com.zineddine.habittracker.mainStructure.data

import kotlinx.coroutines.flow.StateFlow

enum class RewardAdState {
    IDLE,
    LOADING,
    READY,
    UNAVAILABLE
}

expect class RewardedAdController() {
    val state: StateFlow<RewardAdState>
    fun preload(activity: Any? = null)
    fun showAd(activity: Any? = null, onRewardEarned: (amount: Int, type: String) -> Unit, onClosedOrFailed: () -> Unit = {})
}
