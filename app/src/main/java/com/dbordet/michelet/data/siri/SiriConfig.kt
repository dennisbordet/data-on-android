package com.dbordet.michelet.data.siri

/**
 * Configuration de l'API temps réel SIRI de Naolib (ex-Tan).
 *
 * Sources (à revérifier si l'API ne répond plus) :
 * - Dataset page: https://transport.data.gouv.fr/datasets/reseau-de-transports-collectifs-naolib
 *   (resource "SIRI")
 * - Doc / Swagger: https://data.nantesmetropole.fr/explore/dataset/244400404_services_temps_reel_transports_commun_naolib_nantes_metropole_siri/
 *
 * Testé le 2026-12-15 :
 * - POST d'un document XML SIRI, aucune clé d'API requise
 * - RequestorRef = "opendata"
 * - Limite : 1 requête toutes les 30 secondes (HTTP 429 au-delà)
 */
object SiriConfig {
    /** URL de base Retrofit (doit finir par "/"). Endpoint complet = BASE_URL + "services". */
    const val BASE_URL = "https://api.okina.fr/gateway/sem/realtime/anshar/"

    /** Identifiant du client appelant. Valeur donnée par le portail open data. */
    const val REQUESTOR_REF = "opendata"

    /** Namespace XML SIRI : tous les éléments de la requête et de la réponse en font partie. */
    const val NAMESPACE = "http://www.siri.org.uk/siri"

    const val VERSION = "2.0"
}
