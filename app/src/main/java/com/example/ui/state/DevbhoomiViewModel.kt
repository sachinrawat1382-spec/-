package com.example.ui.state

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.DevbhoomiDatabase
import com.example.data.model.AppLanguage
import com.example.data.model.AppTab
import com.example.data.model.CultureSection
import com.example.data.model.Destination
import com.example.data.model.DestinationCategory
import com.example.data.model.PahadiDish
import com.example.data.repository.DevbhoomiRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class DevbhoomiUiState(
    val language: AppLanguage = AppLanguage.HI,
    val darkModeOverride: Boolean? = null,
    val currentTab: AppTab = AppTab.EXPLORE,
    val selectedCategory: DestinationCategory = DestinationCategory.ALL,
    val searchQuery: String = "",
    val selectedCultureSection: CultureSection = CultureSection.CUISINE,
    val selectedDestinationId: String? = null,
    val selectedDish: PahadiDish? = null,
    val savedPlaceIds: Set<String> = emptySet(),
    val visitedShrineIds: Set<String> = emptySet(),
    val checkedItemIds: Set<String> = emptySet(),
    val destinations: List<Destination> = emptyList()
) {
    val selectedDestination: Destination?
        get() = selectedDestinationId?.let { id -> destinations.find { it.id == id } }

    val filteredDestinations: List<Destination>
        get() {
            val query = searchQuery.trim().lowercase()
            return destinations.filter { place ->
                val matchesCategory =
                    selectedCategory == DestinationCategory.ALL || place.category == selectedCategory
                val matchesQuery = query.isEmpty() ||
                    place.nameEn.lowercase().contains(query) ||
                    place.nameHi.contains(query) ||
                    place.districtEn.lowercase().contains(query) ||
                    place.districtHi.contains(query) ||
                    place.division.labelEn.lowercase().contains(query) ||
                    place.division.labelHi.contains(query)
                matchesCategory && matchesQuery
            }
        }

    val savedDestinations: List<Destination>
        get() = destinations.filter { savedPlaceIds.contains(it.id) }
}

private data class LocalNavState(
    val currentTab: AppTab = AppTab.EXPLORE,
    val selectedCategory: DestinationCategory = DestinationCategory.ALL,
    val searchQuery: String = "",
    val selectedCultureSection: CultureSection = CultureSection.CUISINE,
    val selectedDestinationId: String? = null,
    val selectedDish: PahadiDish? = null
)

private data class PersistedState(
    val savedPlaceIds: Set<String>,
    val visitedShrineIds: Set<String>,
    val checkedItemIds: Set<String>,
    val language: AppLanguage,
    val darkModeOverride: Boolean?
)

class DevbhoomiViewModel(application: Application) : AndroidViewModel(application) {

    val repository = DevbhoomiRepository(DevbhoomiDatabase.getInstance(application).dao())

    private val localNav = MutableStateFlow(LocalNavState())

    private val persistedFlow = combine(
        repository.savedPlaceIds,
        repository.visitedShrineIds,
        repository.checkedItemIds,
        repository.language,
        repository.darkModeOverride
    ) { savedIds, visitedIds, checkedIds, lang, darkOverride ->
        PersistedState(
            savedPlaceIds = savedIds,
            visitedShrineIds = visitedIds,
            checkedItemIds = checkedIds,
            language = lang,
            darkModeOverride = darkOverride
        )
    }

    val uiState: StateFlow<DevbhoomiUiState> = combine(localNav, persistedFlow) { nav, persisted ->
        DevbhoomiUiState(
            language = persisted.language,
            darkModeOverride = persisted.darkModeOverride,
            currentTab = nav.currentTab,
            selectedCategory = nav.selectedCategory,
            searchQuery = nav.searchQuery,
            selectedCultureSection = nav.selectedCultureSection,
            selectedDestinationId = nav.selectedDestinationId,
            selectedDish = nav.selectedDish,
            savedPlaceIds = persisted.savedPlaceIds,
            visitedShrineIds = persisted.visitedShrineIds,
            checkedItemIds = persisted.checkedItemIds,
            destinations = repository.destinations
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DevbhoomiUiState(destinations = repository.destinations)
    )

    fun selectTab(tab: AppTab) {
        localNav.value = localNav.value.copy(currentTab = tab, selectedDestinationId = null)
    }

    fun selectCategory(category: DestinationCategory) {
        localNav.value = localNav.value.copy(selectedCategory = category)
    }

    fun updateSearchQuery(query: String) {
        localNav.value = localNav.value.copy(searchQuery = query)
    }

    fun selectCultureSection(section: CultureSection) {
        localNav.value = localNav.value.copy(selectedCultureSection = section)
    }

    fun openDestination(destinationId: String) {
        localNav.value = localNav.value.copy(selectedDestinationId = destinationId)
    }

    fun closeDestination() {
        localNav.value = localNav.value.copy(selectedDestinationId = null)
    }

    fun openDish(dish: PahadiDish) {
        localNav.value = localNav.value.copy(selectedDish = dish)
    }

    fun closeDish() {
        localNav.value = localNav.value.copy(selectedDish = null)
    }

    fun toggleSavePlace(destinationId: String) {
        val isCurrentlySaved = uiState.value.savedPlaceIds.contains(destinationId)
        viewModelScope.launch { repository.toggleSavePlace(destinationId, isCurrentlySaved) }
    }

    fun toggleShrineVisited(shrineId: String) {
        val isCurrentlyVisited = uiState.value.visitedShrineIds.contains(shrineId)
        viewModelScope.launch { repository.toggleShrineVisited(shrineId, isCurrentlyVisited) }
    }

    fun toggleChecklistItem(itemId: String) {
        val isCurrentlyChecked = uiState.value.checkedItemIds.contains(itemId)
        viewModelScope.launch { repository.toggleChecklistItem(itemId, isCurrentlyChecked) }
    }

    fun toggleLanguage() {
        val next = if (uiState.value.language == AppLanguage.HI) AppLanguage.EN else AppLanguage.HI
        viewModelScope.launch { repository.setLanguage(next) }
    }

    fun toggleTheme(currentlyDark: Boolean) {
        viewModelScope.launch { repository.setDarkMode(!currentlyDark) }
    }
}
