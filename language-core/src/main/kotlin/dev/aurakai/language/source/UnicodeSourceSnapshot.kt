package dev.aurakai.language.source

import java.util.ArrayList
import java.util.Collections

/**
 * Classification of one source unit without changing or normalizing its UTF-16 representation.
 *
 * UNICODE_SCALAR contains a valid Unicode scalar value. The surrogate variants preserve an
 * unpaired UTF-16 code unit as malformed source data; their value is not a Unicode scalar.
 */
enum class UnicodeSourceUnitKind {
    UNICODE_SCALAR,
    UNPAIRED_HIGH_SURROGATE,
    UNPAIRED_LOW_SURROGATE,
}

/**
 * One ordered unit in an immutable source snapshot.
 *
 * Offsets are UTF-16 code-unit offsets into [UnicodeSourceSnapshot.rawText].
 * For a supplementary scalar, the range covers its two-code-unit surrogate pair.
 * For a malformed surrogate, the range covers exactly the original single code unit.
 */
data class UnicodeSourceUnit(
    val ordinal: Int,
    val rawValue: Int,
    val kind: UnicodeSourceUnitKind,
    val utf16Start: Int,
    val utf16EndExclusive: Int,
)

/**
 * Exact immutable capture of a Kotlin String before lexical recognition.
 *
 * This type performs no normalization, case folding, glyph recognition, semantic interpretation,
 * geometric projection, or provenance promotion. It records scalar values where valid and
 * explicitly classifies malformed surrogate code units without dropping or repairing them.
 *
 * UTF-16 offsets are used because Kotlin/JVM String indexing is defined in UTF-16 code units.
 * Grapheme clusters and canonical equivalence are intentionally outside this snapshot contract.
 */
class UnicodeSourceSnapshot private constructor(
    val rawText: String,
    units: List<UnicodeSourceUnit>,
) {
    val units: List<UnicodeSourceUnit> =
        Collections.unmodifiableList(ArrayList(units))

    val utf16Length: Int = rawText.length

    val isWellFormedUnicode: Boolean =
        this.units.all { it.kind == UnicodeSourceUnitKind.UNICODE_SCALAR }

    companion object {
        /**
         * Captures [rawText] exactly as supplied.
         *
         * A valid high/low surrogate pair becomes one scalar unit. An unpaired high or low
         * surrogate becomes its own malformed unit, retaining its original 16-bit value.
         */
        fun capture(rawText: String): UnicodeSourceSnapshot {
            val units = ArrayList<UnicodeSourceUnit>()
            var offset = 0

            while (offset < rawText.length) {
                val first = rawText[offset]
                val firstValue = first.code

                when {
                    firstValue in HIGH_SURROGATE_START..HIGH_SURROGATE_END &&
                        offset + 1 < rawText.length &&
                        rawText[offset + 1].code in LOW_SURROGATE_START..LOW_SURROGATE_END -> {
                        val secondValue = rawText[offset + 1].code
                        val scalar = 0x10000 +
                            ((firstValue - HIGH_SURROGATE_START) shl 10) +
                            (secondValue - LOW_SURROGATE_START)
                        units += UnicodeSourceUnit(
                            ordinal = units.size,
                            rawValue = scalar,
                            kind = UnicodeSourceUnitKind.UNICODE_SCALAR,
                            utf16Start = offset,
                            utf16EndExclusive = offset + 2,
                        )
                        offset += 2
                    }

                    firstValue in HIGH_SURROGATE_START..HIGH_SURROGATE_END -> {
                        units += UnicodeSourceUnit(
                            ordinal = units.size,
                            rawValue = firstValue,
                            kind = UnicodeSourceUnitKind.UNPAIRED_HIGH_SURROGATE,
                            utf16Start = offset,
                            utf16EndExclusive = offset + 1,
                        )
                        offset += 1
                    }

                    firstValue in LOW_SURROGATE_START..LOW_SURROGATE_END -> {
                        units += UnicodeSourceUnit(
                            ordinal = units.size,
                            rawValue = firstValue,
                            kind = UnicodeSourceUnitKind.UNPAIRED_LOW_SURROGATE,
                            utf16Start = offset,
                            utf16EndExclusive = offset + 1,
                        )
                        offset += 1
                    }

                    else -> {
                        units += UnicodeSourceUnit(
                            ordinal = units.size,
                            rawValue = firstValue,
                            kind = UnicodeSourceUnitKind.UNICODE_SCALAR,
                            utf16Start = offset,
                            utf16EndExclusive = offset + 1,
                        )
                        offset += 1
                    }
                }
            }

            return UnicodeSourceSnapshot(rawText, units)
        }

        private const val HIGH_SURROGATE_START = 0xD800
        private const val HIGH_SURROGATE_END = 0xDBFF
        private const val LOW_SURROGATE_START = 0xDC00
        private const val LOW_SURROGATE_END = 0xDFFF
    }
}
