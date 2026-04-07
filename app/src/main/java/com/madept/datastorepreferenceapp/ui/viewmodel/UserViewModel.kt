package com.madept.datastorepreferenceapp.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.madept.datastorepreferenceapp.data.datastore.PreferencesDataStoreHelper
import com.madept.datastorepreferenceapp.data.model.UserModel
import com.madept.datastorepreferenceapp.data.util.JsonReader
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class UserUiState(
    val isLoading: Boolean = true,
    val user: UserModel? = null,
    val error: String? = null,
    val isSaving: Boolean = false,
    val saveSuccess: Boolean = false
)

class UserViewModel(application: Application) : AndroidViewModel(application) {

    private val dataStore = PreferencesDataStoreHelper(application)

    private val _uiState = MutableStateFlow(UserUiState())
    val uiState: StateFlow<UserUiState> = _uiState.asStateFlow()

    companion object {
        private const val KEY_NAME = "user_name"
        private const val KEY_EMAIL = "user_email"
    }

    init {
        loadUserData()
    }

    fun loadUserData() {
        viewModelScope.launch {
            _uiState.value = UserUiState(isLoading = true)
            try {
                val user = JsonReader.readUserDataFromRaw(getApplication())
                _uiState.value = UserUiState(
                    isLoading = false,
                    user = user,
                    error = if (user == null) "Failed to load user data" else null
                )
            } catch (e: Exception) {
                _uiState.value = UserUiState(
                    isLoading = false,
                    error = e.message ?: "Unknown error occurred"
                )
            }
        }
    }

    fun updateUserProfile(name: String, email: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isSaving = true, saveSuccess = false)
            try {
                dataStore.saveString(KEY_NAME, name)
                dataStore.saveString(KEY_EMAIL, email)
                // Update the local user model as well
                val updatedUser = _uiState.value.user?.copy(name = name, email_id = email)
                _uiState.value = _uiState.value.copy(
                    user = updatedUser,
                    isSaving = false,
                    saveSuccess = true
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isSaving = false,
                    error = e.message ?: "Failed to save"
                )
            }
        }
    }

    fun clearSaveSuccess() {
        _uiState.value = _uiState.value.copy(saveSuccess = false)
    }
}