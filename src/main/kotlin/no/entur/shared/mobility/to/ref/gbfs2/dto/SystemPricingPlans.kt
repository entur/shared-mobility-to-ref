package no.entur.shared.mobility.to.ref.gbfs2.dto

import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty

data class SystemPricingPlansData(
    @JsonProperty("plans") val plans: List<PricingPlan>,
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class PricingPlan(
    @JsonProperty("plan_id") val planId: String,
    @JsonProperty("name") val name: String,
    @JsonProperty("currency") val currency: String,
    @JsonProperty("price") val price: Double,
    @JsonProperty("is_taxable") val isTaxable: Boolean,
    @JsonProperty("description") val description: String,
    @JsonProperty("per_min_pricing") val perMinPricing: List<PricingRate>? = null,
)

@JsonInclude(JsonInclude.Include.NON_NULL)
data class PricingRate(
    @JsonProperty("start") val start: Int,
    @JsonProperty("rate") val rate: Double,
    @JsonProperty("interval") val interval: Int,
    @JsonProperty("end") val end: Int? = null,
)
