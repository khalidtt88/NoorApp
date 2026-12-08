package com.example.model

enum class PrayerIconType {
    FAJR,
    DHUHR,
    ASR,
    MAGHRIB,
    ISHA
}

data class PrayerTime(
    val name: String,
    val arabicName: String,
    val time: String,
    val isNext: Boolean = false,
    val isCompleted: Boolean = false,
    val iconType: PrayerIconType
)

data class CitySchedule(
    val id: String,
    val cityName: String,
    val country: String,
    val hijriDate: String,
    val gregorianDate: String,
    val nextPrayerName: String,
    val nextPrayerTime: String,
    val nextPrayerCountdown: String,
    val qiblaDegree: Int,
    val qiblaCardinal: String,
    val prayers: List<PrayerTime>
)

data class Surah(
    val number: Int,
    val name: String,
    val arabicName: String
)

enum class DhikrCategory {
    MORNING,
    EVENING
}

data class DhikrItem(
    val id: String,
    val category: DhikrCategory,
    val title: String,
    val arabicText: String,
    val transliteration: String,
    val translation: String,
    val targetCount: Int
)

data class TasbihPreset(
    val id: String,
    val label: String,
    val arabic: String,
    val defaultTarget: Int
)
