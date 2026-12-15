# Architecture Documentation Map

Status: working index; development documentation only.

This directory is the navigational home for the Project Leviathan architecture. It is intentionally separate from the repository root README and from implementation packages.

## System map

- [Hunters — unified discovery engine](discovery/HUNTERS_UNIFIED_DISCOVERY_ENGINE.md): proposed provider-neutral discovery, source provenance, correlation, privacy, and provider-admission contracts; HOLD pending provider access and permitted-use review.
- [Cognition — Avinya](cognition/avinya/AVINYA_ARCHITECTURE.md): unified cognitive and memory identity, internal responsibilities, learning and expression boundaries.
- [Collaboration and evolution](operating-model/COLLABORATION_AND_EVOLUTION.md): shared-repository workflow, contributor collaboration, bounded initiative, review and promotion.
- [Reconciliation register](RECONCILIATION_REGISTER.md): known naming, version, source and implementation-status conflicts.

## Architecture layers

1. **Project Leviathan** — umbrella architecture and shared development corpus.
2. **A.U.R.A.K.A.I. PHOENIX** — organism-level identity and coordinated intelligence civilization.
3. **Cognitive and capability systems** — Avinya, Trinity responsibilities, Pantheon contributors, Materia, skills and orchestration.
4. **Embodiment and host integrations** — Homunculus, AuraFrameFX, HUNTRESS and platform adapters.
5. **aRaGenesis kernel** — minimal deterministic constitutional and verification foundation.

These are architectural relationships, not a claim that every layer is fully implemented.

## Documentation rules

- Preserve primary source artifacts in `docs/archive/`; write reconciled working specifications here.
- Cite source paths, revisions or commit identifiers when available.
- Label statements as **Recovered**, **Current direction**, **Proposed**, **Implemented**, **Tested**, or **Verified**.
- Do not promote a proposal because it appears in multiple derivative documents.
- Preserve unresolved conflicts in the reconciliation register.
- Keep the root README concise; add subsystem detail here.
- Do not put credentials, personal takeouts, private correspondence, or unrelated personal records in this public repository.

## Promotion vocabulary

| Label | Meaning |
|---|---|
| Recovered | Found in a source artifact; not necessarily current |
| Current direction | Explicitly selected project direction |
| Proposed | Candidate design, not accepted as implementation |
| Implemented | Present in repository code |
| Tested | Test execution evidence exists |
| Verified | Specific claim independently checked against evidence |
| Deployed | Confirmed running in its target environment |

A document may contain several statuses. Apply labels at the claim or component level where practical.
