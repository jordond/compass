package dev.jordond.compass.geolocation.mobile.internal

import platform.Foundation.NSDate
import platform.Foundation.timeIntervalSince1970
import platform.posix.CLOCK_MONOTONIC_RAW
import platform.posix.clock_gettime_nsec_np

internal actual fun currentTimeMillis(): Long = (NSDate().timeIntervalSince1970 * 1000).toLong()

/**
 * Milliseconds elapsed since an arbitrary point, including time the device spent asleep.
 *
 * Unlike [currentTimeMillis] this only ever moves forward, which is what measuring elapsed time
 * needs: an NTP correction or a user changing the clock moves the wall clock backwards, and a
 * check written against it then stalls until real time has caught up again.
 *
 * Time asleep has to count because tracking can run in the background. `systemUptime` stops while
 * the device sleeps, which would make updates look closer together than they really were.
 */
internal fun monotonicMillis(): Long =
    (clock_gettime_nsec_np(CLOCK_MONOTONIC_RAW.toUInt()) / 1_000_000uL).toLong()
