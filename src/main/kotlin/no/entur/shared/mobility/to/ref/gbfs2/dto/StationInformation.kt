package no.entur.shared.mobility.to.ref.gbfs2.dto

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty

data class StationInformationData(
    @JsonProperty("stations") val stations: List<StationInformation>,
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class StationInformation(
    @JsonProperty("station_id") val stationId: String,
    @JsonProperty("name") val name: String,
    @JsonProperty("lat") val lat: Double,
    @JsonProperty("lon") val lon: Double,
    @JsonProperty("address") val address: String? = null,
    @JsonProperty("cross_street") val crossStreet: String? = null,
    @JsonProperty("vehicle_types_available") val vehicleTypesAvailable: List<VehicleTypeAvailability>? = null,
    @JsonProperty("num_bikes_available") val numBikesAvailable: Int? = null,
    @JsonProperty("is_virtual_station") val isVirtualStation: Boolean? = null,
    @JsonProperty("station_area") val stationArea: MultiPolygon? = null,
    @JsonProperty("capacity") val capacity: Int? = null,
    @JsonProperty("rental_uris") val rentalUris: RentalUris? = null,
    @JsonProperty("is_valet_station") val isValetStation: Boolean? = null,
)
