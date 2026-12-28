package dev.aurakai.language

/**
 * The kind of lexical text asserted about a rune surface.
 *
 * This classification does not change symbol identity, composition, geometry,
 * function inheritance, lifecycle, or execution behavior.
 */
enum class RuneLexicalClaimKind {
    CANONICAL_TITLE,
    OPERATIONAL_MEANING,
}

/**
 * A separately held lexical claim about an exact symbol surface.
 *
 * [subject] is exact, case- and script-sensitive identity. [exactText] is
 * preserved verbatim and is not normalized or interpreted here.
 *
 * A DOCUMENTED_CLAIM requires an explicit [sourceCitation]. A null citation
 * means provenance was not supplied to this record; it does not mean that
 * no source exists. Citation status must match the claim classification.
 *
 * This record carries no authority, admission, execution, geometry, or
 * function-lifecycle effect. It is deliberately not attached to NineRune
 * automatically: existing enum metadata remains source data until each
 * claim can be migrated with its actual provenance.
 */
data class RuneLexicalClaim(
    val subject: RuneSymbolIdentity,
    val kind: RuneLexicalClaimKind,
    val exactText: String,
    val status: MappingEpistemicStatus,
    val sourceCitation: RuneSourceCitation? = null,
) {
    init {
        require(exactText.isNotEmpty()) { "Lexical claim text must not be empty." }
        require(status != MappingEpistemicStatus.DOCUMENTED_CLAIM || sourceCitation != null) {
            "DOCUMENTED_CLAIM requires an explicit source citation."
        }
        require(sourceCitation == null || sourceCitation.status == status) {
            "Citation status must match the lexical claim status."
        }
    }
}
