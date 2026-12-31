package dev.aurakai.kernel.engine

import dev.aurakai.kernel.domain.*
import java.security.MessageDigest

/**
 * The single evidence-resolution path shared by cognitive evaluation.
 *
 * Classification and independence grouping are interpretations over raw evidence;
 * the raw item remains attached unchanged so provenance is not discarded.
 */
class EvidencePipeline(
    private val classifier: RelationshipClassifier,
    private val resolver: IndependenceResolver
) {

    fun processEvidence(
        targetClaim: String,
        rawItems: List<RawEvidenceItem>
    ): List<ResolvedEvidenceItem> {
        return rawItems.map { raw ->
            ResolvedEvidenceItem(
                rawItem = raw,
                provenanceHash = sha256(raw.rawContent),
                independenceGroupId = resolver.resolveGroup(raw),
                relationship = classifier.classifyRelationship(targetClaim, raw),
                effectiveWeight = deriveWeight(raw)
            )
        }
    }

    private fun deriveWeight(raw: RawEvidenceItem): Double = when (raw.claimedSourceType) {
        SourceType.EXTERNAL_AUDIT -> 0.95
        SourceType.CONFIG -> 0.30
        SourceType.CANON, SourceType.INTERNAL -> 0.25
    }

    private fun sha256(value: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
            .digest(value.toByteArray(Charsets.UTF_8))
        return digest.joinToString("") { byte -> "%02x".format(byte) }
    }
}
