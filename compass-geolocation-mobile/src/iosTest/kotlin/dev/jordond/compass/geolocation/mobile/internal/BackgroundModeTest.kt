package dev.jordond.compass.geolocation.mobile.internal

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class BackgroundModeTest {

    @Test
    fun locationAmongTheDeclaredModesIsFound() {
        assertTrue(includesLocationBackgroundMode(listOf("audio", "location")))
    }

    @Test
    fun otherModesDoNotCount() {
        assertFalse(includesLocationBackgroundMode(listOf("audio", "fetch")))
    }

    @Test
    fun missingOrMalformedValueDoesNotCount() {
        assertFalse(includesLocationBackgroundMode(null))
        assertFalse(includesLocationBackgroundMode("location"))
    }
}
