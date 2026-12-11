package dev.aurakai.language.source

import dev.aurakai.language.UnicodeSequenceSnapshot
import java.util.ArrayList
import java.util.Collections

/** Classification of one source unit without changing its UTF-16 representation. */
enum class UnicodeSourceUnitKind {
    UNICODE_SCALAR,
    UNPAIRED_HIGH_SURROGATE,
    UNPAIRED_LOW_SURROGATE,
}

/** One ordered unit; offsets are UTF-16 code-unit offsets into rawText. */
data class UnicodeSourceUnit(
    val ordinal: Int,
    val rawValue: Int,
    val kind: UnicodeSourceUnitKind,
    val utf16Start: Int,
    val utf16EndExclusive: Int,
)

/**
 * Compatibility view over the canonical UnicodeSequenceSnapshot capture.
 * This adapter preserves the source-package vocabulary without maintaining a second UTF-16
 * scanner. It performs no normalization, lexical recognition, geometry, or interpretation.
 */
class UnicodeSourceSnapshot private constructor(
    private val sequence: UnicodeSequenceSnapshot,
) {
    val rawText: String get() = sequence.rawText
    val utf16Length: Int get() = sequence.utf16Length

    val units: List<UnicodeSourceUnit> = Collections.unmodifiableList(
        ArrayList(sequence.units.mapIndexed { index, unit ->
            val kind = when {
                unit.isWellFormed -> UnicodeSourceUnitKind.UNICODE_SCALAR
                unit.codePoint in HIGH_SURROGATE_START..HIGH_SURROGATE_END ->
                    UnicodeSourceUnitKind.UNPAIRED_HIGH_SURROGATE
                else -> UnicodeSourceUnitKind.UNPAIRED_LOW_SURROGATE
            }
            UnicodeSourceUnit(
                ordinal = index,
                rawValue = unit.codePoint,
                kind = kind,
                utf16Start = unit.utf16Start,
                utf16EndExclusive = unit.utf16EndExclusive,
            )
        }),
    )

    val isWellFormedUnicode: Boolean
        get() = !sequence.hasMalformedSurrogates

    /** Returns the exact canonical capture used to create this compatibility view. */
    fun toSequenceSnapshot(): UnicodeSequenceSnapshot = sequence

    companion object {
        fun capture(rawText: String): UnicodeSourceSnapshot =
            UnicodeSourceSnapshot(UnicodeSequenceSnapshot.capture(rawText))

        private const val HIGH_SURROGATE_START = 0xD800
        private const val HIGH_SURROGATE_END = 0xDBFF
    }
}
