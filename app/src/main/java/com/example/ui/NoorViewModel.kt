package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.data.NoorMockData
import com.example.model.CitySchedule
import com.example.model.DhikrCategory
import com.example.model.DhikrItem
import com.example.model.Surah
import com.example.model.TasbihPreset
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class LoginErrorType {
    NONE,
    EMPTY_EMAIL,
    INVALID_EMAIL,
    EMPTY_PASSWORD
}

data class NoorUiState(
    val isSignedIn: Boolean = false,
    val signedInUserLabel: String? = null,
    val emailInput: String = "",
    val passwordInput: String = "",
    val emailError: LoginErrorType = LoginErrorType.NONE,
    val passwordError: LoginErrorType = LoginErrorType.NONE,
    val cities: List<CitySchedule> = NoorMockData.citySchedules,
    val selectedCity: CitySchedule = NoorMockData.citySchedules.first(),
    val surahQuery: String = "",
    val allSurahs: List<Surah> = NoorMockData.surahs,
    val selectedDhikrCategory: DhikrCategory = DhikrCategory.MORNING,
    val adhkarItems: List<DhikrItem> = NoorMockData.adhkarList,
    val dhikrCounts: Map<String, Int> = emptyMap(),
    val tasbihPresets: List<TasbihPreset> = NoorMockData.tasbihPresets,
    val selectedTasbihPreset: TasbihPreset = NoorMockData.tasbihPresets.first(),
    val tasbihCount: Int = 0,
    val tasbihTarget: Int? = 33,
    val tasbihRounds: Int = 0
) {
    val filteredSurahs: List<Surah>
        get() {
            val q = surahQuery.trim()
            if (q.isEmpty()) return allSurahs
            return allSurahs.filter { surah ->
                surah.name.contains(q, ignoreCase = true) ||
                    surah.arabicName.contains(q) ||
                    surah.number.toString() == q
            }
        }

    val visibleAdhkar: List<DhikrItem>
        get() = adhkarItems.filter { it.category == selectedDhikrCategory }
}

class NoorViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(NoorUiState())
    val uiState: StateFlow<NoorUiState> = _uiState.asStateFlow()

    fun onEmailChanged(value: String) {
        _uiState.update {
            it.copy(
                emailInput = value,
                emailError = LoginErrorType.NONE
            )
        }
    }

    fun onPasswordChanged(value: String) {
        _uiState.update {
            it.copy(
                passwordInput = value,
                passwordError = LoginErrorType.NONE
            )
        }
    }

    fun attemptSignIn(): Boolean {
        val current = _uiState.value
        val trimmedEmail = current.emailInput.trim()

        val emailErr = when {
            trimmedEmail.isEmpty() -> LoginErrorType.EMPTY_EMAIL
            !EMAIL_REGEX.matches(trimmedEmail) -> LoginErrorType.INVALID_EMAIL
            else -> LoginErrorType.NONE
        }
        val passwordErr = if (current.passwordInput.isEmpty()) {
            LoginErrorType.EMPTY_PASSWORD
        } else {
            LoginErrorType.NONE
        }

        if (emailErr != LoginErrorType.NONE || passwordErr != LoginErrorType.NONE) {
            _uiState.update {
                it.copy(emailError = emailErr, passwordError = passwordErr)
            }
            return false
        }

        val displayName = trimmedEmail.substringBefore("@").ifBlank { trimmedEmail }
        _uiState.update {
            it.copy(
                isSignedIn = true,
                signedInUserLabel = displayName,
                emailError = LoginErrorType.NONE,
                passwordError = LoginErrorType.NONE
            )
        }
        return true
    }

    fun continueAsGuest() {
        _uiState.update {
            it.copy(
                isSignedIn = true,
                signedInUserLabel = null,
                emailError = LoginErrorType.NONE,
                passwordError = LoginErrorType.NONE
            )
        }
    }

    fun returnToLogin() {
        _uiState.update {
            it.copy(
                isSignedIn = false,
                passwordInput = ""
            )
        }
    }

    fun selectCity(city: CitySchedule) {
        _uiState.update { it.copy(selectedCity = city) }
    }

    fun onSurahQueryChanged(query: String) {
        _uiState.update { it.copy(surahQuery = query) }
    }

    fun selectDhikrCategory(category: DhikrCategory) {
        _uiState.update { it.copy(selectedDhikrCategory = category) }
    }

    fun incrementTasbih() {
        _uiState.update { state ->
            val target = state.tasbihTarget
            val nextRaw = state.tasbihCount + 1
            if (target != null && nextRaw >= target) {
                if (nextRaw > target) {
                    state.copy(tasbihCount = 1)
                } else {
                    state.copy(
                        tasbihCount = target,
                        tasbihRounds = state.tasbihRounds + 1
                    )
                }
            } else {
                state.copy(tasbihCount = nextRaw)
            }
        }
    }

    fun resetTasbih() {
        _uiState.update { it.copy(tasbihCount = 0) }
    }

    fun selectTasbihPreset(preset: TasbihPreset) {
        _uiState.update {
            it.copy(
                selectedTasbihPreset = preset,
                tasbihTarget = preset.defaultTarget,
                tasbihCount = 0
            )
        }
    }

    fun selectTasbihTarget(target: Int?) {
        _uiState.update {
            it.copy(
                tasbihTarget = target,
                tasbihCount = 0
            )
        }
    }

    fun incrementDhikrItem(item: DhikrItem) {
        _uiState.update { state ->
            val current = state.dhikrCounts[item.id] ?: 0
            val next = if (current >= item.targetCount) 0 else current + 1
            state.copy(dhikrCounts = state.dhikrCounts + (item.id to next))
        }
    }

    companion object {
        private val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    }
}
