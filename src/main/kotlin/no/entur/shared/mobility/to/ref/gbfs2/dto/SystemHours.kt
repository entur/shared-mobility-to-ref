package no.entur.shared.mobility.to.ref.gbfs2.dto

import com.fasterxml.jackson.annotation.JsonProperty

data class SystemHoursData(
    @JsonProperty("rental_hours") val rentalHours: List<RentalHours>,
)

data class RentalHours(
    @JsonProperty("user_types") val userTypes: List<String>,
    @JsonProperty("days") val days: List<String>,
    @JsonProperty("start_time") val startTime: String,
    @JsonProperty("end_time") val endTime: String,
)
