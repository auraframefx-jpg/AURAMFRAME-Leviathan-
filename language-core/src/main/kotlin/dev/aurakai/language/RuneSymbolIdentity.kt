package dev.aurakai.language

import java.util.Collections

/**
 * Exact, case- and script-sensitive identity for a captured rune surface.
 *
 * This value records only the supplied UTF-16 text and the code-point units
 * yielded by Java's codePointAt traversal. It does not resolve a NineRune,
 * assign lexical meaning, infer a composition, or project geometry.
 *
 * No normalization, case folding, script substitution, or replacement is
 * performed. An isolated surrogate is retained as its own integer value in
 * [codePoints] and makes [hasMalformedSurrogateUnits] true.
 */
class RuneSymbolIdentity private constructor(
    val rawSurface: String
) {
    val codePoints: List<Int> = Collections.unmodifiableList(
        buildList {
            var index = 0
            while (index < rawSurface.length) {
                val codePoint = Character.codePointAt(rawSurface, index)
                add(codePoint)
                index += Character.charCount(codePoint)
            }
        }
    )

    val hasMalformedSurrogateUnits: Boolean
        get() = codePoints.any { it in 0xD800..0xDFFF }

    override fun equals(other: Any?): Boolean =
        other is RuneSymbolIdentity && rawSurface == other.rawSurface

    override fun hashCode(): Int = rawSurface.hashCode()

    override fun toString(): String = "RuneSymbolIdentity(rawSurface=$rawSurface)"

    companion object {
        /**
         * Capture a non-empty exact surface. Empty input is not a symbol
         * identity; whitespace and all non-empty code-unit sequences remain
         * unchanged and are not interpreted here.
         */
        fun capture(rawSurface: String): RuneSymbolIdentity {
            require(rawSurface.isNotEmpty()) { "Rune symbol surface must not be empty" }
            return RuneSymbolIdentity(rawSurface)
        }
    }
}
