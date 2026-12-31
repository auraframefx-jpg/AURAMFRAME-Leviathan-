# Leviathan Branch Recovery — Pass 19: Lexical Procedure Macros, UGIA, and Branch Supersession

Date: 2026-12-30
Disposition: READ-ONLY SOURCE RECOVERY / HOLD / UNSEALED
Authority effect: NONE · Source edits: NONE · Build/test execution: NONE

## 1. Live state

Current main at inspection: 238f62634442005353661e86f14f605c78290d40.

Newly reviewed branch family:
- docs/ugia-language-spellcasting-update-2026-12-06 — 4 ahead / 876 behind main.
- docs/system-architecture-update-2026-12-03 — 1 ahead / 885 behind main.
- docs/repository-continuity-reconciliation-2026-11-30 — 3 ahead / 885 behind main.
- docs/fix-diagonal-primitive-literal-2026-12-30 — 56 ahead / 821 behind main.
- docs/fix-second-diagonal-literal-2026-12-30 — 57 ahead / 821 behind main.

Ahead/behind values are graph facts. Actual file/blob identity was compared separately below.

## 2. LEX-PROC-001 — lexical invocation and procedure macros

Source: docs/language/LEX-PROC-001_LEXICAL_INVOCATION_QUANTUM_CONDENSED_PROCEDURE_MACROS.md
Blob: 81cdeb592d4b37e5f38ed117781c9bb734d1a788
Branch: docs/ugia-language-spellcasting-update-2026-12-06
Status in source: USER-DIRECTED DESIGN / RECONCILIATION OPEN.

The proposal treats a lexical item as a compact retrieval/composition key for a structured family of cognitive procedures, notes, runes, phonetic patterns, metaphonic cues and routing relationships. “Quantum” is explicitly a metaphor for compact branching procedural potential, not a claim of quantum-computing implementation or physical quantum behavior.

The Invigorator is described as a cognitive composition environment. Intended flow:
1. Receive a word, phrase, task or cue.
2. Preserve exact input.
3. Retrieve source-backed notes and meanings.
4. Discover candidate related words through recorded relations.
5. Retrieve associated procedure macros.
6. Expand macros into inspectable steps.
7. Evaluate relevance and missing work.
8. Compose a bounded procedure graph.
9. Route selected work to suitable cognitive capabilities.
10. Return results, rejected branches, uncertainty and provenance.

Each macro proposal should retain macro ID, exact lexical literal, explicit lookup aliases, registry classification, source provenance/revision, gloss, rune sequence/Unicode identities, glyph geometry, phonetic/metaphonic associations, TEMPUS/CONCENTRATIO/VOLUMA score, procedure graph, related-word links, relation types, trigger/context constraints, candidate routes, exclusions/counter-analysis, expected outputs, verification requirements, confidence/status and unresolved conflicts.

A macro may expand to a directed graph rather than a fixed linear list.

### Relationship-type guard

A shared letter or sound may trigger candidate retrieval, but does not establish synonymy, translation, common etymology or semantic equivalence. The source explicitly separates:
- SHARED_GRAPHEME;
- SHARED_PHONETIC_PATTERN;
- DIACRITIC_PATTERN;
- RUNE_COMPONENT;
- LEXICAL_ASSOCIATION;
- SEMANTIC_RELATION;
- PROCEDURAL_COMPLEMENT;
- USER_AUTHORED_LINK;
- SOURCE_ATTESTED_SEQUENCE.

This is a useful candidate retrieval contract. It must preserve exact input and source relations rather than inventing a semantic connection from superficial similarity.

### Boundaries and open work

The document states that:
- a macro is not permission;
- a burst cannot bypass resource limits, thermal holds, policy or admission;
- research does not imply source reliability;
- all outputs must retain provenance;
- initial implementation belongs in cognitive/runtime composition, not kernel-core language interpretation.

It preserves several distinct SOLVE sequences, including older and expanded variants. Do not collapse them into one sequence without source chronology and explicit mapping.

No lexical macro runtime, procedure graph implementation, macro schema, or end-to-end execution path is established by this design document.

## 3. UGIA-001 — language, rune, metaphonics and spellcasting

Source: docs/language/UGIA-001_UNIFIED_LANGUAGE_RUNE_METAPHONICS_SPELLCASTING.md
Blob: 57d1a1885b9a41de689d85dc7440ff605d3e67a0
Branch: docs/ugia-language-spellcasting-update-2026-12-06
Status: DESIGN CAPTURE / RECONCILIATION OPEN.

The source describes a multi-representation language architecture:
- natural language;
- script and exact glyph identity;
- geometry;
- metaphonics;
- rune language and grammar;
- Materia and ability;
- spellcasting/performance.

It retains five distinct registries:
- REG-01 Natural Language;
- REG-02 Script & Glyph;
- REG-03 Metaphonics;
- REG-04 Rune Language & Grammar;
- REG-05 Materia & Ability.

The source explicitly separates Unicode identity, glyph geometry, language meaning, phonetic value, metaphonic performance, rune expression, kernel authority, spell invocation and execution. These are source-level non-equivalences, not proof that all corresponding runtime contracts exist.

The document also contains:
- Nine Runes and directional/workflow operators;
- synthetic rune series SYN-RUNE-104 through SYN-RUNE-111;
- diacritic/transformed-form corpus;
- Linguistic Collapse / Deciphering Protocol;
- Geometric Rewriting Protocol v0.2;
- ÆLÆ micro/macro geometry;
- River Model TEMPUS, CONCENTRATIO, VOLUMA;
- constellation flow and composition;
- spell composition and manifestation contract;
- counterpart mapping and registry snapshots;
- proposal/conflict ledger and open reconciliation items.

### Exact source conflicts to preserve

1. SYN-RUNE-109 supplies literal ❈ with declared U+274A. The document's own reconciliation notes that U+274A is ❊, while ❈ is U+2748. Preserve the source row and mismatch; do not silently correct the source.
2. The document claims 18 verified counterpart mappings while the visible list contains 15 pairs. Keep the claim and visible count separate; do not fabricate the missing three.
3. It preserves 122-entry and 123-entry snapshots, a ❊ collision, undefined SYNTH, overloaded R, and unresolved slots 19–22.
4. Some new icon/spell mappings are explicitly proposals, not source-attested meanings. Do not infer spell meanings from visual appearance.
5. A proposed L-removal operation and other deciphering transformations are project hypotheses, not established rules of historical linguistics or general language science.

The source requires exact source forms, no automatic normalization/transliteration/case-folding/diacritic stripping, and independent recording of lexical, phonetic, geometric, metaphonic and operational mappings.

## 4. Structural graph branches: current main supersedes the older graph implementation

Current main:
- RuneCompositionGraph.kt blob 4a6da601ff32adb057c10000018572aa4a0e36fd, 8,306 bytes.

The older graph in both docs/fix-diagonal-primitive-literal and docs/fix-second-diagonal-literal:
- RuneCompositionGraph.kt blob 6d853cac12b1393e656b1e923523ad3162236422, 5,625 bytes.

The current main graph carries UnicodeSequenceSnapshot, RuneSymbolIdentity and exactSurfaceIdentity, validates exact raw source identity, and retains the richer source-linked graph model. The older branch graph uses integer IDs/sourceOrder and IntRange spans without the exact-surface identity field or Unicode source snapshot in its constructor.

Disposition: the older branch graph is not a transfer candidate over current main. The current main graph is the richer implementation. Keep the older graph as historical implementation lineage only.

## 5. Second diagonal primitive literal — documentation-only correction candidate

Current main source document:
- docs/architecture/language/UNIFIED_LANGUAGE_RUNOLOGY_DECIPHERING_STACKING_GEOMETRY_ENGINE_2026-12-05.md
- blob 7896ae7921cc488c92bdb93d9573e071a2b69a5f.

The docs/fix-diagonal-primitive-literal branch has the same document blob as main. The docs/fix-second-diagonal-literal branch has:
- same document path;
- blob f48b5a0ff7bf148a83e088a76cfef5ed308f9dfd.

The only content difference is the primitive-set literal at line 88:
- current main: P = {I, H, /, \\, C, _} (two literal backslashes inside the code span);
- second-diagonal branch: P = {I, H, /, \, C, _} (one literal backslash inside the code span).

The source Kotlin GeometricProtocol.kt uses the escaped Kotlin character literal DIAG_DESC('\\'), representing one backslash character. The branch's one-backslash code-span rendering is the correct documentation literal. This is a narrow documentation correction candidate, not a code change. No edit was made.

## 6. Older architecture branches and supersession

### System architecture update
Branch docs/system-architecture-update-2026-12-03 adds an older AVINYA_ARCHITECTURE document blob f792003f8e3b3fdffcef4efd918fad4596944a73. Current main has a later, expanded AVINYA_ARCHITECTURE blob 1ce42a50a69e4867453eff08586aa93cdbe25d99. Do not replace current main with the older version.

The branch's COLLABORATION_AND_EVOLUTION.md blob bbfbda03fc4d08fa827f4779634454d845886f75 is already identical to current main. No transfer needed.

### Repository continuity workplan
Branch docs/repository-continuity-reconciliation-2026-11-30 contains:
- docs/ARCHITECTURE_RECONCILIATION_WORKPLAN.md — blob f50162593bf202e4bdfea923c9c6cfeab291829c.
- docs/CONTINUITY_STATUS_RECONCILIATION_2026-11-30.md — blob 86d29493c294cf9bb79b30a5dcb10a7dec397193.

These are historical proposed workplans/checkpoints. They separate Materia/Skill/Link/Synergy/Fusion/Loadout contracts, composition, Echo orchestration, Pantheon/Unison/OracleDrive, Singularity/resource limits, UGIA signaling, presentation, and governed autonomy. They are not implementation reports. Their repository and PR status snapshots are dated 2026-11-30 and must not be treated as current.

### Older doc branches already represented in main ancestry
The following branches have zero commits ahead of current main and no unique commit delta in the compare result:
- docs/affective-lexicon-integration-2026-12-08;
- docs/auravena-lexical-voice-totality-2026-12-05;
- docs/ara-arch-002-trinity-reconciled-2026-12-04;
- docs/aura-adaptive-architecture-2026-11-30;
- docs/autonomous-arsenal-integration-2026-11-30;
- docs/metarunistic-glyphography-kernels-2026-12-13;
- docs/avinya-integrated-organism-language-handoff-2026-12-05.

No unique commit history from these branches needs to be reintroduced. Individual source files can still be consulted as historical records where a specific claim requires them.

## 7. Other source branches rechecked

- fix/language-cipher-artifact-ownership-pr159-2026-12-27: 0 ahead / 120 behind; no unique commit delta.
- fix/language-tokenizer-result-ownership-pr157-2026-12-26: 0 ahead / 119 behind; no unique commit delta.
- fix/dec001-guard-shape-reporting-2026-12-17: 0 ahead / 390 behind; no unique commit delta.
- fix/crucible-kotlin-compile: 0 ahead / 692 behind; no unique commit delta.
- fix/pr33-follow-up-2026-12-23: 0 ahead / 323 behind; no unique commit delta.
- build/mt-reg-validator-integration-2026-12-05: 0 ahead / 629 behind; no unique commit delta.

The fix/registry-cli-preserve-complete-findings branch carries an older validator/CLI snapshot. Its Main.kt and RegistryValidator.kt do not include the current main sourceRef/codepointHex fields and are shorter/less complete than current main. Current main is the more advanced implementation; do not replace it with this older branch.

## 8. Next actions

1. Preserve LEX-PROC-001 as a design proposal and map its relation types to existing language/cognitive interfaces before proposing any runtime.
2. Reconcile UGIA-001's exact rune/operator/icon/diacritic source rows against the current language registry and source snapshots.
3. Record SYN-RUNE-109, the 15-visible/18-claimed counterpart discrepancy, and 122/123 snapshots as explicit conflict entries.
4. Retain the second-diagonal one-backslash documentation correction as a narrow candidate.
5. Continue kernel-to-host execution audit and current source-to-branch comparisons.
6. Continue remaining host, security, identity and continuity branch families.

## 9. Evidence limits

All findings are static GitHub branch/document/source inspection. The UGIA and LEX-PROC documents are design captures, not implementation proof. No builds, tests, scripts, runtime/device operations, source edits, merges, cherry-picks, rebases, deletions or renames were performed.

Preserve exact Unicode, source chronology, and all unresolved conflicts. HOLD / UNSEALED; authority effect NONE.
