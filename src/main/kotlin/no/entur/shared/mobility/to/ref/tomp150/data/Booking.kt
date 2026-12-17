package no.entur.shared.mobility.to.ref.tomp150.data

import no.entur.shared.mobility.to.ref.config.OperatorVehicle
import no.entur.shared.mobility.to.ref.tomp150.dto.Booking
import no.entur.shared.mobility.to.ref.tomp150.dto.BookingState
import no.entur.shared.mobility.to.ref.tomp150.dto.Coordinates
import no.entur.shared.mobility.to.ref.tomp150.dto.Customer
import no.entur.shared.mobility.to.ref.tomp150.dto.Fare
import no.entur.shared.mobility.to.ref.tomp150.dto.FarePart
import no.entur.shared.mobility.to.ref.tomp150.dto.Place
import java.time.OffsetDateTime
import java.util.UUID

val booking
    get() =
        Booking(
            id = UUID.randomUUID().toString(),
            customer = Customer(id = "A0-123456"),
            state = BookingState.CONFIRMED,
            legs = listOf(leg),
            pricing = finalFare(),
            departureTime = OffsetDateTime.now(),
            arrivalTime = OffsetDateTime.now().plusMinutes(12),
            actualDepartureTime = OffsetDateTime.now(),
            actualArrivalTime = OffsetDateTime.now().plusMinutes(12),
        )

val bookingWithoutDeposit
    get() =
        Booking(
            id = UUID.randomUUID().toString(),
            customer = Customer(id = "A0-123456"),
            state = BookingState.CONFIRMED,
            legs = listOf(legWithoutDeposit),
            pricing = finalFare(),
            departureTime = OffsetDateTime.now(),
            arrivalTime = OffsetDateTime.now().plusMinutes(12),
            actualDepartureTime = OffsetDateTime.now(),
            actualArrivalTime = OffsetDateTime.now().plusMinutes(12),
        )

val bookingHigherDepositAmountThanTotalAmount
    get() =
        Booking(
            id = UUID.randomUUID().toString(),
            customer = Customer(id = "A0-123456"),
            state = BookingState.CONFIRMED,
            legs = listOf(legWithHighDepositAmount),
            pricing = finalFare(),
            departureTime = OffsetDateTime.now(),
            arrivalTime = OffsetDateTime.now().plusMinutes(12),
            actualDepartureTime = OffsetDateTime.now(),
            actualArrivalTime = OffsetDateTime.now().plusMinutes(12),
        )

val place
    get() =
        Place(
            coordinates =
                Coordinates(
                    lng = 6.169639F,
                    lat = 52.25327F,
                ),
            extraInfo =
                mapOf(
                    "stationSlotName" to "42",
                ),
        )

// GBFS prices already include VAT (is_taxable=false: nothing is added on top); TOMP states the 25 % VAT explicitly.
fun OperatorVehicle.toFare(): Fare =
    Fare(
        estimated = false,
        parts =
            listOf(
                FarePart(
                    amount = price,
                    amountExVat = price * 0.8F,
                    currencyCode = "NOK",
                    vatRate = 25.00F,
                    vatCountryCode = "NO",
                    type = FarePart.Type.FIXED,
                ),
            ) +
                perMinPricing.map {
                    FarePart(
                        amount = it.rate,
                        amountExVat = it.rate * 0.8F,
                        currencyCode = "NOK",
                        vatRate = 25.00F,
                        vatCountryCode = "NO",
                        type = FarePart.Type.FLEX,
                        unitType = FarePart.UnitType.MINUTE,
                        units = it.interval.toFloat(),
                        scaleFrom = it.start.toFloat(),
                        scaleTo = it.end?.toFloat(),
                        scaleType = FarePart.ScaleType.MINUTE,
                    )
                },
    )

fun finalFare(amount: Float = 25.00F): Fare =
    Fare(
        estimated = false,
        parts =
            listOf(
                FarePart(
                    amount = amount,
                    amountExVat = amount * 0.8F,
                    currencyCode = "NOK",
                    vatRate = 25.00F,
                    vatCountryCode = "NO",
                    type = FarePart.Type.FIXED,
                ),
            ),
    )

fun finalFareWithFee(amount: Float = 25.00F): Fare =
    Fare(
        estimated = false,
        parts =
            listOf(
                FarePart(
                    amount = amount,
                    amountExVat = amount * 0.8F,
                    currencyCode = "NOK",
                    vatRate = 25.00F,
                    vatCountryCode = "NO",
                    type = FarePart.Type.FIXED,
                ),
                FarePart(
                    amount = 200.00F,
                    amountExVat = 200.00F * 0.8F,
                    currencyCode = "NOK",
                    name = "Parkeringsgebyr",
                    vatRate = 25.00F,
                    vatCountryCode = "NO",
                    type = FarePart.Type.FIXED,
                    propertyClass = FarePart.PropertyClass.ANCILLARY,
                ),
            ),
    )
