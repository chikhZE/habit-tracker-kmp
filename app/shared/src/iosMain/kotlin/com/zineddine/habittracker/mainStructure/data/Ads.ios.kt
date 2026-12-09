package com.zineddine.habittracker.mainStructure.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

actual class RewardedAdController actual constructor() {
    private val _state = MutableStateFlow(RewardAdState.READY)
    actual val state: StateFlow<RewardAdState> = _state.asStateFlow()

    actual fun preload(activity: Any?) {}

    actual fun showAd(
        activity: Any?,
        onRewardEarned: (amount: Int, type: String) -> Unit,
        onClosedOrFailed: () -> Unit
    ) {
        onRewardEarned(1, "reward")
    }
}
