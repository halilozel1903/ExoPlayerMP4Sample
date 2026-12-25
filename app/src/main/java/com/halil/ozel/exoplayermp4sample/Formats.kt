package com.halil.ozel.exoplayermp4sample

import java.util.Locale

/** 52 seconds are 0:52, and an hour is 1:00:00. */
fun formatDuration(milliseconds: Long): String {
    val seconds = milliseconds / 1000
    val (hours, minutes) = seconds / 3600 to seconds / 60 % 60
    return if (hours > 0) {
        "%d:%02d:%02d".format(Locale.US, hours, minutes, seconds % 60)
    } else {
        "%d:%02d".format(Locale.US, minutes, seconds % 60)
    }
}

/** 1.0 is shown as 1x, and 1.5 as 1.5x. */
fun formatSpeed(speed: Float): String = speed.toString().removeSuffix(".0") + "x"
