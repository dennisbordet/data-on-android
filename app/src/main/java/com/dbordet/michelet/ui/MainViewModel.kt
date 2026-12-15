package com.dbordet.michelet.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dbordet.michelet.domain.FetchWaitingTimeResult
import com.dbordet.michelet.domain.FetchWaitingTimeUseCase
import com.dbordet.michelet.domain.GetWaitingTimeMicheletUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class MainViewModel(
    getWaitingTimeMicheletUseCase: GetWaitingTimeMicheletUseCase,
    private val fetchWaitingTimeUseCase: FetchWaitingTimeUseCase,
): ViewModel() {
    /** Dernière valeur connue (base de données) : reste affichée même si le réseau échoue. */
    val state = getWaitingTimeMicheletUseCase.execute().map { timeInfo ->
        "${timeInfo.time} - ${timeInfo.terminus}"
    }

    private val _error = MutableStateFlow<String?>(null)
    /** Message d'erreur du dernier rafraîchissement (null si OK). */
    val error: StateFlow<String?> = _error.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _error.value = when (val result = fetchWaitingTimeUseCase.execute()) {
                is FetchWaitingTimeResult.Success -> null
                FetchWaitingTimeResult.NoDeparture -> "Aucun passage prévu"
                FetchWaitingTimeResult.NetworkError -> "Pas de connexion réseau"
                FetchWaitingTimeResult.TooManyRequests -> "Trop de requêtes : réessayez dans 30 s"
                is FetchWaitingTimeResult.ServerError -> "Erreur serveur (${result.code ?: "SIRI"})"
                FetchWaitingTimeResult.InvalidResponse -> "Réponse du serveur illisible"
            }
        }
    }

}
