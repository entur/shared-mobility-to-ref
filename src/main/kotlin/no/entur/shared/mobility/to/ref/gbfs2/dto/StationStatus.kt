package no.entur.shared.mobility.to.ref.gbfs2.dto

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty

data class StationStatusData(
    @JsonProperty("stations") val stations: List<StationStatus>,
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class StationStatus(
    @JsonProperty("station_id") val stationId: String,
    @JsonProperty("num_bikes_available") val numBikesAvailable: Int,
    @JsonProperty("vehicle_types_available") val vehicleTypesAvailable: List<VehicleTypeAvailability>? = null,
    @JsonProperty("num_docks_available") val numDocksAvailable: Int? = null,
    @JsonProperty("is_installed") val isInstalled: Boolean,
    @JsonProperty("is_renting") val isRenting: Boolean,
    @JsonProperty("is_returning") val isReturning: Boolean,
    @JsonProperty("last_reported") val lastReported: Long,
)
