package com.dbordet.michelet.domain

data class Stop(
    val name: String,
    val id: String,
)

/**
 * Ancien code Tan : "MICH1" (Michelet, tram 2).
 * Nouvel identifiant SIRI/GTFS : "FR_NAOLIB:Quay:171" (quai "Michelet - Sciences").
 *
 * Correspondance trouvée dans stops.txt du GTFS Naolib + champ ItemIdentifier de la réponse SIRI.
 * Attention : un StopPlace (ex. "FR_NAOLIB:StopPlace:40") renvoie une réponse vide,
 * il faut interroger un Quay.
 */
fun micheletStop(): Stop {
    return Stop(
        name = "Michelet",
        id = "FR_NAOLIB:Quay:171",
    )
}
