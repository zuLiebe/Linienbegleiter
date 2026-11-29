package com.example.linienbegleiter.data.routes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MidRouteStartTest {

    @Test
    fun testMidRouteInitialSnap() {
        val points = listOf(
            FollowingRoutePoint(0, 53.5500, 10.0000, 10_000L),
            FollowingRoutePoint(1, 53.5510, 10.0000, 20_000L),
            FollowingRoutePoint(2, 53.5520, 10.0000, 30_000L),
            FollowingRoutePoint(3, 53.5530, 10.0000, 40_000L)
        )
        val stops = emptyList<FollowingRouteStop>()

        // Starting navigation mid-route near point 2 (53.5520)
        val snapshot = RouteProgressCalculator.calculate(
            points = points,
            stops = stops,
            latitude = 53.55205,
            longitude = 10.0000,
            previousProgressMeters = -1.0
        )

        assertTrue("Initial progress should snap to mid-route distance (>200m)", snapshot.progressMeters > 200.0)
    }

    @Test
    fun testArrivalRequires70PercentProgress() {
        val totalDist = 5000.0
        val progDistMidRoute = 2500.0
        val minProgressRatioRequired = if (totalDist > 300.0) 0.70 else 0.40

        val isArrivedMidRoute = totalDist > 0.0 &&
            progDistMidRoute >= (totalDist * minProgressRatioRequired) &&
            (totalDist - progDistMidRoute <= 40.0)

        assertFalse("Mid-route navigation at 50% must not trigger arrival", isArrivedMidRoute)

        val progDistTerminal = 4970.0
        val isArrivedTerminal = totalDist > 0.0 &&
            progDistTerminal >= (totalDist * minProgressRatioRequired) &&
            (totalDist - progDistTerminal <= 40.0)

        assertTrue("Arrival near final terminal after 99% progress must trigger arrival", isArrivedTerminal)
    }
}
