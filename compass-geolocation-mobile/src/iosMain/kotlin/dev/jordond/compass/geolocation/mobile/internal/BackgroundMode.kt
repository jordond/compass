package dev.jordond.compass.geolocation.mobile.internal

import platform.Foundation.NSBundle

private const val BACKGROUND_MODES_KEY = "UIBackgroundModes"
private const val LOCATION_BACKGROUND_MODE = "location"

/**
 * Whether the app declares the `location` background mode in its `Info.plist`.
 */
internal fun declaresLocationBackgroundMode(): Boolean =
    includesLocationBackgroundMode(
        NSBundle.mainBundle.objectForInfoDictionaryKey(BACKGROUND_MODES_KEY),
    )

/**
 * Whether [backgroundModes], the raw `UIBackgroundModes` value, includes `location`.
 */
internal fun includesLocationBackgroundMode(backgroundModes: Any?): Boolean =
    (backgroundModes as? List<*>)?.contains(LOCATION_BACKGROUND_MODE) == true
