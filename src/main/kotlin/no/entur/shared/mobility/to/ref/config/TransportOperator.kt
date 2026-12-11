package no.entur.shared.mobility.to.ref.config

import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import kotlin.math.ceil
import kotlin.math.roundToInt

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

private val vehicleCodeByOperator =
    mapOf(
        TransportOperator.BASIM_BIKE to "BA1234",
        TransportOperator.EVIE_SCOOTERS_NO_DEPOSIT to "EV1234",
        TransportOperator.EZIO_SCOOTERS_OPERATOR_DEPOSIT_HIGHER_THAN_TOTAL_PRICE to "EZ1234",
    )

private fun readGbfs(
    fileName: String,
    path: String,
): List<JsonNode> = jacksonObjectMapper().readTree(OperatorVehicle::class.java.getResource("/gbfs/$fileName.json")!!.readText()).at(path).toList()

// Maps each operator to its vehicle from GBFS data
val vehicleByOperator: Map<String, OperatorVehicle> =
    readGbfs("gbfs", "/systems").associate { system ->
        val systemId = system["id"].asText()
        val vehicle = readGbfs("$systemId-free_bike_status", "/data/bikes").single()
        val vehicleTypeId = vehicle["vehicle_type_id"].asText()
        val vehicleType = readGbfs("$systemId-vehicle_types", "/data/vehicle_types").single { it["vehicle_type_id"].asText() == vehicleTypeId }
        val operator = operators.single { it.substringBefore(":") == vehicle["bike_id"].asText().substringBefore(":") }
        val plan = readGbfs("$systemId-system_pricing_plans", "/data/plans").single()
        operator to
            OperatorVehicle(
                id = vehicle["bike_id"].asText(),
                vehicleTypeId = vehicleTypeId,
                formFactor = vehicleType["form_factor"].asText(),
                stationId = vehicle["station_id"]?.asText(),
                maxRangeMeters = vehicleType["max_range_meters"]?.asInt(),
                isDisabled = vehicle["is_disabled"].asBoolean(),
                stateOfCharge = vehicle["current_fuel_percent"]?.let { (it.asDouble() * 100).roundToInt() },
                lat = vehicle["lat"].asDouble().toFloat(),
                lng = vehicle["lon"].asDouble().toFloat(),
                vehicleCode = vehicleCodeByOperator.getValue(operator),
                price = plan["price"].asDouble().toFloat(),
                perMinPricing =
                    plan["per_min_pricing"].map {
                        PricingSegment(
                            start = it["start"].asInt(),
                            end = it["end"]?.asInt(),
                            interval = it["interval"].asInt(),
                            rate = it["rate"].asDouble().toFloat(),
                        )
                    },
            )
    }
