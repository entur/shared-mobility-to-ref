package no.entur.shared.mobility.to.ref.gbfs2.controller

import io.swagger.v3.oas.annotations.Hidden
import java.io.FileNotFoundException
import no.entur.shared.mobility.to.ref.gbfs2.dto.FreeBikeStatusResponse
import no.entur.shared.mobility.to.ref.gbfs2.dto.GbfsFeedsResponse
import no.entur.shared.mobility.to.ref.gbfs2.dto.GbfsManifest
import no.entur.shared.mobility.to.ref.gbfs2.dto.GeofencingZonesResponse
import no.entur.shared.mobility.to.ref.gbfs2.dto.StationInformationResponse
import no.entur.shared.mobility.to.ref.gbfs2.dto.StationStatusResponse
import no.entur.shared.mobility.to.ref.gbfs2.dto.SystemAlertsResponse
import no.entur.shared.mobility.to.ref.gbfs2.dto.SystemHoursResponse
import no.entur.shared.mobility.to.ref.gbfs2.dto.SystemInformationResponse
import no.entur.shared.mobility.to.ref.gbfs2.dto.SystemPricingPlansResponse
import no.entur.shared.mobility.to.ref.gbfs2.dto.SystemRegionsResponse
import no.entur.shared.mobility.to.ref.gbfs2.dto.VehicleTypesResponse
import org.springframework.beans.factory.annotation.Value
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import tools.jackson.databind.ObjectMapper
import tools.jackson.module.kotlin.readValue

@RestController
@RequestMapping("mobility/v2/gbfs")
class GbfsController(private val objectMapper: ObjectMapper) {
    @Value("\${baseUrl}")
    val baseUrl: String = "https://api.dev.entur.io/shared-mobility-to-ref/v1"

    @GetMapping(produces = ["application/json"])
    @Hidden
    fun gbfs(): GbfsManifest = getJson("gbfs.json")

    @GetMapping("/v2/eziotrondheim/free_bike_status", produces = ["application/json"])
    @Hidden
    fun eziotrondheimFreeBikeStatus(): FreeBikeStatusResponse = getJson("eziotrondheim-free_bike_status.json")

    @GetMapping("/v2/eziotrondheim/gbfs", produces = ["application/json"])
    @Hidden
    fun eziotrondheimGbfs(): GbfsFeedsResponse = getJson("eziotrondheim-gbfs.json")

    @GetMapping("/v2/eziotrondheim/geofencing_zones", produces = ["application/json"])
    @Hidden
    fun eziotrondheimGeofencingZones(): GeofencingZonesResponse = getJson("eziotrondheim-geofencing_zones.json")

    @GetMapping("/v2/eziotrondheim/station_information", produces = ["application/json"])
    @Hidden
    fun eziotrondheimStationInformation(): StationInformationResponse = getJson("eziotrondheim-station_information.json")

    @GetMapping("/v2/eziotrondheim/system_hours", produces = ["application/json"])
    @Hidden
    fun eziotrondheimSystemHours(): SystemHoursResponse = getJson("eziotrondheim-system_hours.json")

    @GetMapping("/v2/eziotrondheim/system_information", produces = ["application/json"])
    @Hidden
    fun eziotrondheimSystemInformation(): SystemInformationResponse = getJson("eziotrondheim-system_information.json")

    @GetMapping("/v2/eziotrondheim/system_pricing_plans", produces = ["application/json"])
    @Hidden
    fun eziotrondheimSystemPricingPlans(): SystemPricingPlansResponse = getJson("eziotrondheim-system_pricing_plans.json")

    @GetMapping("/v2/eziotrondheim/vehicle_types", produces = ["application/json"])
    @Hidden
    fun eziotrondheimVehicleTypes(): VehicleTypesResponse = getJson("eziotrondheim-vehicle_types.json")

    @GetMapping("/v2/basimbysykkel/gbfs", produces = ["application/json"])
    @Hidden
    fun basimbysykkelGbfs(): GbfsFeedsResponse = getJson("basimbysykkel-gbfs.json")

    @GetMapping("/v2/basimbysykkel/station_information", produces = ["application/json"])
    @Hidden
    fun basimbysykkelStationInformation(): StationInformationResponse = getJson("basimbysykkel-station_information.json")

    @GetMapping("/v2/basimbysykkel/station_status", produces = ["application/json"])
    @Hidden
    fun basimbysykkelStationStatus(): StationStatusResponse = getJson("basimbysykkel-station_status.json")

    @GetMapping("/v2/basimbysykkel/system_information", produces = ["application/json"])
    @Hidden
    fun basimbysykkelSystemInformation(): SystemInformationResponse = getJson("basimbysykkel-system_information.json")

    @GetMapping("/v2/basimbysykkel/system_pricing_plans", produces = ["application/json"])
    @Hidden
    fun basimbysykkelSystemPricingPlans(): SystemPricingPlansResponse = getJson("basimbysykkel-system_pricing_plans.json")

    @GetMapping("/v2/basimbysykkel/vehicle_types", produces = ["application/json"])
    @Hidden
    fun basimbysykkelVehicleTypes(): VehicleTypesResponse = getJson("basimbysykkel-vehicle_types.json")

    @GetMapping("/v2/basimbysykkel/free_bike_status", produces = ["application/json"])
    @Hidden
    fun basimbysykkelFreeBikeStatus(): FreeBikeStatusResponse = getJson("basimbysykkel-free_bike_status.json")

    @GetMapping("/v2/evietrondheim/free_bike_status", produces = ["application/json"])
    @Hidden
    fun evietrondheimFreeBikeStatus(): FreeBikeStatusResponse = getJson("evietrondheim-free_bike_status.json")

    @GetMapping("/v2/evietrondheim/gbfs", produces = ["application/json"])
    @Hidden
    fun evietrondheimGbfs(): GbfsFeedsResponse = getJson("evietrondheim-gbfs.json")

    @GetMapping("/v2/evietrondheim/geofencing_zones", produces = ["application/json"])
    @Hidden
    fun evietrondheimGeofencingZones(): GeofencingZonesResponse = getJson("evietrondheim-geofencing_zones.json")

    @GetMapping("/v2/evietrondheim/system_alerts", produces = ["application/json"])
    @Hidden
    fun evietrondheimSystemAlerts(): SystemAlertsResponse = getJson("evietrondheim-system_alerts.json")

    @GetMapping("/v2/evietrondheim/system_information", produces = ["application/json"])
    @Hidden
    fun evietrondheimSystemInformation(): SystemInformationResponse = getJson("evietrondheim-system_information.json")

    @GetMapping("/v2/evietrondheim/system_pricing_plans", produces = ["application/json"])
    @Hidden
    fun evietrondheimSystemPricingPlans(): SystemPricingPlansResponse = getJson("evietrondheim-system_pricing_plans.json")

    @GetMapping("/v2/evietrondheim/system_regions", produces = ["application/json"])
    @Hidden
    fun evietrondheimSystemRegions(): SystemRegionsResponse = getJson("evietrondheim-system_regions.json")

    @GetMapping("/v2/evietrondheim/vehicle_types", produces = ["application/json"])
    @Hidden
    fun evietrondheimVehicleTypes(): VehicleTypesResponse = getJson("evietrondheim-vehicle_types.json")

    private inline fun <reified T> getJson(fileName: String): T {
        return objectMapper.readValue(getFile(fileName))
    }

    private fun getFile(fileName: String): String =
        this::class.java.getResource("/gbfs/$fileName")?.readText()?.replace("BASE_URL", baseUrl) ?: throw FileNotFoundException()
}
