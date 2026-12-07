package com.zineddine.habittracker.mainStructure.ui

import androidx.compose.runtime.compositionLocalOf
import kotlinx.datetime.DayOfWeek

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
    val selectLanguage: String,
    val templateReadPages: String,
    val templateMorningWorkout: String,
    val templateDrinkWater: String,
    val templateCodeHour: String,
    val templateSleepEarly: String,
    val habitNamePlaceholder: String,
    val habitIcon: String,
    val quickTemplates: String,
    val cloudBackupTitle: String,
    val cloudBackupSubtitle: String,
    val loginWithGoogle: String,
    val logout: String,
    val logoutDialogTitle: String,
    val logoutDialogMessage: String,
    val sync: String,
    val lastSynced: String,
    val neverSynced: String,
    val justNow: String,
    val userDefaultName: String,
    val mon: String,
    val tue: String,
    val wed: String,
    val thu: String,
    val fri: String,
    val sat: String,
    val sun: String,
    val pullData: String,
    val pullDataDialogTitle: String,
    val pullDataDialogMessage: String,
    val confirmPull: String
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
    selectLanguage = "Select Language",
    templateReadPages = "Read 15 pages",
    templateMorningWorkout = "Morning workout",
    templateDrinkWater = "Drink 2.5L water",
    templateCodeHour = "Code 1 hour",
    templateSleepEarly = "Sleep early",
    habitNamePlaceholder = "ex: Wake Up Early",
    habitIcon = "Habit icon",
    quickTemplates = "Quick Templates",
    cloudBackupTitle = "Cloud Backup & Sync",
    cloudBackupSubtitle = "Sign in to back up your habits and restore them on another device.",
    loginWithGoogle = "Login using Google",
    logout = "Log out",
    logoutDialogTitle = "Confirm Logout",
    logoutDialogMessage = "Are you sure you want to log out from your Google account?",
    sync = "Sync",
    lastSynced = "Last synced",
    neverSynced = "Never synced",
    justNow = "Just now",
    userDefaultName = "Google User",
    mon = "Mon",
    tue = "Tue",
    wed = "Wed",
    thu = "Thu",
    fri = "Fri",
    sat = "Sat",
    sun = "Sun",
    pullData = "Pull",
    pullDataDialogTitle = "Pull Data from Cloud",
    pullDataDialogMessage = "Are you sure you want to pull your habits and history from Firestore? This will update your local data.",
    confirmPull = "Pull"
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
    selectLanguage = "Sélectionner la langue",
    templateReadPages = "Lire 15 pages",
    templateMorningWorkout = "Entraînement matinal",
    templateDrinkWater = "Boire 2.5L d'eau",
    templateCodeHour = "Coder 1 heure",
    templateSleepEarly = "Se coucher tôt",
    habitNamePlaceholder = "ex: Se lever tôt",
    habitIcon = "Icône de l'habitude",
    quickTemplates = "Modèles rapides",
    cloudBackupTitle = "Sauvegarde et Synchro Cloud",
    cloudBackupSubtitle = "Connectez-vous pour sauvegarder vos habitudes et les restaurer sur un autre appareil.",
    loginWithGoogle = "Se connecter avec Google",
    logout = "Se déconnecter",
    logoutDialogTitle = "Confirmer la déconnexion",
    logoutDialogMessage = "Êtes-vous sûr de vouloir vous déconnecter de votre compte Google ?",
    sync = "Synchroniser",
    lastSynced = "Dernière synchro",
    neverSynced = "Jamais synchronisé",
    justNow = "À l'instant",
    userDefaultName = "Utilisateur Google",
    mon = "Lun",
    tue = "Mar",
    wed = "Mer",
    thu = "Jeu",
    fri = "Ven",
    sat = "Sam",
    sun = "Dim",
    pullData = "Récupérer",
    pullDataDialogTitle = "Récupérer les données du cloud",
    pullDataDialogMessage = "Êtes-vous sûr de vouloir récupérer vos habitudes et votre historique depuis Firestore ? Cela mettra à jour vos données locales.",
    confirmPull = "Récupérer"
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
    selectLanguage = "اختر اللغة",
    templateReadPages = "قراءة 15 صفحة",
    templateMorningWorkout = "تمرين الصباح",
    templateDrinkWater = "شرب 2.5 لتر ماء",
    templateCodeHour = "البرمجة لمدة ساعة",
    templateSleepEarly = "النوم مبكراً",
    habitNamePlaceholder = "مثال: الاستيقاظ مبكراً",
    habitIcon = "أيقونة العادة",
    quickTemplates = "قوالب سريعة",
    cloudBackupTitle = "النسخ الاحتياطي والمزامنة السحابية",
    cloudBackupSubtitle = "سجل الدخول لحفظ عاداتك واستعادتها على جهاز آخر.",
    loginWithGoogle = "تسجيل الدخول باستخدام جوجل",
    logout = "تسجيل الخروج",
    logoutDialogTitle = "تأكيد تسجيل الخروج",
    logoutDialogMessage = "هل أنت متأكد من رغبتك في تسجيل الخروج من حساب جوجل الخاص بك؟",
    sync = "مزامنة",
    lastSynced = "آخر مزامنة",
    neverSynced = "لم تتم المزامنة أبداً",
    justNow = "الآن",
    userDefaultName = "مستخدم جوجل",
    mon = "الإثنين",
    tue = "الثلاثاء",
    wed = "الأربعاء",
    thu = "الخميس",
    fri = "الجمعة",
    sat = "السبت",
    sun = "الأحد",
    pullData = "سحب",
    pullDataDialogTitle = "سحب البيانات من السحابة",
    pullDataDialogMessage = "هل أنت متأكد من رغبتك في سحب عاداتك وسجلك من Firestore؟ سيؤدي ذلك إلى تحديث بياناتك المحلية.",
    confirmPull = "سحب"
)

fun Strings.getDayOfWeekName(dayOfWeek: DayOfWeek): String {
    return when(dayOfWeek) {
        DayOfWeek.MONDAY -> mon
        DayOfWeek.TUESDAY -> tue
        DayOfWeek.WEDNESDAY -> wed
        DayOfWeek.THURSDAY -> thu
        DayOfWeek.FRIDAY -> fri
        DayOfWeek.SATURDAY -> sat
        DayOfWeek.SUNDAY -> sun
        else -> dayOfWeek.name.take(3)
    }
}

fun Strings.formatDays(count: Int): String {
    return when (this.days) {
        FrenchStrings.days -> if (count <= 1) "$count Jour" else "$count Jours"
        ArabicStrings.days -> when (count) {
            0 -> "0 أيام"
            1 -> "يوم واحد"
            2 -> "يومان"
            in 3..10 -> "$count أيام"
            else -> "$count يوماً"
        }
        else -> if (count == 1) "$count Day" else "$count Days"
    }
}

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
