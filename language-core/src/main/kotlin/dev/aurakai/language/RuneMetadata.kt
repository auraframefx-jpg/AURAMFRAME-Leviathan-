package dev.aurakai.language

import java.util.ArrayList
import java.util.Collections

/**
 * Exact, case-sensitive and script-sensitive rune surface identity.
 *
 * The original UTF-16 String remains authoritative for source comparison.
 * [codePointValues] is a derived inspection view: an isolated surrogate is
 * retained as its own numeric code-unit value, never repaired or normalized.
 */
data class RuneSurfaceIdentity(
    val ordinalNumber: Int,
    val exactSurface: String
) {
    init {
        require(ordinalNumber > 0) { "Rune ordinal must be positive." }
        require(exactSurface.isNotEmpty()) { "Rune surface must not be empty." }
    }

    val codePointValues: List<Int>
        get() {
            val values = ArrayList<Int>()
            var offset = 0
            while (offset < exactSurface.length) {
                val value = exactSurface.codePointAt(offset)
                values += value
                offset += Character.charCount(value)
            }
            return Collections.unmodifiableList(values)
        }
}

/** A lexical/title claim; it does not define identity or geometric behavior. */
data class RuneLexicalClaim(
    val title: String,
    val text: String
)

/** Classification of the recorded composition, not a semantic interpretation. */
enum class RuneCompositionClass {
    ATOMIC,
    COMPOUND
}

/** Epistemic status is independent of the lexical claim and surface identity. */
data class RuneEpistemicClassification(
    val status: MappingEpistemicStatus
)

/**
 * Provenance state is explicit. Missing citations are not synthesized.
 * Cited values are defensively copied and exposed read-only.
 */
sealed interface RuneProvenance {
    data object Unspecified : RuneProvenance

    class Cited(citations: List<RuneSourceCitation>) : RuneProvenance {
        val citations: List<RuneSourceCitation> =
            Collections.unmodifiableList(ArrayList(citations))

        init {
            require(this.citations.isNotEmpty()) {
                "Use RuneProvenance.Unspecified when no citations are available."
            }
        }

        override fun equals(other: Any?): Boolean =
            this === other || (other is Cited && citations == other.citations)

        override fun hashCode(): Int = citations.hashCode()
        override fun toString(): String = "Cited(citations=$citations)"
    }
}

/**
 * Additive, dimension-separated view of legacy NineRune records.
 *
 * This adapter preserves the legacy enum/API unchanged. Its empty provenance
 * is intentional: NineRune currently has no per-rune citation association.
 */
data class RuneMetadata(
    val identity: RuneSurfaceIdentity,
    val lexicalClaim: RuneLexicalClaim,
    val compositionClass: RuneCompositionClass,
    val epistemicClassification: RuneEpistemicClassification,
    val provenance: RuneProvenance
)

fun NineRune.toMetadata(): RuneMetadata = RuneMetadata(
    identity = RuneSurfaceIdentity(ordinalNumber, surfaceForm),
    lexicalClaim = RuneLexicalClaim(canonicalTitle, operationalMeaning),
    compositionClass = if (isCompound) RuneCompositionClass.COMPOUND else RuneCompositionClass.ATOMIC,
    epistemicClassification = RuneEpistemicClassification(epistemicStatus),
    provenance = RuneProvenance.Unspecified
)
