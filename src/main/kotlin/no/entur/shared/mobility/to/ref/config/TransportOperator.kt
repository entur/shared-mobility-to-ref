package no.entur.shared.mobility.to.ref.config

import kotlin.math.ceil
import kotlin.math.roundToInt
import no.entur.shared.mobility.to.ref.gbfs2.controller.GbfsController
import no.entur.shared.mobility.to.ref.gbfs2.dto.FreeBikeStatusResponse
import no.entur.shared.mobility.to.ref.gbfs2.dto.SystemPricingPlansResponse
import no.entur.shared.mobility.to.ref.gbfs2.dto.VehicleTypesResponse
import tools.jackson.module.kotlin.jacksonObjectMapper

object TransportOperator {
    const val BASIM_BIKE = "YBA:Operator:Basim"
    const val EVIE_SCOOTERS_NO_DEPOSIT = "YEV:Operator:Evie"
    const val EZIO_SCOOTERS_OPERATOR_DEPOSIT_HIGHER_THAN_TOTAL_PRICE = "YEZ:Operator:Ezio"
}

val operators =
    setOf(
        TransportOperator.BASIM_BIKE,
        TransportOperator.EVIE_SCOOTERS_NO_DEPOSIT,
        TransportOperator.EZIO_SCOOTERS_OPERATOR_DEPOSIT_HIGHER_THAN_TOTAL_PRICE,
    )

val bikeOperators =
    setOf(
        TransportOperator.BASIM_BIKE,
    )
val scooterOperators =
    setOf(
        TransportOperator.EVIE_SCOOTERS_NO_DEPOSIT,
        TransportOperator.EZIO_SCOOTERS_OPERATOR_DEPOSIT_HIGHER_THAN_TOTAL_PRICE,
    )

data class OperatorVehicle(
    val id: String,
    val vehicleTypeId: String,
    val formFactor: String,
    val stationId: String?,
    val maxRangeMeters: Int?,
    val stateOfCharge: Int?,
    val isDisabled: Boolean,
    val lat: Float,
    val lng: Float,
    val vehicleCode: String,
    val price: Float,
    val perMinPricing: List<PricingSegment>,
)

data class PricingSegment(
    val start: Int,
    val end: Int?,
    val interval: Int,
    val rate: Float,
)

// Calculates the final price for a trip from its pricing model and duration
fun OperatorVehicle.priceFor(minutes: Int): Float =
    price +
        perMinPricing
            .sumOf { segment ->
                val billed = minOf(minutes, segment.end ?: minutes) - segment.start
                if (billed <= 0) 0.0 else ceil(billed.toDouble() / segment.interval) * segment.rate
            }.toFloat()

private val gbfs = GbfsController(jacksonObjectMapper())

// Maps each operator to its vehicle from GBFS data
val vehicleByOperator: Map<String, OperatorVehicle> =
    mapOf(
        TransportOperator.BASIM_BIKE to
            buildOperatorVehicle(
                vehicleCode = "BA1234",
                bikes = gbfs.basimbysykkelFreeBikeStatus(),
                types = gbfs.basimbysykkelVehicleTypes(),
                plans = gbfs.basimbysykkelSystemPricingPlans(),
            ),
        TransportOperator.EVIE_SCOOTERS_NO_DEPOSIT to
            buildOperatorVehicle(
                vehicleCode = "EV1234",
                bikes = gbfs.evietrondheimFreeBikeStatus(),
                types = gbfs.evietrondheimVehicleTypes(),
                plans = gbfs.evietrondheimSystemPricingPlans(),
            ),
        TransportOperator.EZIO_SCOOTERS_OPERATOR_DEPOSIT_HIGHER_THAN_TOTAL_PRICE to
            buildOperatorVehicle(
                vehicleCode = "EZ1234",
                bikes = gbfs.eziotrondheimFreeBikeStatus(),
                types = gbfs.eziotrondheimVehicleTypes(),
                plans = gbfs.eziotrondheimSystemPricingPlans(),
            ),
    )

private fun buildOperatorVehicle(
    vehicleCode: String,
    bikes: FreeBikeStatusResponse,
    types: VehicleTypesResponse,
    plans: SystemPricingPlansResponse,
): OperatorVehicle {
    val vehicle = bikes.data.bikes.single()
    val vehicleType = types.data.vehicleTypes.single { it.vehicleTypeId == vehicle.vehicleTypeId }
    val plan = plans.data.plans.single()
    return OperatorVehicle(
        id = vehicle.bikeId,
        vehicleTypeId = vehicleType.vehicleTypeId,
        formFactor = vehicleType.formFactor,
        stationId = vehicle.stationId,
        maxRangeMeters = vehicleType.maxRangeMeters?.roundToInt(),
        isDisabled = vehicle.isDisabled,
        stateOfCharge = vehicle.currentFuelPercent?.let { (it * 100).roundToInt() },
        lat = vehicle.lat.toFloat(),
        lng = vehicle.lon.toFloat(),
        vehicleCode = vehicleCode,
        price = plan.price.toFloat(),
        perMinPricing =
            plan.perMinPricing.orEmpty().map {
                PricingSegment(start = it.start, end = it.end, interval = it.interval, rate = it.rate.toFloat())
            },
    )
}
