package com.dbordet.michelet.data.siri

import com.dbordet.michelet.domain.TimeInfo
import java.time.Duration
import java.time.Instant
import java.time.OffsetDateTime

/** Construit la requête SIRI StopMonitoring pour un arrêt. */
fun stopMonitoringRequest(stopId: String, now: Instant): SiriRequestDTO {
    val timestamp = now.toString() // ISO-8601, ex. "2026-12-15T16:20:00Z"
    return SiriRequestDTO(
        serviceRequest = ServiceRequestDTO(
            requestTimestamp = timestamp,
            stopMonitoringRequest = StopMonitoringRequestDTO(
                requestTimestamp = timestamp,
                monitoringRef = stopId,
            ),
        ),
    )
}

/**
 * Transforme la réponse SIRI en prochain passage (ou null s'il n'y en a aucun).
 *
 * Différences avec l'ancienne API Tan :
 * - l'API ne renvoie plus "5 mn" mais une heure absolue → on calcule nous-mêmes l'attente ;
 * - les passages ne sont pas forcément triés → on prend le plus proche ;
 * - des passages déjà partis peuvent être présents → on les filtre.
 *
 * `now` est un paramètre (et pas Instant.now()) pour pouvoir tester la fonction.
 */
fun SiriResponseDTO.toNextTimeInfo(now: Instant): TimeInfo? {
    val nextVisit = serviceDelivery.stopMonitoringDeliveries
        .flatMap { it.monitoredStopVisits }
        .mapNotNull { visit ->
            val departure = visit.departureTime() ?: return@mapNotNull null
            visit to departure
        }
        .filter { (_, departure) -> !departure.isBefore(now) }
        .minByOrNull { (_, departure) -> departure }
        ?: return null

    val (visit, departure) = nextVisit
    return TimeInfo(
        time = formatWaitingTime(Duration.between(now, departure)),
        terminus = visit.monitoredVehicleJourney.destinationName?.value.orEmpty(),
    )
}

/** Heure temps réel si disponible, sinon heure théorique. */
private fun MonitoredStopVisitDTO.departureTime(): Instant? {
    val call = monitoredVehicleJourney.monitoredCall
    val raw = call.expectedDepartureTime ?: call.aimedDepartureTime ?: return null
    return OffsetDateTime.parse(raw).toInstant() // lève DateTimeParseException si format invalide
}

/** Même rendu que l'ancienne API Tan ("proche" ou "X min"). */
internal fun formatWaitingTime(waiting: Duration): String {
    val minutes = waiting.toMinutes()
    return if (minutes < 1) "Proche" else "$minutes min"
}
