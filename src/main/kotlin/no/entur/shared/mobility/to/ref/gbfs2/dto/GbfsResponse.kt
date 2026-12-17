package no.entur.shared.mobility.to.ref.gbfs2.dto

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty

// Common envelope for every GBFS 2.3 feed
@JsonInclude(JsonInclude.Include.NON_NULL)
data class GbfsResponse<T>(
    @JsonProperty("last_updated") val lastUpdated: Long,
    @JsonProperty("ttl") val ttl: Int,
    @JsonProperty("version") val version: String,
    @JsonProperty("data") val data: T,
)

typealias GbfsFeedsResponse = GbfsResponse<Map<String, GbfsLanguageFeeds>>
typealias FreeBikeStatusResponse = GbfsResponse<FreeBikeStatusData>
typealias GeofencingZonesResponse = GbfsResponse<GeofencingZonesData>
typealias StationInformationResponse = GbfsResponse<StationInformationData>
typealias StationStatusResponse = GbfsResponse<StationStatusData>
typealias SystemAlertsResponse = GbfsResponse<SystemAlertsData>
typealias SystemHoursResponse = GbfsResponse<SystemHoursData>
typealias SystemInformationResponse = GbfsResponse<SystemInformationData>
typealias SystemPricingPlansResponse = GbfsResponse<SystemPricingPlansData>
typealias SystemRegionsResponse = GbfsResponse<SystemRegionsData>
typealias VehicleTypesResponse = GbfsResponse<VehicleTypesData>
