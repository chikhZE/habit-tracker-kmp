package com.zineddine.habittracker

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform

expect val isMobilePlatform: Boolean
