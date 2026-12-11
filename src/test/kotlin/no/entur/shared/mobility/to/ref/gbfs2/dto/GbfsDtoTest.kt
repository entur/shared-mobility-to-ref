package no.entur.shared.mobility.to.ref.gbfs2.dto

import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import io.kotest.matchers.shouldBe
import java.io.FileNotFoundException
import org.junit.jupiter.api.Test

class GbfsDtoTest {
    private val mapper = jacksonObjectMapper()

    // Numbers compare by value, so 1730293002 (Long) matches 1.730293002E9 in the source file
    private val numericValueComparator =
        Comparator<JsonNode> { a, b ->
            if (a.isNumber && b.isNumber) a.doubleValue().compareTo(b.doubleValue()) else if (a == b) 0 else 1
        }

    private inline fun <reified T> assertRoundTrip(json: String) {
        val dto: T = mapper.readValue(json)
        val original = mapper.readTree(json)
        val serialized = mapper.readTree(mapper.writeValueAsString(dto))
        original.equals(numericValueComparator, serialized) shouldBe true
    }

    @Test
    fun `gbfs manifest round-trips`() = assertRoundTrip<GbfsManifest>(getFile("gbfs.json"))

    @Test
    fun `gbfs feeds round-trip`() {
        assertRoundTrip<GbfsFeedsResponse>(getFile("eziotrondheim-gbfs.json"))
        assertRoundTrip<GbfsFeedsResponse>(getFile("basimbysykkel-gbfs.json"))
        assertRoundTrip<GbfsFeedsResponse>(getFile("evietrondheim-gbfs.json"))
    }

    @Test
    fun `free bike status round-trips`() {
        assertRoundTrip<FreeBikeStatusResponse>(getFile("eziotrondheim-free_bike_status.json"))
        assertRoundTrip<FreeBikeStatusResponse>(getFile("basimbysykkel-free_bike_status.json"))
        assertRoundTrip<FreeBikeStatusResponse>(getFile("evietrondheim-free_bike_status.json"))
    }

    @Test
    fun `geofencing zones round-trip`() {
        assertRoundTrip<GeofencingZonesResponse>(getFile("eziotrondheim-geofencing_zones.json"))
        assertRoundTrip<GeofencingZonesResponse>(getFile("evietrondheim-geofencing_zones.json"))
    }

    @Test
    fun `station information round-trips`() {
        assertRoundTrip<StationInformationResponse>(getFile("eziotrondheim-station_information.json"))
        assertRoundTrip<StationInformationResponse>(getFile("basimbysykkel-station_information.json"))
    }

    @Test
    fun `station status round-trips`() = assertRoundTrip<StationStatusResponse>(getFile("basimbysykkel-station_status.json"))

    @Test
    fun `system alerts round-trip`() = assertRoundTrip<SystemAlertsResponse>(getFile("evietrondheim-system_alerts.json"))

    @Test
    fun `system hours round-trip`() = assertRoundTrip<SystemHoursResponse>(getFile("eziotrondheim-system_hours.json"))

    @Test
    fun `system information round-trips`() {
        assertRoundTrip<SystemInformationResponse>(getFile("eziotrondheim-system_information.json"))
        assertRoundTrip<SystemInformationResponse>(getFile("basimbysykkel-system_information.json"))
        assertRoundTrip<SystemInformationResponse>(getFile("evietrondheim-system_information.json"))
    }

    @Test
    fun `system pricing plans round-trip`() {
        assertRoundTrip<SystemPricingPlansResponse>(getFile("eziotrondheim-system_pricing_plans.json"))
        assertRoundTrip<SystemPricingPlansResponse>(getFile("basimbysykkel-system_pricing_plans.json"))
        assertRoundTrip<SystemPricingPlansResponse>(getFile("evietrondheim-system_pricing_plans.json"))
    }

    @Test
    fun `system regions round-trip`() = assertRoundTrip<SystemRegionsResponse>(getFile("evietrondheim-system_regions.json"))

    @Test
    fun `vehicle types round-trip`() {
        assertRoundTrip<VehicleTypesResponse>(getFile("eziotrondheim-vehicle_types.json"))
        assertRoundTrip<VehicleTypesResponse>(getFile("basimbysykkel-vehicle_types.json"))
        assertRoundTrip<VehicleTypesResponse>(getFile("evietrondheim-vehicle_types.json"))
    }

    private fun getFile(fileName: String): String =
        this::class.java.getResource("/gbfs/$fileName")?.readText() ?: throw FileNotFoundException()
}
