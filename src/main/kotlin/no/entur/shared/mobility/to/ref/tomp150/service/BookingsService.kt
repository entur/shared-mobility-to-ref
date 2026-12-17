package no.entur.shared.mobility.to.ref.tomp150.service

import no.entur.shared.mobility.to.ref.config.TransportOperator.BASIM_BIKE
import no.entur.shared.mobility.to.ref.config.TransportOperator.EVIE_SCOOTERS_NO_DEPOSIT
import no.entur.shared.mobility.to.ref.config.TransportOperator.EZIO_SCOOTERS_OPERATOR_DEPOSIT_HIGHER_THAN_TOTAL_PRICE
import no.entur.shared.mobility.to.ref.config.priceFor
import no.entur.shared.mobility.to.ref.config.vehicleByOperator
import no.entur.shared.mobility.to.ref.tomp150.data.booking
import no.entur.shared.mobility.to.ref.tomp150.data.bookingHigherDepositAmountThanTotalAmount
import no.entur.shared.mobility.to.ref.tomp150.data.bookingWithoutDeposit
import no.entur.shared.mobility.to.ref.tomp150.data.finalFare
import no.entur.shared.mobility.to.ref.tomp150.data.finalFareWithFee
import no.entur.shared.mobility.to.ref.tomp150.data.legIdOf
import no.entur.shared.mobility.to.ref.tomp150.data.withVehicle
import no.entur.shared.mobility.to.ref.tomp150.dto.Booking
import org.springframework.stereotype.Service

@Service("BookingsServiceTomp150")
class BookingsService {
    fun bookingsIdGet(
        acceptLanguage: String,
        api: String,
        apiVersion: String,
        maasId: String,
        id: String,
        addressedTo: String?,
    ): Booking {
        val booking: Booking =
            when (addressedTo) {
                EVIE_SCOOTERS_NO_DEPOSIT -> bookingWithoutDeposit
                EZIO_SCOOTERS_OPERATOR_DEPOSIT_HIGHER_THAN_TOTAL_PRICE -> bookingHigherDepositAmountThanTotalAmount
                BASIM_BIKE -> booking
                else -> throw NotImplementedError()
            }
        val vehicle = vehicleByOperator.getValue(addressedTo!!)
        val tripPrice = vehicle.priceFor(minutes = 12)
        return booking.copy(
            id = id,
            pricing = if (addressedTo == EVIE_SCOOTERS_NO_DEPOSIT) finalFareWithFee(tripPrice) else finalFare(tripPrice),
            legs = booking.legs?.map { it.withVehicle(vehicle).copy(id = legIdOf(id)) },
        )
    }
}
