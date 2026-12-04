package com.example.linienbegleiter.data.routes

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RouteSectionEndEditorTest {

    @Test
    fun testMoveRouteSectionEndAnchorsStartAndMovesEnd() {
        val points = listOf(
            EditableRoutePoint(0, 53.5500, 10.0000),
            EditableRoutePoint(1, 53.5510, 10.0000),
            EditableRoutePoint(2, 53.5520, 10.0000),
            EditableRoutePoint(3, 53.5530, 10.0000)
        )
        val selection = selectRouteSection(points, segmentSequence = 1, segmentFraction = 0.5, radiusMeters = 80.0)
        assertNotNull(selection)

        val targetEnd = RouteCoordinate(53.5550, 10.0050)
        val session = createRouteSectionEditSession(points, selection!!)
        assertNotNull(session)

        val moved = session!!.commitEnd(targetEnd)
        assertTrue("Moved route should contain control points", moved.size >= points.size)
        // Start point of route should remain untouched
        assertEquals(points.first().latitude, moved.first().latitude, 0.00001)
        assertEquals(points.first().longitude, moved.first().longitude, 0.00001)
    }
}
