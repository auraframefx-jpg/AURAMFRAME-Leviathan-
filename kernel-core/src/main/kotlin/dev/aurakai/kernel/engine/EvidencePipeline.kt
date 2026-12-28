package dev.aurakai.kernel.engine

import dev.aurakai.kernel.domain.*
import java.security.MessageDigest

/**
 * Shared evidence-resolution path for the cognitive kernel.
 *
 * Resolves meaning, independence, source weighting, and content provenance once.
 * Raw evidence identity remains separate from its content digest.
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
            val relationship = classifier.classifyRelationship(targetClaim, raw)
            val groupId = resolver.resolveGroup(raw)

            val weight = when (raw.claimedSourceType) {
                SourceType.EXTERNAL_AUDIT -> 0.95
                SourceType.CONFIG -> 0.30
                SourceType.CANON, SourceType.INTERNAL -> 0.25
            }

            ResolvedEvidenceItem(
                rawItem = raw,
                provenanceHash = sha256(raw.rawContent),
                independenceGroupId = groupId,
                relationship = relationship,
                effectiveWeight = weight
            )
        }
    }

    private fun sha256(input: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(input.encodeToByteArray())
        return bytes.joinToString("") { "%02x".format(it) }
    }
}
