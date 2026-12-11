package no.entur.shared.mobility.to.ref.gbfs2.dto

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty

data class FreeBikeStatusData(
    @JsonProperty("bikes") val bikes: List<FreeBike>,
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class FreeBike(
    @JsonProperty("bike_id") val bikeId: String,
    @JsonProperty("lat") val lat: Double,
    @JsonProperty("lon") val lon: Double,
    @JsonProperty("is_reserved") val isReserved: Boolean,
    @JsonProperty("is_disabled") val isDisabled: Boolean,
    @JsonProperty("rental_uris") val rentalUris: RentalUris? = null,
    @JsonProperty("vehicle_type_id") val vehicleTypeId: String? = null,
    @JsonProperty("station_id") val stationId: String? = null,
    @JsonProperty("last_reported") val lastReported: Long? = null,
    @JsonProperty("current_range_meters") val currentRangeMeters: Double? = null,
    @JsonProperty("current_fuel_percent") val currentFuelPercent: Double? = null,
    @JsonProperty("pricing_plan_id") val pricingPlanId: String? = null,
)
