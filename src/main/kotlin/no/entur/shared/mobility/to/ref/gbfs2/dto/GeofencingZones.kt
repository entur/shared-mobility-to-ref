package no.entur.shared.mobility.to.ref.gbfs2.dto

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty

data class GeofencingZonesData(
    @JsonProperty("geofencing_zones") val geofencingZones: GeofencingZoneCollection,
)

data class GeofencingZoneCollection(
    @JsonProperty("type") val type: String = "FeatureCollection",
    @JsonProperty("features") val features: List<GeofencingZone>,
)

data class GeofencingZone(
    @JsonProperty("type") val type: String = "Feature",
    @JsonProperty("properties") val properties: GeofencingZoneProperties,
    @JsonProperty("geometry") val geometry: MultiPolygon,
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class GeofencingZoneProperties(
    @JsonProperty("name") val name: String? = null,
    @JsonProperty("rules") val rules: List<GeofencingZoneRule>? = null,
)

// The test data uses vehicle_type_id (an array), not GBFS 2.3's vehicle_type_ids
@JsonInclude(JsonInclude.Include.NON_NULL)
data class GeofencingZoneRule(
    @JsonProperty("vehicle_type_id") val vehicleTypeId: List<String>? = null,
    @JsonProperty("ride_allowed") val rideAllowed: Boolean,
    @JsonProperty("ride_through_allowed") val rideThroughAllowed: Boolean,
    @JsonProperty("maximum_speed_kph") val maximumSpeedKph: Int? = null,
    @JsonProperty("station_parking") val stationParking: Boolean? = null,
)
