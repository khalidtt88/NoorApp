package com.example

import com.example.data.NoorMockData
import com.example.model.DhikrCategory
import com.example.ui.LoginErrorType
import com.example.ui.NoorViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NoorViewModelTest {

    @Test
    fun `default city is Casablanca in Arabic with five prayers`() {
        val vm = NoorViewModel()
        val state = vm.uiState.value
        assertEquals("الدار البيضاء", state.selectedCity.cityName)
        assertEquals(5, state.selectedCity.prayers.size)
        assertEquals(listOf("الفجر", "الظهر", "العصر", "المغرب", "العشاء"), state.selectedCity.prayers.map { it.name })
    }

    @Test
    fun `login validation rejects empty or invalid inputs and accepts valid credentials`() {
        val vm = NoorViewModel()
        assertFalse(vm.attemptSignIn())
        assertEquals(LoginErrorType.EMPTY_EMAIL, vm.uiState.value.emailError)
        assertEquals(LoginErrorType.EMPTY_PASSWORD, vm.uiState.value.passwordError)

        vm.onEmailChanged("not-an-email")
        vm.onPasswordChanged("secret123")
        assertFalse(vm.attemptSignIn())
        assertEquals(LoginErrorType.INVALID_EMAIL, vm.uiState.value.emailError)

        vm.onEmailChanged("amina@noor.app")
        assertTrue(vm.attemptSignIn())
        assertTrue(vm.uiState.value.isSignedIn)
        assertEquals("amina", vm.uiState.value.signedInUserLabel)
    }

    @Test
    fun `quran filter narrows 114 surahs by Arabic name`() {
        val vm = NoorViewModel()
        assertEquals(114, vm.uiState.value.filteredSurahs.size)
        vm.onSurahQueryChanged("الكهف")
        assertEquals(1, vm.uiState.value.filteredSurahs.size)
        assertEquals("الكهف", vm.uiState.value.filteredSurahs.first().arabicName)
    }

    @Test
    fun `tasbih counter increments and tracks rounds`() {
        val vm = NoorViewModel()
        repeat(33) { vm.incrementTasbih() }
        assertEquals(33, vm.uiState.value.tasbihCount)
        assertEquals(1, vm.uiState.value.tasbihRounds)

        vm.incrementTasbih()
        assertEquals(1, vm.uiState.value.tasbihCount)

        vm.resetTasbih()
        assertEquals(0, vm.uiState.value.tasbihCount)
    }

    @Test
    fun `adhkar switches between morning and evening`() {
        val vm = NoorViewModel()
        assertEquals(DhikrCategory.MORNING, vm.uiState.value.selectedDhikrCategory)
        assertTrue(vm.uiState.value.visibleAdhkar.all { it.category == DhikrCategory.MORNING })

        vm.selectDhikrCategory(DhikrCategory.EVENING)
        assertEquals(DhikrCategory.EVENING, vm.uiState.value.selectedDhikrCategory)
        assertTrue(vm.uiState.value.visibleAdhkar.all { it.category == DhikrCategory.EVENING })
        assertTrue(NoorMockData.surahs.size == 114)
    }

    @Test
    fun `selecting another Moroccan city updates prayer times`() {
        val vm = NoorViewModel()
        val marrakesh = vm.uiState.value.cities.first { it.id == "marrakesh" }
        vm.selectCity(marrakesh)

        val updated = vm.uiState.value.selectedCity
        assertEquals("مراكش", updated.cityName)
        assertEquals("15:46", updated.nextPrayerTime)
        assertEquals("18:09", updated.prayers.first { it.name == "المغرب" }.time)
    }
}
