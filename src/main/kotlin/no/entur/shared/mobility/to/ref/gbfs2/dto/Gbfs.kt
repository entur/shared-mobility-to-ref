package no.entur.shared.mobility.to.ref.gbfs2.dto

import com.fasterxml.jackson.annotation.JsonProperty

// Root manifest listing every system (gbfs.json)
data class GbfsManifest(
    @JsonProperty("systems") val systems: List<GbfsSystem>,
)

data class GbfsSystem(
    @JsonProperty("id") val id: String,
    @JsonProperty("url") val url: String,
)

// Per-system discovery feed (gbfs), keyed by language in GbfsFeedsResponse.data
data class GbfsLanguageFeeds(
    @JsonProperty("feeds") val feeds: List<GbfsFeed>,
)

data class GbfsFeed(
    @JsonProperty("name") val name: String,
    @JsonProperty("url") val url: String,
)
