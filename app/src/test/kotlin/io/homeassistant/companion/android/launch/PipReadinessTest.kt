package io.homeassistant.companion.android.launch

import android.util.Rational
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class PipReadinessTest {

    @Test
    fun `Given no custom view and no player when computing readiness then null`() {
        assertNull(PipReadiness.from(customViewShown = false, exoState = null))
    }

    @Test
    fun `Given a custom view wrapping a WebRTC video when computing readiness then ready with 16 9`() {
        assertEquals(Rational(16, 9), PipReadiness.from(customViewShown = true, exoState = null)?.aspectRatio)
    }
}
