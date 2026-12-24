package com.example.data.model

import androidx.annotation.DrawableRes

enum class AppLanguage { HI, EN }

enum class AppTab { EXPLORE, CHAR_DHAM, CULTURE, GUIDE }

enum class Division(val labelHi: String, val labelEn: String) {
    GARHWAL("गढ़वाल", "Garhwal"),
    KUMAON("कुमाऊँ", "Kumaon")
}

enum class DestinationCategory(val labelHi: String, val labelEn: String) {
    ALL("सभी", "All"),
    CHAR_DHAM("चार धाम", "Char Dham"),
    HILL_STATION("हिल स्टेशन", "Hill Stations"),
    TREK("ट्रैक", "Treks"),
    SPIRITUAL("तीर्थ एवं योग", "Spiritual"),
    WILDLIFE("वन्यजीव", "Wildlife")
}

data class Destination(
    val id: String,
    val nameHi: String,
    val nameEn: String,
    val districtHi: String,
    val districtEn: String,
    val division: Division,
    val category: DestinationCategory,
    val altitudeMeters: Int,
    val bestTimeHi: String,
    val bestTimeEn: String,
    val summaryHi: String,
    val summaryEn: String,
    val highlightsHi: List<String>,
    val highlightsEn: List<String>,
    val reachAirEn: String,
    val reachRailEn: String,
    val reachRoadEn: String,
    val reachAirHi: String,
    val reachRailHi: String,
    val reachRoadHi: String,
    val itineraryEn: List<String>,
    val itineraryHi: List<String>,
    val tipHi: String,
    val tipEn: String,
    val latitude: Double,
    val longitude: Double,
    @DrawableRes val imageRes: Int? = null,
    val accentIndex: Int = 0
)

data class CharDhamShrine(
    val id: String,
    val destinationId: String,
    val order: Int,
    val nameHi: String,
    val nameEn: String,
    val deityHi: String,
    val deityEn: String,
    val riverHi: String,
    val riverEn: String,
    val altitudeMeters: Int,
    val baseTownHi: String,
    val baseTownEn: String,
    val trekKm: Double,
    val seasonHi: String,
    val seasonEn: String,
    val noteHi: String,
    val noteEn: String
)

data class YatraChecklistItem(
    val id: String,
    val titleHi: String,
    val titleEn: String,
    val detailHi: String,
    val detailEn: String
)

data class PahadiDish(
    val id: String,
    val nameHi: String,
    val nameEn: String,
    val region: Division,
    val typeHi: String,
    val typeEn: String,
    val descriptionHi: String,
    val descriptionEn: String,
    val ingredientsHi: List<String>,
    val ingredientsEn: List<String>,
    val stepsHi: List<String>,
    val stepsEn: List<String>,
    val accentIndex: Int
)

data class Festival(
    val id: String,
    val nameHi: String,
    val nameEn: String,
    val monthHi: String,
    val monthEn: String,
    val regionHi: String,
    val regionEn: String,
    val storyHi: String,
    val storyEn: String,
    val accentIndex: Int
)

data class DistrictInfo(
    val nameHi: String,
    val nameEn: String,
    val division: Division,
    val headquarters: String,
    val altitudeMeters: Int,
    val highlightHi: String,
    val highlightEn: String
)

data class PahadiPhrase(
    val id: String,
    val dialect: String,
    val phraseDev: String,
    val translit: String,
    val meaningHi: String,
    val meaningEn: String
)

data class Helpline(
    val id: String,
    val titleHi: String,
    val titleEn: String,
    val number: String,
    val subtitleHi: String,
    val subtitleEn: String,
    val isUrgent: Boolean = false
)

enum class CultureSection(val labelHi: String, val labelEn: String) {
    CUISINE("व्यंजन", "Cuisine"),
    FESTIVALS("त्यौहार", "Festivals"),
    DISTRICTS("जिले व बोली", "Districts & Words")
}
