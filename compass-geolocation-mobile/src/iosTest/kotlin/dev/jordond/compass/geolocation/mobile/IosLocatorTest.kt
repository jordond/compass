package dev.jordond.compass.geolocation.mobile

import dev.jordond.compass.Priority
import dev.jordond.compass.geolocation.LocationRequest
import dev.jordond.compass.geolocation.exception.GeolocationException
import dev.jordond.compass.geolocation.mobile.internal.LocationManagerDelegate
import dev.jordond.compass.permissions.LocationAccuracy
import dev.jordond.compass.permissions.LocationPermissionController
import dev.jordond.compass.permissions.PermissionState
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse

class IosLocatorTest {

    // The test binary has no Info.plist, so it stands in for an app missing the declaration.
    @Test
    fun backgroundTrackingWithoutTheDeclarationFailsInsteadOfCrashing() = runTest {
        val delegate = LocationManagerDelegate()
        val locator = IosLocator(GrantedPermissionController, delegate)

        val error = assertFailsWith<GeolocationException> {
            locator.track(LocationRequest(enableBackgroundMode = true))
        }

        assertContains(error.message.orEmpty(), "UIBackgroundModes")
        assertFalse(delegate.isTracking)
    }

    private object GrantedPermissionController : LocationPermissionController {
        override fun hasPermission(): Boolean = true
        override fun grantedAccuracy(): LocationAccuracy = LocationAccuracy.Full
        override suspend fun requirePermissionFor(priority: Priority): PermissionState =
            PermissionState.Granted
    }
}
