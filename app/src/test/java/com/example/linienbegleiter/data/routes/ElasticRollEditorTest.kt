package com.example.linienbegleiter.data.routes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ElasticRollEditorTest {

    @Test
    fun testRollElasticRouteLineDeformsPointsWithinRadius() {
        val points = listOf(
            EditableRoutePoint(0, 53.5500, 10.0000),
            EditableRoutePoint(1, 53.5505, 10.0000),
            EditableRoutePoint(2, 53.5510, 10.0000),
            EditableRoutePoint(3, 53.5520, 10.0000)
        )
        val touch = RouteCoordinate(53.5505, 10.0000)
        val target = RouteCoordinate(53.5515, 10.0020)

        val rolled = rollElasticRouteLine(points, touch, target, radiusMeters = 200.0)

        assertEquals(points.size, rolled.size)
        // Endpoints remain anchored
        assertEquals(points.first().latitude, rolled.first().latitude, 0.00001)
        assertEquals(points.last().latitude, rolled.last().latitude, 0.00001)

        // Intermediate point 1 near touch center should be displaced towards target
        assertTrue("Point 1 latitude should be shifted towards target", rolled[1].latitude > points[1].latitude)
        assertTrue("Point 1 longitude should be shifted towards target", rolled[1].longitude > points[1].longitude)
    }
}
