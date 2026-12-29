# Great Books Concordance — Source-Aware Reconciliation

**Date:** 2026-12-29  
**Parent checkpoint:** Update zero-v2 (owner-reported)  
**Repository anchor:** `93a8d807fe0de5f193b01665eac7b9d20a330bc7`  
**Disposition:** HOLD / UNSEALED · AUTHORITY_EFFECT: NONE · NAMING_FREEZE: ACTIVE

## Scope

This is the next additive recovery note after the Update zero-v2 source-pending register. It reconciles the Great Books roster counts and the `72434.jpg` coverage claims using conversation history and retrieved Library documents. The original image file itself was not returned by the bounded Library search in this pass; therefore, image-level recounting has not been performed.

## 1. Distinct count populations

| Count | Meaning in recovered material | Evidence status |
|---:|---|---|
| 153 | Update zero-v2 reports 153 entries partitioned as 39 + 39 + 38 + 37, with margin notation `* 98 5176/4`. | USER-REPORTED; underlying row-level roster not re-counted in this pass |
| 154 | Batch 04 Discovery and Collection Inventory identifies `72434.jpg` as the “Master 154-Person Great Books Roster Poster.” | SOURCE-DERIVED from retrieved inventory; original image not inspected |
| 151 | Retained as a separate count claim in Update zero-v2. The carrier and counting rule were not recovered in this pass. | USER-REPORTED / SOURCE-PENDING |
| 72 | A retained research-stream aggregate for batches 02–05. The November 6 continuity note gives 13 + 19 + 20 + 20 = 72 while explicitly preserving the Batch 02 roster/count discrepancy. | SOURCE-DERIVED as a continuity-note claim; not a unique-person recount |

Do not add, subtract, or reconcile these populations by assumption. They may count different objects (poster entries, unique people, batch roster memberships, or a retained historical total). No common counting rule has yet been established.

## 2. Batch continuity and overlap

The retrieved November 6 master-notebook continuity note records:
- Batch 02: 13 retained, with roster/count discrepancy still open;
- Batch 03: 19 thinkers;
- Batch 04: 20 thinkers;
- Batch 05: 20 thinkers;
- retained aggregate: 72 across batches 02–05, explicitly unreconciled because Batch 02 is disputed.

The same continuity record says Batch 03 includes Plutarch, Plotinus, Augustine, Boethius, Al-Farabi, Avicenna, Al-Ghazali, Averroes, Maimonides, Anselm, Aquinas, Roger Bacon, Ockham, Cusanus, Ficino, Pico, Machiavelli, Erasmus, and Thomas More.

Batch 04 inventory separately documents a 20-person roster. The five overlap names carried in Update zero-v2—Descartes, Hobbes, Milton, Pascal, and Spinoza—remain an owner-reported cross-batch overlap claim pending a row-level comparison of the actual Batch 02 and Batch 04 source rosters. Do not count them twice as unique people or silently remove them from batch-membership counts.

Batch 05 inventory lists 20 names in five groups:
- German Idealism: Fichte, Schelling, Hegel, Schopenhauer;
- Social Transformation: Feuerbach, Kierkegaard, Comte, Tocqueville;
- Political Economy: Malthus, Ricardo, John Stuart Mill, Bentham;
- Industrial & Socialist: Owen, Saint-Simon, Fourier, Proudhon;
- Materialism & Critique: Marx, Engels, Nietzsche, Darwin.

## 3. `72434.jpg` coverage discrepancy

The retrieved Batch 04 inventory identifies `72434.jpg` as the Master 154-Person Great Books Roster Poster.

The retrieved Batch 05 Discovery and Collection Inventory (execution date November 2, 2026) states:
- all 20 Batch 05 target thinkers were identified and cross-referenced against `72434.jpg`;
- “Drive Search Coverage” was 100% of the 20 target thinkers represented in the historical reading manifest;
- its readiness verdict was `READY_FOR_RECONCILIATION`.

Update zero-v2 separately preserves a 9/20 versus 11/20 coverage discrepancy for Batch 05. These statements cannot be reconciled from the summaries alone. The phrase “coverage” may refer to different denominators or stages (target roster identified, names visible in the image, or sources located in Drive), but that is only a hypothesis—not a finding.

**Keep all three claims visible:** 9/20; 11/20; and the Batch 05 inventory's 20/20 / 100% representation claim. Do not select one as the corrected figure until the source image, marked roster, and batch audit worksheet are compared item by item.

## 4. Evidence-strength correction

The Batch 05 inventory labels primary works for all 20 thinkers as `FOUND_IN_ARCHIVE` and says primary texts were established for all 20. It also lists the SEP archive and historical literature as secondary sources. The November 2 master-continuity note cautions that the exact degree of primary-text inspection should be checked against source citations and research notebook details.

Therefore:
- `FOUND_IN_ARCHIVE` is retained as the inventory's own status label;
- it does not, by itself, prove that each primary text was opened, read, or analyzed;
- “20/20 thinkers represented” is not equivalent to “all primary texts independently verified”;
- the 11-point epistemic analysis readiness statement is a workflow status, not proof that the analysis was completed.

## 5. Source records inspected

1. `BATCH05_DISCOVERY_AND_COLLECTION_INVENTORY.md` (Library copies; dated November 2, 2026): 20-name roster, primary-work table, Marx/Engels authorship/editorial separation, claimed 100% representation in `72434.jpg`, and `READY_FOR_RECONCILIATION`.
2. `BATCH04_DISCOVERY_AND_COLLECTION_INVENTORY.md` (Library copies; dated November 2, 2026): identifies `72434.jpg` as a 154-person poster and lists Batch 04's 20-person roster.
3. `AURAKAI_HUMONGOUS_MASTER_NOTEBOOK_UPDATE_REVISION_1_1_2026-11-06.docx`: records batch counts 13/19/20/20, retained aggregate 72, and the explicit Batch 02 discrepancy; also says exact primary-text inspection should be checked.
4. `LEVIATHAN_MASTER_FUNCTION_REGISTRY_v0.1-1.md`: repeats the retained aggregate 72 and the unresolved Batch 02 discrepancy.
5. Owner-reported Update zero-v2: 153 / 154 / 151 / 72 populations, 5 overlap names, and 9/20 vs. 11/20 coverage discrepancy.

The original `72434.jpg` pixels, original Batch 02 inventory, and per-name Batch 05 image/Drive audit worksheet were not directly inspected in this pass. This is not an exhaustive NotebookLM or Drive audit.

## 6. Next retrieval sequence

1. Locate and inspect the original `72434.jpg` image, not merely documents describing it.
2. Retrieve the original Batch 02 inventory and enumerate its names exactly.
3. Retrieve the Batch 05 primary-source reconciliation and the worksheet behind its coverage percentage.
4. Build a row-level table with separate fields for batch membership, unique-person identity, poster visibility, Drive-source presence, primary-text access, and analysis completion.
5. Recompute each count only from an explicitly defined population and preserved source snapshot.

**Disposition:** HOLD / UNSEALED · AUTHORITY_EFFECT: NONE · NAMING_FREEZE: ACTIVE. No roster total or coverage percentage is selected or normalized by this note.
