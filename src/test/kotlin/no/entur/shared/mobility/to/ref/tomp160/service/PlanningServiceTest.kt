package no.entur.shared.mobility.to.ref.tomp160.service

import io.kotest.matchers.shouldBe
import io.mockk.mockk
import io.mockk.verify
import no.entur.shared.mobility.to.ref.config.TransportOperator.BASIM_BIKE
import no.entur.shared.mobility.to.ref.config.TransportOperator.EVIE_SCOOTERS_NO_DEPOSIT
import no.entur.shared.mobility.to.ref.config.TransportOperator.EZIO_SCOOTERS_OPERATOR_DEPOSIT_HIGHER_THAN_TOTAL_PRICE
import no.entur.shared.mobility.to.ref.config.bikeOperators
import no.entur.shared.mobility.to.ref.config.operators
import no.entur.shared.mobility.to.ref.tomp160.dto.Coordinates
import no.entur.shared.mobility.to.ref.tomp160.dto.Customer
import no.entur.shared.mobility.to.ref.tomp160.dto.FarePart
import no.entur.shared.mobility.to.ref.tomp160.dto.OneStopBookingRequest
import no.entur.shared.mobility.to.ref.tomp160.dto.Place
import no.entur.shared.mobility.to.ref.tomp160.dto.PlanningRequest
import org.junit.jupiter.api.Test

class PlanningServiceTest {
    private val eventScheduler160: EventScheduler160 = mockk(relaxed = true)
    private val planningService = PlanningService(eventScheduler160)

    @Test
    fun `bookingsOneStopPost should call eventScheduler if the call comes from a bike operator`() {
        val booking =
            planningService.bookingsOneStopPost(
                "",
                "",
                "",
                "",
                BASIM_BIKE,
                OneStopBookingRequest(
                    customer = Customer(),
                    from = Place(coordinates = Coordinates(0.0F, 0.0F)),
                    useAssets = listOf("asset"),
                ),
            )

        verify(exactly = 1) {
            eventScheduler160.addTakeBikeMessage(
                bookingId = any(),
                legId = booking.legs!!.single().id!!,
                operatorId = BASIM_BIKE,
            )
        }
    }

    @Test
    fun `bookingsOneStopPost should not call eventScheduler if the call doesn't come from a bike operator`() {
        operators
            .filter { it !in bikeOperators }
            .forEach { operator ->
                planningService.bookingsOneStopPost(
                    "",
                    "",
                    "",
                    "",
                    operator,
                    OneStopBookingRequest(
                        customer = Customer(),
                        from = Place(coordinates = Coordinates(0.0F, 0.0F)),
                        useAssets = listOf("asset"),
                    ),
                )
            }

        verify(exactly = 0) {
            eventScheduler160.addTakeBikeMessage(
                bookingId = any(),
                legId = any(),
                operatorId = any(),
            )
        }
    }

    @Test
    fun `planningOffersPost returns the GBFS vehicle for any scanned vehicleCode`() {
        val planning =
            planningService.planningOffersPost(
                "",
                "",
                "",
                "",
                EVIE_SCOOTERS_NO_DEPOSIT,
                PlanningRequest(
                    from = Place(coordinates = Coordinates(0.0F, 0.0F), extraInfo = mapOf("vehicleCode" to "ANY-CODE")),
                ),
            )

        val leg = planning.options.single().legs!!.single()
        leg.asset!!.id shouldBe "YEV:Vehicle:ec9cacb5-8c42-40b6-84ce-af324733191d"
        leg.asset!!.isDisabled shouldBe false
        leg.asset!!.overriddenProperties!!.meta shouldBe mapOf("vehicleCode" to "EV1234")
        leg.from.extraInfo shouldBe null
    }

    @Test
    fun `planningOffersPost without vehicleCode returns the vehicle with tiered GBFS pricing`() {
        val planning =
            planningService.planningOffersPost("", "", "", "", BASIM_BIKE, PlanningRequest(from = Place(coordinates = Coordinates(0.0F, 0.0F))))

        val leg = planning.options.single().legs!!.single()
        // GBFS: 19 NOK, free for the first 30 minutes, then 15 NOK per 15 minutes
        val (fixed, free, paid) = leg.pricing!!.parts
        fixed.type shouldBe FarePart.Type.FIXED
        fixed.amount shouldBe 19F
        listOf(free.amount, free.units, free.scaleFrom, free.scaleTo) shouldBe listOf(0F, 30F, 0F, 30F)
        listOf(paid.amount, paid.units, paid.scaleFrom, paid.scaleTo) shouldBe listOf(15F, 15F, 30F, null)
    }

    @Test
    fun `bookingsIdGet final price follows the GBFS tariff for a 12-minute trip`() {
        fun finalParts(operator: String) = BookingsService().bookingsIdGet("", "", "", "", "booking-1", operator).pricing!!.parts.map { it.amount }

        finalParts(BASIM_BIKE) shouldBe listOf(19F) // 19 start, first 30 minutes free
        finalParts(EVIE_SCOOTERS_NO_DEPOSIT) shouldBe listOf(40F, 200F) // 10 + 12 x 2.5, plus parking fee
        finalParts(EZIO_SCOOTERS_OPERATOR_DEPOSIT_HIGHER_THAN_TOTAL_PRICE) shouldBe listOf(37.5F) // 10 + 11 x 2.5, rate from minute 1
    }
}
