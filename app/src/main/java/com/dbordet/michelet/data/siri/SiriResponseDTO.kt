package com.dbordet.michelet.data.siri

import kotlinx.serialization.Serializable
import nl.adaptivity.xmlutil.serialization.XmlElement
import nl.adaptivity.xmlutil.serialization.XmlSerialName
import nl.adaptivity.xmlutil.serialization.XmlValue

/**
 * Réponse SIRI "StopMonitoring" (extrait simplifié d'une vraie réponse du 2026-12-15) :
 * ```xml
 * <Siri xmlns="http://www.siri.org.uk/siri" version="2.0">
 *   <ServiceDelivery>
 *     <StopMonitoringDelivery version="2.0">
 *       <Status>true</Status>
 *       <MonitoredStopVisit>
 *         <MonitoringRef>FR_NAOLIB:Quay:171</MonitoringRef>
 *         <MonitoredVehicleJourney>
 *           <LineRef>FR_NAOLIB:Line:2:LOC</LineRef>
 *           <DestinationName xml:lang="fr">Orvault Grand Val</DestinationName>
 *           <MonitoredCall>
 *             <AimedDepartureTime>2026-12-15T17:27:00+01:00</AimedDepartureTime>
 *             <ExpectedDepartureTime>2026-12-15T17:29:06+01:00</ExpectedDepartureTime>
 *           </MonitoredCall>
 *         </MonitoredVehicleJourney>
 *       </MonitoredStopVisit>
 *       ...
 * ```
 * Seuls les champs utiles à l'app sont déclarés : tout le reste est ignoré
 * (cf. `ignoreUnknownChildren()` dans [com.dbordet.michelet.data.HttpClient]).
 */
@Serializable
@XmlSerialName("Siri", SiriConfig.NAMESPACE, "")
data class SiriResponseDTO(
    @XmlElement(true)
    val serviceDelivery: ServiceDeliveryDTO,
)

@Serializable
@XmlSerialName("ServiceDelivery", SiriConfig.NAMESPACE, "")
data class ServiceDeliveryDTO(
    @XmlElement(true)
    val stopMonitoringDeliveries: List<StopMonitoringDeliveryDTO> = emptyList(),
)

@Serializable
@XmlSerialName("StopMonitoringDelivery", SiriConfig.NAMESPACE, "")
data class StopMonitoringDeliveryDTO(
    /** false si le serveur n'a pas pu traiter la requête. */
    @XmlElement(true)
    @XmlSerialName("Status", SiriConfig.NAMESPACE, "")
    val status: Boolean = true,
    /** Liste vide = aucun passage à venir (ou identifiant d'arrêt inconnu !). */
    @XmlElement(true)
    val monitoredStopVisits: List<MonitoredStopVisitDTO> = emptyList(),
)

@Serializable
@XmlSerialName("MonitoredStopVisit", SiriConfig.NAMESPACE, "")
data class MonitoredStopVisitDTO(
    @XmlElement(true)
    @XmlSerialName("MonitoringRef", SiriConfig.NAMESPACE, "")
    val monitoringRef: String,
    @XmlElement(true)
    val monitoredVehicleJourney: MonitoredVehicleJourneyDTO,
)

@Serializable
@XmlSerialName("MonitoredVehicleJourney", SiriConfig.NAMESPACE, "")
data class MonitoredVehicleJourneyDTO(
    /** ex. "FR_NAOLIB:Line:2:LOC" → ligne "2". */
    @XmlElement(true)
    @XmlSerialName("LineRef", SiriConfig.NAMESPACE, "")
    val lineRef: String,
    /** ex. <DestinationName xml:lang="fr">Orvault Grand Val</DestinationName> */
    @XmlElement(true)
    val destinationName: DestinationNameDTO? = null,
    @XmlElement(true)
    val monitoredCall: MonitoredCallDTO,
)

/** Texte traduisible : l'attribut `xml:lang` est ignoré, seul le texte est gardé. */
@Serializable
@XmlSerialName("DestinationName", SiriConfig.NAMESPACE, "")
data class DestinationNameDTO(
    @XmlValue
    val value: String,
)

@Serializable
@XmlSerialName("MonitoredCall", SiriConfig.NAMESPACE, "")
data class MonitoredCallDTO(
    /** Heure théorique (grille horaire), format ISO-8601 avec fuseau. */
    @XmlElement(true)
    @XmlSerialName("AimedDepartureTime", SiriConfig.NAMESPACE, "")
    val aimedDepartureTime: String? = null,
    /** Heure estimée temps réel : absente si le véhicule n'est pas suivi. */
    @XmlElement(true)
    @XmlSerialName("ExpectedDepartureTime", SiriConfig.NAMESPACE, "")
    val expectedDepartureTime: String? = null,
)
