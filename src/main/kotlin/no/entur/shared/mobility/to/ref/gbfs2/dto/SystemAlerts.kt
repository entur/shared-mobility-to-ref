package no.entur.shared.mobility.to.ref.gbfs2.dto

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty

data class SystemAlertsData(
    @JsonProperty("alerts") val alerts: List<SystemAlert>,
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class SystemAlert(
    @JsonProperty("alert_id") val alertId: String,
    @JsonProperty("type") val type: String,
    @JsonProperty("times") val times: List<AlertTime>? = null,
    @JsonProperty("station_ids") val stationIds: List<String>? = null,
    @JsonProperty("region_ids") val regionIds: List<String>? = null,
    @JsonProperty("url") val url: String? = null,
    @JsonProperty("summary") val summary: String,
    @JsonProperty("description") val description: String? = null,
    @JsonProperty("last_updated") val lastUpdated: Long? = null,
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class AlertTime(
    @JsonProperty("start") val start: Long,
    @JsonProperty("end") val end: Long? = null,
)
