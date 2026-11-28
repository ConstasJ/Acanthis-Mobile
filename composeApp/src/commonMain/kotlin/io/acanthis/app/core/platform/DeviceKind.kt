package io.acanthis.app.core.platform

object DeviceKind {
    const val DESKTOP = "desktop"
    const val MOBILE = "mobile"
    const val EREADER = "ereader"
    const val UNKNOWN = "unknown"

    private val ereaderLabelRegex = Regex(
        pattern = """\b(kindle|kobo|koreader|boox|ereader|e-reader|oasis|paperwhite)\b|电纸书""",
        option = RegexOption.IGNORE_CASE,
    )
    private val desktopLabelRegex = Regex(
        pattern = """\b(desktop|windows|win32|win64|macos|mac os|macbook|imac|linux|ubuntu|fedora|arch|pc)\b""",
        option = RegexOption.IGNORE_CASE,
    )
    private val mobileLabelRegex = Regex(
        pattern = """\b(android|ios|iphone|ipad|ipod|mobile|phone|pixel|xiaomi|redmi|huawei|honor|oppo|vivo|oneplus|samsung|galaxy|meizu|realme|xperia)\b""",
        option = RegexOption.IGNORE_CASE,
    )

    fun normalize(raw: String?): String {
        return when (raw?.trim()?.lowercase()) {
            DESKTOP -> DESKTOP
            MOBILE -> MOBILE
            EREADER -> EREADER
            else -> UNKNOWN
        }
    }

    fun resolveDisplayKind(deviceKind: String?, deviceLabel: String? = null): String {
        val normalized = normalize(deviceKind)
        if (normalized == DESKTOP || normalized == MOBILE || normalized == EREADER) {
            return normalized
        }
        val label = deviceLabel?.trim().orEmpty()
        if (label.isNotEmpty()) {
            if (ereaderLabelRegex.containsMatchIn(label)) {
                return EREADER
            }
            if (desktopLabelRegex.containsMatchIn(label)) {
                return DESKTOP
            }
            if (mobileLabelRegex.containsMatchIn(label)) {
                return MOBILE
            }
        }
        return MOBILE
    }
}
