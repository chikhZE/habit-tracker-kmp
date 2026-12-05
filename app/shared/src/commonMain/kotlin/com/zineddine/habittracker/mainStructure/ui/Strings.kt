package com.zineddine.habittracker.mainStructure.ui

import androidx.compose.runtime.compositionLocalOf

enum class AppLanguage(val code: String, val displayName: String) {
    ENGLISH("en", "English"),
    FRENCH("fr", "Français"),
    ARABIC("ar","العربية")
}

data class Strings(
    val appTitle: String,
    val home: String,
    val statistics: String,
    val add: String,
    val settings: String,
    val habitName: String,
    val saveHabit: String,
    val habitCompleted: String,
    val noHabits: String,
    val deleteHabitTitle: String,
    val deleteHabitMessage: String,
    val delete: String,
    val cancel: String,
    val preferences: String,
    val darkTheme: String,
    val darkThemeSubtitle: String,
    val notifications: String,
    val dailyReminder: String,
    val dailyReminderSubtitle: String,
    val dataAndStorage: String,
    val resetAllData: String,
    val resetAllDataSubtitle: String,
    val resetAllDataDialogTitle: String,
    val resetAllDataDialogMessage: String,
    val reset: String,
    val language: String,
    val languageSubtitle: String,
    val performanceHighlights: String,
    val currentStreak: String,
    val longestStreak: String,
    val totalCompleted: String,
    val performerHabits: String,
    val days: String,
    val overallAdherence: String,
    val last7Days: String,
    val selectLanguage: String
)

val EnglishStrings = Strings(
    appTitle = "Habit Tracker",
    home = "Home",
    statistics = "Statistics",
    add = "Add",
    settings = "Settings",
    habitName = "Habit Name",
    saveHabit = "Save Habit",
    habitCompleted = "Habit Completed",
    noHabits = "There are no habits",
    deleteHabitTitle = "Delete Habit",
    deleteHabitMessage = "Are you sure you want to delete this habit?",
    delete = "Delete",
    cancel = "Cancel",
    preferences = "Preferences",
    darkTheme = "Dark Theme",
    darkThemeSubtitle = "Minimalist dark interface",
    notifications = "Notifications",
    dailyReminder = "Daily Reminder",
    dailyReminderSubtitle = "Get reminded to complete today's habits",
    dataAndStorage = "Data & Storage",
    resetAllData = "Reset All Data",
    resetAllDataSubtitle = "Delete all habits and history permanently",
    resetAllDataDialogTitle = "Reset All Data",
    resetAllDataDialogMessage = "Are you sure you want to delete all habits and history permanently? This action cannot be undone.",
    reset = "Reset",
    language = "Language",
    languageSubtitle = "Choose your preferred language",
    performanceHighlights = "Performance Highlights",
    currentStreak = "Current Streak",
    longestStreak = "Longest Streak",
    totalCompleted = "Total Completed",
    performerHabits = "Performer Habits",
    days = "Days",
    overallAdherence = "Overall Habit Adherence",
    last7Days = "Last 7 Days",
    selectLanguage = "Select Language"
)

val FrenchStrings = Strings(
    appTitle = "Suivi d'habitudes",
    home = "Accueil",
    statistics = "Statistiques",
    add = "Ajouter",
    settings = "Paramètres",
    habitName = "Nom de l'habitude",
    saveHabit = "Enregistrer l'habitude",
    habitCompleted = "Habitude complétée",
    noHabits = "Aucune habitude pour le moment",
    deleteHabitTitle = "Supprimer l'habitude",
    deleteHabitMessage = "Êtes-vous sûr de vouloir supprimer cette habitude ?",
    delete = "Supprimer",
    cancel = "Annuler",
    preferences = "Préférences",
    darkTheme = "Mode Sombre",
    darkThemeSubtitle = "Interface sombre minimaliste",
    notifications = "Notifications",
    dailyReminder = "Rappel Quotidien",
    dailyReminderSubtitle = "Recevez un rappel pour vos habitudes du jour",
    dataAndStorage = "Données et Stockage",
    resetAllData = "Réinitialiser toutes les données",
    resetAllDataSubtitle = "Supprimer définitivement toutes les habitudes et l'historique",
    resetAllDataDialogTitle = "Réinitialiser toutes les données",
    resetAllDataDialogMessage = "Êtes-vous sûr de vouloir supprimer définitivement toutes les habitudes et l'historique ? Cette action est irréversible.",
    reset = "Réinitialiser",
    language = "Langue",
    languageSubtitle = "Choisissez votre langue préférée",
    performanceHighlights = "Points forts des performances",
    currentStreak = "Série actuelle",
    longestStreak = "Plus longue série",
    totalCompleted = "Total complété",
    performerHabits = "Habitudes performantes",
    days = "Jours",
    overallAdherence = "Adhérence globale aux habitudes",
    last7Days = "Les 7 derniers jours",
    selectLanguage = "Sélectionner la langue"
)
val ArabicStrings = Strings(
    appTitle = "متتبع العادات",
    home = "الرئيسية",
    statistics = "الإحصائيات",
    add = "إضافة",
    settings = "الإعدادات",
    habitName = "اسم العادة",
    saveHabit = "حفظ العادة",
    habitCompleted = "تم إكمال العادة",
    noHabits = "لا توجد عادات حتى الآن",
    deleteHabitTitle = "حذف العادة",
    deleteHabitMessage = "هل أنت متأكد من رغبتك في حذف هذه العادة؟",
    delete = "حذف",
    cancel = "إلغاء",
    preferences = "التفضيلات",
    darkTheme = "الوضع الداكن",
    darkThemeSubtitle = "واجهة داكنة بسيطة",
    notifications = "الإشعارات",
    dailyReminder = "تذكير يومي",
    dailyReminderSubtitle = "احصل على تذكير لعاداتك اليومية",
    dataAndStorage = "البيانات والتخزين",
    resetAllData = "إعادة تعيين جميع البيانات",
    resetAllDataSubtitle = "حذف جميع العادات والسجل نهائياً",
    resetAllDataDialogTitle = "إعادة تعيين جميع البيانات",
    resetAllDataDialogMessage = "هل أنت متأكد من رغبتك في حذف جميع العادات والسجل نهائياً؟ لا يمكن التراجع عن هذا الإجراء.",
    reset = "إعادة تعيين",
    language = "اللغة",
    languageSubtitle = "اختر لغتك المفضلة",
    performanceHighlights = "أبرز نقاط الأداء",
    currentStreak = "السلسلة الحالية",
    longestStreak = "أطول سلسلة",
    totalCompleted = "إجمالي المكتمل",
    performerHabits = "العادات الأكثر التزاماً",
    days = "أيام",
    overallAdherence = "الالتزام العام بالعادات",
    last7Days = "آخر 7 أيام",
    selectLanguage = "اختر اللغة"
)

fun getStrings(languageCode: String): Strings {
    var chosenString = EnglishStrings
    when(languageCode) {
        "fr" -> {
            chosenString = FrenchStrings
        }
        "en" -> {
            chosenString = EnglishStrings

        }
        "ar" -> {
            chosenString = ArabicStrings

        }
    }
    return chosenString
}

val LocalAppStrings = compositionLocalOf { EnglishStrings }
