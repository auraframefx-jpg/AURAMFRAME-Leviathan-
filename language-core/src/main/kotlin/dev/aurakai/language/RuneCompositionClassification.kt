package dev.aurakai.language

/**
 * Explicit composition classification attached to an exact symbol identity.
 *
 * This is not lexical meaning, geometric projection, or function inheritance.
 * A DOCUMENTED_CLAIM requires matching source provenance. Missing provenance
 * remains absent rather than being synthesized from legacy enum text.
 */
enum class RuneCompositionKind {
    ATOMIC,
    COMPOUND,
    UNCLASSIFIED
}

data class RuneCompositionClassification(
    val subject: RuneSymbolIdentity,
    val kind: RuneCompositionKind,
    val status: MappingEpistemicStatus,
    val sourceCitation: RuneSourceCitation? = null
) {
    init {
        require(status != MappingEpistemicStatus.DOCUMENTED_CLAIM || sourceCitation != null) {
            "DOCUMENTED_CLAIM composition classification requires explicit provenance."
        }
        require(status != MappingEpistemicStatus.UNRESOLVED || kind == RuneCompositionKind.UNCLASSIFIED) {
            "UNRESOLVED composition must remain UNCLASSIFIED; unresolved symbols cannot be mapped as atomic or compound."
        }
        require(sourceCitation == null || sourceCitation.status == status) {
            "Citation status must match the composition classification status."
        }
    }
}
