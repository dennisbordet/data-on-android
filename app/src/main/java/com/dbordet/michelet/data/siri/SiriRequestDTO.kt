package com.dbordet.michelet.data.siri

import kotlinx.serialization.Serializable
import nl.adaptivity.xmlutil.serialization.XmlElement
import nl.adaptivity.xmlutil.serialization.XmlSerialName

/**
 * Requête SIRI "StopMonitoring" : "donne-moi les prochains passages à cet arrêt".
 *
 * Une fois sérialisée en XML, elle ressemble à :
 * ```xml
 * <Siri xmlns="http://www.siri.org.uk/siri" version="2.0">
 *   <ServiceRequest>
 *     <RequestTimestamp>2026-12-15T16:20:00Z</RequestTimestamp>
 *     <RequestorRef>opendata</RequestorRef>
 *     <StopMonitoringRequest version="2.0">
 *       <RequestTimestamp>2026-12-15T16:20:00Z</RequestTimestamp>
 *       <MonitoringRef>FR_NAOLIB:Quay:171</MonitoringRef>
 *     </StopMonitoringRequest>
 *   </ServiceRequest>
 * </Siri>
 * ```
 *
 * Attention : avec xmlutil, une propriété `String` devient par défaut un *attribut* XML.
 * `@XmlElement(true)` en fait un *élément* enfant (`<Tag>valeur</Tag>`).
 */
@Serializable
@XmlSerialName("Siri", SiriConfig.NAMESPACE, "")
data class SiriRequestDTO(
    val version: String = SiriConfig.VERSION, // attribut version="2.0"
    @XmlElement(true)
    val serviceRequest: ServiceRequestDTO,
)

@Serializable
@XmlSerialName("ServiceRequest", SiriConfig.NAMESPACE, "")
data class ServiceRequestDTO(
    @XmlElement(true)
    @XmlSerialName("RequestTimestamp", SiriConfig.NAMESPACE, "")
    val requestTimestamp: String,
    @XmlElement(true)
    @XmlSerialName("RequestorRef", SiriConfig.NAMESPACE, "")
    val requestorRef: String = SiriConfig.REQUESTOR_REF,
    @XmlElement(true)
    val stopMonitoringRequest: StopMonitoringRequestDTO,
)

@Serializable
@XmlSerialName("StopMonitoringRequest", SiriConfig.NAMESPACE, "")
data class StopMonitoringRequestDTO(
    val version: String = SiriConfig.VERSION, // attribut version="2.0"
    @XmlElement(true)
    @XmlSerialName("RequestTimestamp", SiriConfig.NAMESPACE, "")
    val requestTimestamp: String,
    /** Identifiant de l'arrêt, ex. "FR_NAOLIB:Quay:171" (cf. stops.txt du GTFS). */
    @XmlElement(true)
    @XmlSerialName("MonitoringRef", SiriConfig.NAMESPACE, "")
    val monitoringRef: String,
)
