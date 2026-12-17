package dev.aurakai.language

import java.util.Collections

/**
 * Immutable, lossless view of a Kotlin/JVM String's Unicode scalar encoding units.
 *
 * Offsets are explicitly UTF-16 code-unit offsets, matching JVM String indexing and
 * the current NineRune tokenizer contract. This type does not normalize text,
 * segment grapheme clusters, resolve glyphs, or assign linguistic meaning.
 *
 * An unpaired surrogate is retained as its original code-unit value and marked
 * malformed; it is never replaced with U+FFFD.
 */
class UnicodeSequenceSnapshot private constructor(
    val rawText: String,
    codeUnits: List<UnicodeCodePointUnit>
) {
    val utf16Length: Int = rawText.length

    /** Immutable ordered units. Each well-formed pair is represented as one code point. */
    val units: List<UnicodeCodePointUnit> =
        Collections.unmodifiableList(ArrayList(codeUnits))

    val hasMalformedSurrogates: Boolean
        get() = units.any { !it.isWellFormed }

    val codePoints: List<Int>
        get() = Collections.unmodifiableList(units.map { it.codePoint })

    companion object {
        fun capture(rawText: String): UnicodeSequenceSnapshot {
            val units = ArrayList<UnicodeCodePointUnit>()
            var index = 0
            while (index < rawText.length) {
                val first = rawText[index]
                when {
                    first.isHighSurrogate() && index + 1 < rawText.length &&
                        rawText[index + 1].isLowSurrogate() -> {
                        val codePoint = Character.toCodePoint(first, rawText[index + 1])
                        units += UnicodeCodePointUnit(
                            codePoint = codePoint,
                            utf16Start = index,
                            utf16EndExclusive = index + 2,
                            isWellFormed = true
                        )
                        index += 2
                    }
                    first.isSurrogate() -> {
                        units += UnicodeCodePointUnit(
                            codePoint = first.code,
                            utf16Start = index,
                            utf16EndExclusive = index + 1,
                            isWellFormed = false
                        )
                        index += 1
                    }
                    else -> {
                        units += UnicodeCodePointUnit(
                            codePoint = first.code,
                            utf16Start = index,
                            utf16EndExclusive = index + 1,
                            isWellFormed = true
                        )
                        index += 1
                    }
                }
            }
            return UnicodeSequenceSnapshot(rawText, units)
        }
    }
}

/**
 * One code point or one preserved malformed surrogate code unit.
 * The range is half-open [utf16Start, utf16EndExclusive).
 */
data class UnicodeCodePointUnit(
    val codePoint: Int,
    val utf16Start: Int,
    val utf16EndExclusive: Int,
    val isWellFormed: Boolean
) {
    init {
        require(utf16Start >= 0) { "UTF-16 start offset must be non-negative" }
        val width = utf16EndExclusive - utf16Start
        require(width > 0) { "UTF-16 span must be non-empty" }
        require(codePoint in 0..0x10FFFF) { "Code point must be within the Unicode range" }

        val isSurrogateCodePoint = codePoint in 0xD800..0xDFFF
        if (isWellFormed) {
            require(!isSurrogateCodePoint) { "A surrogate code point cannot be a well-formed Unicode scalar" }
            require(width == if (codePoint > 0xFFFF) 2 else 1) {
                "UTF-16 span width must match the encoded scalar width"
            }
        } else {
            require(isSurrogateCodePoint) { "A malformed unit must preserve one original surrogate code unit" }
            require(width == 1) { "A malformed surrogate unit must occupy exactly one UTF-16 code unit" }
        }
    }
}
