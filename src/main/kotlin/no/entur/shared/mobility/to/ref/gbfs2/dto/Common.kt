package no.entur.shared.mobility.to.ref.gbfs2.dto

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty

@JsonInclude(JsonInclude.Include.NON_NULL)
data class RentalUris(
    @JsonProperty("android") val android: String? = null,
    @JsonProperty("ios") val ios: String? = null,
    @JsonProperty("web") val web: String? = null,
)

data class MultiPolygon(
    @JsonProperty("type") val type: String = "MultiPolygon",
    @JsonProperty("coordinates") val coordinates: List<List<List<List<Double>>>>,
)

data class VehicleTypeAvailability(
    @JsonProperty("vehicle_type_id") val vehicleTypeId: String,
    @JsonProperty("count") val count: Int,
)
