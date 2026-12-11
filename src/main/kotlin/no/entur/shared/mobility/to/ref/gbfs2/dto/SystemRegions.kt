package no.entur.shared.mobility.to.ref.gbfs2.dto

import com.fasterxml.jackson.annotation.JsonProperty

data class SystemRegionsData(
    @JsonProperty("regions") val regions: List<Region>,
)

data class Region(
    @JsonProperty("region_id") val regionId: String,
    @JsonProperty("name") val name: String,
)
