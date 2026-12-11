package no.entur.shared.mobility.to.ref.tomp160.service

import no.entur.shared.mobility.to.ref.config.TransportOperator.EVIE_SCOOTERS_NO_DEPOSIT
import no.entur.shared.mobility.to.ref.config.TransportOperator.EZIO_SCOOTERS_OPERATOR_DEPOSIT_HIGHER_THAN_TOTAL_PRICE
import no.entur.shared.mobility.to.ref.config.bikeOperators
import no.entur.shared.mobility.to.ref.config.vehicleByOperator
import no.entur.shared.mobility.to.ref.tomp160.data.booking
import no.entur.shared.mobility.to.ref.tomp160.data.bookingHigherDepositAmountThanTotalAmount
import no.entur.shared.mobility.to.ref.tomp160.data.bookingWithoutDeposit
import no.entur.shared.mobility.to.ref.tomp160.data.finalFare
import no.entur.shared.mobility.to.ref.tomp160.data.leg
import no.entur.shared.mobility.to.ref.tomp160.data.legIdOf
import no.entur.shared.mobility.to.ref.tomp160.data.withVehicle
import no.entur.shared.mobility.to.ref.tomp160.dto.Booking
import no.entur.shared.mobility.to.ref.tomp160.dto.LegState
import no.entur.shared.mobility.to.ref.tomp160.dto.OneStopBookingRequest
import no.entur.shared.mobility.to.ref.tomp160.dto.Planning
import no.entur.shared.mobility.to.ref.tomp160.dto.PlanningRequest
import org.springframework.stereotype.Service
import java.time.OffsetDateTime

@Service("PlanningServiceTomp160")
class PlanningService(
    private val eventScheduler160: EventScheduler160,
) {
    fun planningOffersPost(
        acceptLanguage: String,
        api: String,
        apiVersion: String,
        maasId: String,
        addressedTo: String?,
        planningRequest: PlanningRequest?,
    ): Planning {
        val booking =
            when (addressedTo) {
                EVIE_SCOOTERS_NO_DEPOSIT -> bookingWithoutDeposit
                EZIO_SCOOTERS_OPERATOR_DEPOSIT_HIGHER_THAN_TOTAL_PRICE -> bookingHigherDepositAmountThanTotalAmount
                in bikeOperators -> booking

                else -> throw NotImplementedError()
            }

        val vehicle = vehicleByOperator.getValue(addressedTo!!)

        return Planning(
            validUntil = OffsetDateTime.now().plusMinutes(5),
            options = listOf(booking.copy(legs = booking.legs?.map { it.withVehicle(vehicle) })),
        )
    }

    fun bookingsOneStopPost(
        acceptLanguage: String,
        api: String,
        apiVersion: String,
        maasId: String,
        addressedTo: String?,
        oneStopBookingRequest: OneStopBookingRequest?,
    ): Booking {
        val booking =
            when (addressedTo) {
                EVIE_SCOOTERS_NO_DEPOSIT -> bookingWithoutDeposit
                EZIO_SCOOTERS_OPERATOR_DEPOSIT_HIGHER_THAN_TOTAL_PRICE -> bookingHigherDepositAmountThanTotalAmount
                in bikeOperators -> booking.copy(legs = listOf(leg.copy(state = LegState.NOT_STARTED)))
                else -> throw NotImplementedError()
            }

        val vehicle = vehicleByOperator.getValue(addressedTo!!)
        // Any requested asset (or station) books the operator's GBFS vehicle; the response always carries its real data.

        if (addressedTo in bikeOperators) {
            eventScheduler160.addTakeBikeMessage(booking.id!!, legIdOf(booking.id), addressedTo)
        }

        return booking.copy(
            customer = oneStopBookingRequest!!.customer,
            legs = booking.legs?.map { it.withVehicle(vehicle).copy(id = legIdOf(booking.id!!)) },
        )
    }
}
