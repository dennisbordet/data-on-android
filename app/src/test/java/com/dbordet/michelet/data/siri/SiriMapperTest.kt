package com.dbordet.michelet.data.siri

import com.dbordet.michelet.domain.TimeInfo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.Instant
import java.time.OffsetDateTime

/**
 * Les fixtures (src/test/resources) sont de vraies réponses de l'API SIRI Naolib
 * capturées le 2026-12-15 pour l'arrêt Michelet (FR_NAOLIB:Quay:171).
 */
class SiriMapperTest {

    private fun readFixture(name: String): SiriResponseDTO {
        val content = javaClass.classLoader!!.getResource(name)!!.readText()
        return siriXml.decodeFromString(SiriResponseDTO.serializer(), content)
    }

    private fun at(time: String): Instant = OffsetDateTime.parse(time).toInstant()

    @Test
    fun `parses every monitored stop visit of the real response`() {
        val response = readFixture("siri_stop_monitoring_michelet.xml")

        val visits = response.serviceDelivery.stopMonitoringDeliveries.single().monitoredStopVisits
        assertEquals(4, visits.size)
        assertEquals("FR_NAOLIB:Quay:171", visits.first().monitoringRef)
        assertEquals("FR_NAOLIB:Line:2:LOC", visits.first().monitoredVehicleJourney.lineRef)
        assertEquals("Orvault Grand Val", visits.first().monitoredVehicleJourney.destinationName?.value)
        assertEquals(
            "2026-12-15T17:19:05+01:00",
            visits.first().monitoredVehicleJourney.monitoredCall.expectedDepartureTime,
        )
    }

    @Test
    fun `picks the closest upcoming departure, ignoring past ones and API order`() {
        val response = readFixture("siri_stop_monitoring_michelet.xml")

        // Ordre dans la réponse : 17:19:05 (passé), 17:29:06, 17:24:41, 17:31:00
        val timeInfo = response.toNextTimeInfo(now = at("2026-12-15T17:20:00+01:00"))

        assertEquals(TimeInfo(time = "4 min", terminus = "Orvault Grand Val"), timeInfo)
    }

    @Test
    fun `shows Proche when departure is less than one minute away`() {
        val response = readFixture("siri_stop_monitoring_michelet.xml")

        val timeInfo = response.toNextTimeInfo(now = at("2026-12-15T17:24:10+01:00"))

        assertEquals("Proche", timeInfo?.time)
    }

    @Test
    fun `returns null when there is no departure`() {
        val response = readFixture("siri_stop_monitoring_empty.xml")

        assertNull(response.toNextTimeInfo(now = at("2026-12-15T17:20:00+01:00")))
    }

    @Test
    fun `serializes the StopMonitoring request in the SIRI namespace`() {
        val request = stopMonitoringRequest("FR_NAOLIB:Quay:171", Instant.parse("2026-12-15T16:20:00Z"))

        val xml = siriXml.encodeToString(SiriRequestDTO.serializer(), request)

        assertTrue(xml, xml.contains("""<Siri xmlns="http://www.siri.org.uk/siri" version="2.0">"""))
        assertTrue(xml, xml.contains("<RequestorRef>opendata</RequestorRef>"))
        assertTrue(xml, xml.contains("""<StopMonitoringRequest version="2.0">"""))
        assertTrue(xml, xml.contains("<RequestTimestamp>2026-12-15T16:20:00Z</RequestTimestamp>"))
        assertTrue(xml, xml.contains("<MonitoringRef>FR_NAOLIB:Quay:171</MonitoringRef>"))
    }
}
