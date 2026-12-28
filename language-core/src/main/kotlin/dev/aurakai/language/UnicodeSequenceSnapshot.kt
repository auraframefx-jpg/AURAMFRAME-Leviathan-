package dev.aurakai.language

import dev.aurakai.language.source.UnicodeSourceSnapshot
import dev.aurakai.language.source.UnicodeSourceUnitKind
import java.util.Collections

/**
 * Compatibility view of the canonical lossless Unicode source capture.
 *
 * The source-package snapshot owns the only UTF-16 scanner. This facade preserves the
 * language-core API used by the tokenizer, AST, and composition graph without maintaining
 * a second implementation of surrogate pairing or source offsets.
 *
 * Offsets remain UTF-16 code-unit offsets. No normalization, grapheme segmentation,
 * lexical recognition, geometric projection, semantic interpretation, or provenance
 * promotion occurs here.
 */
class UnicodeSequenceSnapshot private constructor(
    private val source: UnicodeSourceSnapshot
) {
    val rawText: String
        get() = source.rawText

    val utf16Length: Int
        get() = source.utf16Length

    /** Immutable compatibility units projected from the canonical source units. */
    val units: List<UnicodeCodePointUnit> = Collections.unmodifiableList(
        ArrayList(source.units.map { unit ->
            UnicodeCodePointUnit(
                codePoint = unit.rawValue,
                utf16Start = unit.utf16Start,
                utf16EndExclusive = unit.utf16EndExclusive,
                isWellFormed = unit.kind == UnicodeSourceUnitKind.UNICODE_SCALAR
            )
        })
    )

    val hasMalformedSurrogates: Boolean
        get() = !source.isWellFormedUnicode

    val codePoints: List<Int>
        get() = Collections.unmodifiableList(units.map { it.codePoint })

    companion object {
        /**
         * Captures through the canonical source snapshot implementation.
         * The original String is retained exactly, including isolated surrogate code units.
         */
        fun capture(rawText: String): UnicodeSequenceSnapshot =
            UnicodeSequenceSnapshot(UnicodeSourceSnapshot.capture(rawText))
    }
}

/**
 * Compatibility representation of one Unicode scalar or one preserved malformed surrogate.
 * The range is half-open [utf16Start, utf16EndExclusive).
 */
data class UnicodeCodePointUnit(
    val codePoint: Int,
    val utf16Start: Int,
    val utf16EndExclusive: Int,
    val isWellFormed: Boolean
) {
    init {
        require(utf16Start >= 0)
        require(utf16EndExclusive > utf16Start)
        require(codePoint in 0..0x10FFFF)
        require(
            if (isWellFormed) codePoint !in HIGH_SURROGATE_START..LOW_SURROGATE_END
            else codePoint in HIGH_SURROGATE_START..LOW_SURROGATE_END
        ) {
            "Well-formed units must be Unicode scalar values; malformed units must be preserved surrogate code units."
        }
        val expectedWidth = if (codePoint > 0xFFFF) 2 else 1
        require(utf16EndExclusive - utf16Start == expectedWidth) {
            "UTF-16 span width must match the preserved scalar or surrogate code unit."
        }
    }

    private companion object {
        const val HIGH_SURROGATE_START = 0xD800
        const val LOW_SURROGATE_END = 0xDFFF
    }
}
