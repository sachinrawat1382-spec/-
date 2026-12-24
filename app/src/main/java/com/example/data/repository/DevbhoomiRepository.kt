package com.example.data.repository

import com.example.data.catalog.UttarakhandCulture
import com.example.data.catalog.UttarakhandDestinations
import com.example.data.local.AppPreferenceEntity
import com.example.data.local.CheckedItemEntity
import com.example.data.local.DevbhoomiDao
import com.example.data.local.SavedPlaceEntity
import com.example.data.local.VisitedShrineEntity
import com.example.data.model.AppLanguage
import com.example.data.model.CharDhamShrine
import com.example.data.model.Destination
import com.example.data.model.DistrictInfo
import com.example.data.model.Festival
import com.example.data.model.Helpline
import com.example.data.model.PahadiDish
import com.example.data.model.PahadiPhrase
import com.example.data.model.YatraChecklistItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DevbhoomiRepository(private val dao: DevbhoomiDao) {

    val destinations: List<Destination> = UttarakhandDestinations.all
    val shrines: List<CharDhamShrine> = UttarakhandCulture.charDhamShrines
    val checklistItems: List<YatraChecklistItem> = UttarakhandCulture.yatraChecklist
    val dishes: List<PahadiDish> = UttarakhandCulture.dishes
    val festivals: List<Festival> = UttarakhandCulture.festivals
    val districts: List<DistrictInfo> = UttarakhandCulture.districts
    val phrases: List<PahadiPhrase> = UttarakhandCulture.pahadiPhrases
    val helplines: List<Helpline> = UttarakhandCulture.helplines

    val savedPlaceIds: Flow<Set<String>> = dao.observeSavedPlaceIds().map { it.toSet() }
    val visitedShrineIds: Flow<Set<String>> = dao.observeVisitedShrineIds().map { it.toSet() }
    val checkedItemIds: Flow<Set<String>> = dao.observeCheckedItemIds().map { it.toSet() }

    val language: Flow<AppLanguage> = dao.observePreference(PREF_LANGUAGE).map { value ->
        if (value == AppLanguage.EN.name) AppLanguage.EN else AppLanguage.HI
    }

    val darkModeOverride: Flow<Boolean?> = dao.observePreference(PREF_DARK_MODE).map { value ->
        when (value) {
            "true" -> true
            "false" -> false
            else -> null
        }
    }

    suspend fun toggleSavePlace(destinationId: String, currentlySaved: Boolean) {
        if (currentlySaved) dao.removeSavedPlace(destinationId)
        else dao.savePlace(SavedPlaceEntity(destinationId))
    }

    suspend fun toggleShrineVisited(shrineId: String, currentlyVisited: Boolean) {
        if (currentlyVisited) dao.unmarkShrineVisited(shrineId)
        else dao.markShrineVisited(VisitedShrineEntity(shrineId))
    }

    suspend fun toggleChecklistItem(itemId: String, currentlyChecked: Boolean) {
        if (currentlyChecked) dao.uncheckItem(itemId)
        else dao.checkItem(CheckedItemEntity(itemId))
    }

    suspend fun setLanguage(language: AppLanguage) {
        dao.setPreference(AppPreferenceEntity(PREF_LANGUAGE, language.name))
    }

    suspend fun setDarkMode(dark: Boolean) {
        dao.setPreference(AppPreferenceEntity(PREF_DARK_MODE, dark.toString()))
    }

    companion object {
        private const val PREF_LANGUAGE = "app_language"
        private const val PREF_DARK_MODE = "dark_mode_override"
    }
}
