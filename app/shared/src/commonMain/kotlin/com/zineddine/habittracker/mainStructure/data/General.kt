package com.zineddine.habittracker.mainStructure.data

import androidx.compose.ui.graphics.Color
import dev.seyfarth.tablericons.TablerIcons.Outlined
import dev.seyfarth.tablericons.outlined.Barbell
import dev.seyfarth.tablericons.outlined.Bed
import dev.seyfarth.tablericons.outlined.Book
import dev.seyfarth.tablericons.outlined.Brush
import dev.seyfarth.tablericons.outlined.BuildingMosque
import dev.seyfarth.tablericons.outlined.Cash
import dev.seyfarth.tablericons.outlined.CircleCheck
import dev.seyfarth.tablericons.outlined.Clock
import dev.seyfarth.tablericons.outlined.Code
import dev.seyfarth.tablericons.outlined.Coffee
import dev.seyfarth.tablericons.outlined.DeviceLaptop
import dev.seyfarth.tablericons.outlined.DeviceMobile
import dev.seyfarth.tablericons.outlined.Droplet
import dev.seyfarth.tablericons.outlined.Heart
import dev.seyfarth.tablericons.outlined.Home
import dev.seyfarth.tablericons.outlined.Hourglass
import dev.seyfarth.tablericons.outlined.Language
import dev.seyfarth.tablericons.outlined.Leaf
import dev.seyfarth.tablericons.outlined.MoodHappy
import dev.seyfarth.tablericons.outlined.Music
import dev.seyfarth.tablericons.outlined.Paw
import dev.seyfarth.tablericons.outlined.Pencil
import dev.seyfarth.tablericons.outlined.PigMoney
import dev.seyfarth.tablericons.outlined.Pill
import dev.seyfarth.tablericons.outlined.Pizza
import dev.seyfarth.tablericons.outlined.Run
import dev.seyfarth.tablericons.outlined.ShoppingCart
import dev.seyfarth.tablericons.outlined.Star
import dev.seyfarth.tablericons.outlined.Sun
import dev.seyfarth.tablericons.outlined.ToolsKitchen2
import dev.seyfarth.tablericons.outlined.WashHand
import dev.seyfarth.tablericons.outlined.Yoga

val habitIcons = listOf(
    Outlined.Droplet,
    Outlined.Sun,
    Outlined.Book,
    Outlined.Barbell,
    Outlined.Run,
    Outlined.Bed,
    Outlined.Coffee,
    Outlined.Yoga,
    Outlined.Code,
    Outlined.Language,
    Outlined.Brush,
    Outlined.Music,
    Outlined.ToolsKitchen2,
    Outlined.CircleCheck,
    Outlined.Pencil,
    Outlined.Hourglass,
    Outlined.PigMoney,
    Outlined.ShoppingCart,
    Outlined.Pill,
    Outlined.Paw,
    Outlined.WashHand,
    Outlined.Leaf,
    Outlined.Clock,
    Outlined.DeviceLaptop,
    Outlined.DeviceMobile,
    Outlined.Heart,
    Outlined.Star,
    Outlined.Home,
    Outlined.Pizza,
    Outlined.Cash,
    Outlined.BuildingMosque,
    Outlined.MoodHappy,
    )



fun getColorFromNum(num: Int): Color {
    return when (num) {
        in 0..30 -> Color.Red
        in 31..60 -> Color.Yellow
        else -> Color.Green
    }
}