package com.halil.ozel.exoplayermp4sample

import org.junit.Assert.assertEquals
import org.junit.Test

class FormatsTest {
    @Test
    fun `durations show hours only when there are any`() {
        assertEquals("0:00", formatDuration(999))
        assertEquals("0:52", formatDuration(52_209))
        assertEquals("12:05", formatDuration(725_000))
        assertEquals("1:00:00", formatDuration(3_600_000))
    }

    @Test
    fun `speeds have no needless decimals`() {
        assertEquals(listOf("0.5x", "1x", "2x"), listOf(0.5f, 1f, 2f).map(::formatSpeed))
    }
}
