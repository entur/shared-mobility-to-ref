package no.entur.shared.mobility.to.ref.gbfs2.dto

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty

data class VehicleTypesData(
    @JsonProperty("vehicle_types") val vehicleTypes: List<VehicleType>,
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class VehicleType(
    @JsonProperty("vehicle_type_id") val vehicleTypeId: String,
    @JsonProperty("form_factor") val formFactor: String,
    @JsonProperty("rider_capacity") val riderCapacity: Int? = null,
    @JsonProperty("propulsion_type") val propulsionType: String,
    @JsonProperty("max_range_meters") val maxRangeMeters: Double? = null,
    @JsonProperty("name") val name: String? = null,
    @JsonProperty("default_pricing_plan_id") val defaultPricingPlanId: String? = null,
    @JsonProperty("vehicle_image") val vehicleImage: String? = null,
    @JsonProperty("vehicle_assets") val vehicleAssets: VehicleAssets? = null,
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class VehicleAssets(
    @JsonProperty("icon_url") val iconUrl: String,
    @JsonProperty("icon_url_dark") val iconUrlDark: String? = null,
    @JsonProperty("icon_last_modified") val iconLastModified: String,
)
