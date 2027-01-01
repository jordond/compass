package dev.jordond.compass.geolocation

import dev.drewhamilton.poko.Poko
import dev.jordond.compass.Priority

/**
 * Represents a request for location updates.
 *
 * @param priority The priority of the request.
 * @param interval The interval at which to receive location updates, in milliseconds.
 * @param maximumAge The maximum age of a cached location that can be used before a new location is
 * requested, in milliseconds.
 * @param ignoreAvailableCheck Whether to ignore the availability of location services when
 * requesting a location. If `true`, the request will be made regardless of whether location
 * services are available, potentially resulting in an error if they are not.
 * @param enableBackgroundMode Whether tracking should keep delivering updates while the app is in
 * the background. Only affects tracking, and only on iOS, where the app must also declare
 * `location` under `UIBackgroundModes` in its `Info.plist` or tracking fails with an error. Ignored
 * on every other platform. On Android, track from a foreground service instead.
 */
@Poko
public class LocationRequest(
    public val priority: Priority = Priority.Balanced,
    public val interval: Long = 5000L,
    public val maximumAge: Long = 0L,
    public val ignoreAvailableCheck: Boolean = false,
    public val enableBackgroundMode: Boolean = false,
) {

    /**
     * The constructor as it was before [enableBackgroundMode] was added.
     *
     * Kept, defaults included, so that code compiled against it still links. Hidden so that new
     * code always resolves to the primary constructor.
     */
    @Deprecated("Kept for binary compatibility", level = DeprecationLevel.HIDDEN)
    public constructor(
        priority: Priority = Priority.Balanced,
        interval: Long = 5000L,
        maximumAge: Long = 0L,
        ignoreAvailableCheck: Boolean = false,
    ) : this(
        priority = priority,
        interval = interval,
        maximumAge = maximumAge,
        ignoreAvailableCheck = ignoreAvailableCheck,
        enableBackgroundMode = false,
    )
}
