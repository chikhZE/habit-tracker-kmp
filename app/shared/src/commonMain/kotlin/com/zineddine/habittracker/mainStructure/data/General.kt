package com.zineddine.habittracker.mainStructure.data

import androidx.compose.ui.graphics.Color
import dev.seyfarth.tablericons.TablerIcons.Outlined
import dev.seyfarth.tablericons.outlined.Alarm
import dev.seyfarth.tablericons.outlined.Apple
import dev.seyfarth.tablericons.outlined.Award
import dev.seyfarth.tablericons.outlined.Barbell
import dev.seyfarth.tablericons.outlined.Bed
import dev.seyfarth.tablericons.outlined.Bike
import dev.seyfarth.tablericons.outlined.Book
import dev.seyfarth.tablericons.outlined.Book2
import dev.seyfarth.tablericons.outlined.Brain
import dev.seyfarth.tablericons.outlined.Briefcase
import dev.seyfarth.tablericons.outlined.Brush
import dev.seyfarth.tablericons.outlined.BuildingMosque
import dev.seyfarth.tablericons.outlined.Bulb
import dev.seyfarth.tablericons.outlined.CalendarCheck
import dev.seyfarth.tablericons.outlined.Cash
import dev.seyfarth.tablericons.outlined.ChartLine
import dev.seyfarth.tablericons.outlined.Checklist
import dev.seyfarth.tablericons.outlined.CircleCheck
import dev.seyfarth.tablericons.outlined.Clock
import dev.seyfarth.tablericons.outlined.Code
import dev.seyfarth.tablericons.outlined.Coffee
import dev.seyfarth.tablericons.outlined.DeviceLaptop
import dev.seyfarth.tablericons.outlined.DeviceMobile
import dev.seyfarth.tablericons.outlined.Droplet
import dev.seyfarth.tablericons.outlined.Flame
import dev.seyfarth.tablericons.outlined.Heart
import dev.seyfarth.tablericons.outlined.Home
import dev.seyfarth.tablericons.outlined.Hourglass
import dev.seyfarth.tablericons.outlined.Language
import dev.seyfarth.tablericons.outlined.Leaf
import dev.seyfarth.tablericons.outlined.ListCheck
import dev.seyfarth.tablericons.outlined.Medal
import dev.seyfarth.tablericons.outlined.MoodHappy
import dev.seyfarth.tablericons.outlined.Moon
import dev.seyfarth.tablericons.outlined.Music
import dev.seyfarth.tablericons.outlined.Notebook
import dev.seyfarth.tablericons.outlined.Paw
import dev.seyfarth.tablericons.outlined.Pencil
import dev.seyfarth.tablericons.outlined.PigMoney
import dev.seyfarth.tablericons.outlined.Pill
import dev.seyfarth.tablericons.outlined.Pizza
import dev.seyfarth.tablericons.outlined.Pray
import dev.seyfarth.tablericons.outlined.Rocket
import dev.seyfarth.tablericons.outlined.Run
import dev.seyfarth.tablericons.outlined.Salad
import dev.seyfarth.tablericons.outlined.School
import dev.seyfarth.tablericons.outlined.ShieldCheck
import dev.seyfarth.tablericons.outlined.ShoppingCart
import dev.seyfarth.tablericons.outlined.Star
import dev.seyfarth.tablericons.outlined.Stopwatch
import dev.seyfarth.tablericons.outlined.Sun
import dev.seyfarth.tablericons.outlined.Sunrise
import dev.seyfarth.tablericons.outlined.Sunset
import dev.seyfarth.tablericons.outlined.Swimming
import dev.seyfarth.tablericons.outlined.TargetArrow
import dev.seyfarth.tablericons.outlined.ToolsKitchen2
import dev.seyfarth.tablericons.outlined.TrendingUp
import dev.seyfarth.tablericons.outlined.Trophy
import dev.seyfarth.tablericons.outlined.Walk
import dev.seyfarth.tablericons.outlined.Wallet
import dev.seyfarth.tablericons.outlined.WashHand
import dev.seyfarth.tablericons.outlined.Yoga

val habitIcons = listOf(
    Outlined.Droplet,        // 0
    Outlined.Sun,            // 1
    Outlined.Book,           // 2
    Outlined.Barbell,        // 3
    Outlined.Run,            // 4
    Outlined.Bed,            // 5
    Outlined.Coffee,         // 6
    Outlined.Yoga,           // 7
    Outlined.Code,           // 8
    Outlined.Language,       // 9
    Outlined.Brush,          // 10
    Outlined.Music,          // 11
    Outlined.ToolsKitchen2,  // 12
    Outlined.CircleCheck,    // 13
    Outlined.Pencil,         // 14
    Outlined.Hourglass,      // 15
    Outlined.PigMoney,       // 16
    Outlined.ShoppingCart,   // 17
    Outlined.Pill,           // 18
    Outlined.Paw,            // 19
    Outlined.WashHand,       // 20
    Outlined.Leaf,           // 21
    Outlined.Clock,          // 22
    Outlined.DeviceLaptop,   // 23
    Outlined.DeviceMobile,   // 24
    Outlined.Heart,          // 25
    Outlined.Star,           // 26
    Outlined.Home,           // 27
    Outlined.Pizza,          // 28
    Outlined.Cash,           // 29
    Outlined.BuildingMosque, // 30
    Outlined.MoodHappy,      // 31
    Outlined.Apple,          // 32
    Outlined.Salad,          // 33
    Outlined.Book2,          // 34
    Outlined.Notebook,       // 35
    Outlined.Brain,          // 36
    Outlined.Bulb,           // 37
    Outlined.TargetArrow,    // 38
    Outlined.TrendingUp,     // 39
    Outlined.ChartLine,      // 40
    Outlined.Checklist,      // 41
    Outlined.ListCheck,      // 42
    Outlined.CalendarCheck,  // 43
    Outlined.Alarm,          // 44
    Outlined.Stopwatch,      // 45
    Outlined.Sunrise,        // 46
    Outlined.Sunset,         // 47
    Outlined.Moon,           // 48
    Outlined.Flame,          // 49
    Outlined.Trophy,         // 50
    Outlined.Medal,          // 51
    Outlined.Award,          // 52
    Outlined.Rocket,         // 53
    Outlined.Walk,           // 54
    Outlined.Bike,           // 55
    Outlined.Swimming,       // 56
    Outlined.Pray,           // 57
    Outlined.School,         // 58
    Outlined.Briefcase, // 59
    Outlined.Wallet,         // 60
    Outlined.ShieldCheck      // 61
)

fun getColorFromNum(num: Int): Color {
    return when (num) {
        in 0..30 -> Color.Red
        in 31..60 -> Color.Yellow
        else -> Color.Green
    }
}