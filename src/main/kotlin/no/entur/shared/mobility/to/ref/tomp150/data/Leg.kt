package no.entur.shared.mobility.to.ref.tomp150.data

import no.entur.shared.mobility.to.ref.config.OperatorVehicle
import no.entur.shared.mobility.to.ref.tomp150.dto.AssetClass
import no.entur.shared.mobility.to.ref.tomp150.dto.AssetProperties
import no.entur.shared.mobility.to.ref.tomp150.dto.Coordinates
import no.entur.shared.mobility.to.ref.tomp150.dto.Leg
import no.entur.shared.mobility.to.ref.tomp150.dto.LegState
import no.entur.shared.mobility.to.ref.tomp150.dto.Place
import java.time.OffsetDateTime
import java.util.UUID

val leg
    get() =
        Leg(
            id = UUID.randomUUID().toString(),
            from = place,
            departureTime = OffsetDateTime.now(),
            actualDepartureTime = OffsetDateTime.now(),
            assetType = assetType,
            asset = asset,
            conditions = conditions,
            state = LegState.IN_USE,
        )

val legWithoutDeposit
    get() =
        Leg(
            id = UUID.randomUUID().toString(),
            from = place,
            departureTime = OffsetDateTime.now(),
            actualDepartureTime = OffsetDateTime.now(),
            assetType = assetType,
            asset = asset,
            conditions = conditionsNoDeposit,
            state = LegState.IN_USE,
        )

val legWithHighDepositAmount
    get() =
        Leg(
            id = UUID.randomUUID().toString(),
            from = place,
            departureTime = OffsetDateTime.now(),
            actualDepartureTime = OffsetDateTime.now(),
            assetType = assetType,
            asset = asset,
            conditions = conditionsWithHighDepositAmount,
            state = LegState.IN_USE,
        )

// Stateless but stable: the same booking always gets the same leg id, distinct from the booking id.
fun legIdOf(bookingId: String): String = UUID.nameUUIDFromBytes("leg:$bookingId".toByteArray()).toString()

fun Leg.withVehicle(vehicle: OperatorVehicle): Leg {
    val coordinates = Coordinates(lng = vehicle.lng, lat = vehicle.lat)
    return copy(
        // stationSlotName only makes sense for docked vehicles
        from = from.copy(coordinates = coordinates, extraInfo = from.extraInfo.takeIf { vehicle.stationId != null }),
        asset =
            asset!!.copy(
                id = vehicle.id,
                licensePlate = null,
                stationId = vehicle.stationId,
                maxRange = vehicle.maxRangeMeters,
                stateOfCharge = vehicle.stateOfCharge,
                isDisabled = vehicle.isDisabled,
                overriddenProperties = AssetProperties(meta = mapOf("vehicleCode" to vehicle.vehicleCode), location = Place(coordinates = coordinates)),
            ),
        pricing = vehicle.toFare(),
        assetType =
            assetType?.copy(
                id = vehicle.vehicleTypeId,
                assetClass = if (vehicle.formFactor == "bicycle") AssetClass.BICYCLE else AssetClass.STEP,
                assets = null,
            ),
    )
}
