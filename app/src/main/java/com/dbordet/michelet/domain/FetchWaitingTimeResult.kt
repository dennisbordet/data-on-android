package com.dbordet.michelet.domain

/**
 * Résultat d'un appel réseau : soit un succès, soit une erreur typée
 * que l'UI peut afficher (plutôt qu'une fausse valeur ou un crash).
 */
sealed interface FetchWaitingTimeResult {
    data class Success(val timeInfo: TimeInfo) : FetchWaitingTimeResult

    /** Réponse valide mais aucun passage (fin de service, ou mauvais identifiant d'arrêt). */
    data object NoDeparture : FetchWaitingTimeResult

    /** Pas de connexion, timeout... */
    data object NetworkError : FetchWaitingTimeResult

    /** HTTP 429 : l'API limite à 1 requête toutes les 30 s. */
    data object TooManyRequests : FetchWaitingTimeResult

    /** Autre code HTTP d'erreur, ou Status=false dans la réponse SIRI. */
    data class ServerError(val code: Int?) : FetchWaitingTimeResult

    /** XML ou date illisible. */
    data object InvalidResponse : FetchWaitingTimeResult
}
