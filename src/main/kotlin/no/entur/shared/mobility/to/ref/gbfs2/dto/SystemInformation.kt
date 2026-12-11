package no.entur.shared.mobility.to.ref.gbfs2.dto

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty

@JsonInclude(JsonInclude.Include.NON_NULL)
data class SystemInformationData(
    @JsonProperty("system_id") val systemId: String,
    @JsonProperty("language") val language: String,
    @JsonProperty("name") val name: String,
    @JsonProperty("short_name") val shortName: String? = null,
    @JsonProperty("operator") val operator: String? = null,
    @JsonProperty("url") val url: String? = null,
    @JsonProperty("email") val email: String? = null,
    @JsonProperty("feed_contact_email") val feedContactEmail: String? = null,
    @JsonProperty("timezone") val timezone: String,
    @JsonProperty("rental_apps") val rentalApps: RentalApps? = null,
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class RentalApps(
    @JsonProperty("android") val android: RentalApp? = null,
    @JsonProperty("ios") val ios: RentalApp? = null,
)

data class RentalApp(
    @JsonProperty("store_uri") val storeUri: String,
    @JsonProperty("discovery_uri") val discoveryUri: String,
)
