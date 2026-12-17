package no.entur.shared.mobility.to.ref.gbfs2.controller

import io.kotest.matchers.shouldNotBe
import no.entur.shared.mobility.to.ref.Application
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest(classes = [Application::class], webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class GbfsControllerTest {

    @Autowired
    private lateinit var gbfsController: GbfsController

    @Test
    fun `gbfs returns valid json`() {
        val gbfs = gbfsController.gbfs()
        gbfs.systems shouldNotBe null
    }

    @Test
    fun `eziotrondheimFreeBikeStatus returns valid json`() {
        val jsonTree = gbfsController.eziotrondheimFreeBikeStatus()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `eziotrondheimGbfs returns valid json`() {
        val jsonTree = gbfsController.eziotrondheimGbfs()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `eziotrondheimGeofencingZones returns valid json`() {
        val jsonTree = gbfsController.eziotrondheimGeofencingZones()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `eziotrondheimStationInformation returns valid json`() {
        val jsonTree = gbfsController.eziotrondheimStationInformation()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `eziotrondheimSystemHours returns valid json`() {
        val jsonTree = gbfsController.eziotrondheimSystemHours()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `eziotrondheimSystemInformation returns valid json`() {
        val jsonTree = gbfsController.eziotrondheimSystemInformation()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `eziotrondheimSystemPricingPlans returns valid json`() {
        val jsonTree = gbfsController.eziotrondheimSystemPricingPlans()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `eziotrondheimVehicleTypes returns valid json`() {
        val jsonTree = gbfsController.eziotrondheimVehicleTypes()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `basimbysykkelGbfs returns valid json`() {
        val jsonTree = gbfsController.basimbysykkelGbfs()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `basimbysykkelStationInformation returns valid json`() {
        val jsonTree = gbfsController.basimbysykkelStationInformation()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `basimbysykkelStationStatus returns valid json`() {
        val jsonTree = gbfsController.basimbysykkelStationStatus()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `basimbysykkelSystemInformation returns valid json`() {
        val jsonTree = gbfsController.basimbysykkelSystemInformation()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `basimbysykkelSystemPricingPlans returns valid json`() {
        val jsonTree = gbfsController.basimbysykkelSystemPricingPlans()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `basimbysykkelVehicleTypes returns valid json`() {
        val jsonTree = gbfsController.basimbysykkelVehicleTypes()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `evietrondheimFreeBikeStatus returns valid json`() {
        val jsonTree = gbfsController.evietrondheimFreeBikeStatus()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `evietrondheimGbfs returns valid json`() {
        val jsonTree = gbfsController.evietrondheimGbfs()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `evietrondheimGeofencingZones returns valid json`() {
        val jsonTree = gbfsController.evietrondheimGeofencingZones()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `evietrondheimSystemAlerts returns valid json`() {
        val jsonTree = gbfsController.evietrondheimSystemAlerts()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `evietrondheimSystemInformation returns valid json`() {
        val jsonTree = gbfsController.evietrondheimSystemInformation()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `evietrondheimSystemPricingPlans returns valid json`() {
        val jsonTree = gbfsController.evietrondheimSystemPricingPlans()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `evietrondheimSystemRegions returns valid json`() {
        val jsonTree = gbfsController.evietrondheimSystemRegions()
        jsonTree.data shouldNotBe null
    }

    @Test
    fun `evietrondheimVehicleTypes returns valid json`() {
        val jsonTree = gbfsController.evietrondheimVehicleTypes()
        jsonTree.data shouldNotBe null
    }
}
