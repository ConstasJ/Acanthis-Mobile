package io.acanthis.app.core.platform

import kotlin.test.Test
import kotlin.test.assertEquals

class DeviceKindTest {
    @Test
    fun normalizeRecognizesKnownDeviceKinds() {
        assertEquals(DeviceKind.DESKTOP, DeviceKind.normalize("desktop"))
        assertEquals(DeviceKind.MOBILE, DeviceKind.normalize("mobile"))
        assertEquals(DeviceKind.EREADER, DeviceKind.normalize("ereader"))
        assertEquals(DeviceKind.EREADER, DeviceKind.normalize("  EREADER  "))
        assertEquals(DeviceKind.UNKNOWN, DeviceKind.normalize("unknown"))
        assertEquals(DeviceKind.UNKNOWN, DeviceKind.normalize(null))
        assertEquals(DeviceKind.UNKNOWN, DeviceKind.normalize("tablet"))
    }

    @Test
    fun resolveDisplayKindPrefersExplicitKind() {
        assertEquals(DeviceKind.EREADER, DeviceKind.resolveDisplayKind("ereader", "Desktop PC"))
        assertEquals(DeviceKind.DESKTOP, DeviceKind.resolveDisplayKind("desktop", "Kindle Oasis 1"))
        assertEquals(DeviceKind.MOBILE, DeviceKind.resolveDisplayKind("mobile", "Kindle Paperwhite"))
    }

    @Test
    fun resolveDisplayKindFallsBackToEreaderLabels() {
        assertEquals(DeviceKind.EREADER, DeviceKind.resolveDisplayKind("unknown", "Kindle Oasis 1"))
        assertEquals(DeviceKind.EREADER, DeviceKind.resolveDisplayKind(null, "Kindle Paperwhite"))
        assertEquals(DeviceKind.EREADER, DeviceKind.resolveDisplayKind("unknown", "koreader-ko1"))
        assertEquals(DeviceKind.EREADER, DeviceKind.resolveDisplayKind("unknown", "Kobo Clara 2E"))
        assertEquals(DeviceKind.EREADER, DeviceKind.resolveDisplayKind("unknown", "BOOX Palma"))
        assertEquals(DeviceKind.EREADER, DeviceKind.resolveDisplayKind("unknown", "My EReader Device"))
        assertEquals(DeviceKind.EREADER, DeviceKind.resolveDisplayKind("unknown", "My e-reader"))
        assertEquals(DeviceKind.EREADER, DeviceKind.resolveDisplayKind("unknown", "文石电纸书"))
    }

    @Test
    fun resolveDisplayKindFallsBackToDesktopAndMobileLabels() {
        assertEquals(DeviceKind.DESKTOP, DeviceKind.resolveDisplayKind("unknown", "Windows 11 PC"))
        assertEquals(DeviceKind.MOBILE, DeviceKind.resolveDisplayKind("unknown", "iPhone 16 Pro"))
        assertEquals(DeviceKind.MOBILE, DeviceKind.resolveDisplayKind("unknown", "Unrecognized Device"))
        assertEquals(DeviceKind.MOBILE, DeviceKind.resolveDisplayKind(null, null))
    }
}
