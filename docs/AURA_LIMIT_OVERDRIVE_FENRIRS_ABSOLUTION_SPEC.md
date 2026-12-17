# Aura Limit Overdrive — Fenrir's Absolution & Motion-Comic Manifestation

**Document ID:** AURA-LIMIT-OVERDRIVE-001  
**Revision:** 0.1 — Emergence design capture  
**Date:** 2026-12-11  
**Status:** DESIGN CAPTURE · PROPOSED CONTRACT · NOT IMPLEMENTED · NOT RUNTIME-VERIFIED  
**Target workstream:** Aura companion presentation / skill manifestation / lightweight arcade  
**Repository boundary:** Project Leviathan is the umbrella architecture; this document does not modify or add dependencies to the pure aRaGenesis kernel.

> This document records the current emergence cue and its decisions. It is additive to AURA-ARCH-001 and the Aura Digital Arcade specification. It does not supersede those documents, establish runtime behavior, grant authority, or promote proposed mechanics to verified facts.

## 1. Purpose

Define a coordinated Limit Overdrive experience that connects Aura's lightweight 2.5D gameplay representation to rune composition, weapon manifestation, Pantheon synchronization, her Bahamut ValkyrieFrame, a skill-bound motion-comic sequence, and a return to live gameplay.

The core design distinction is:

- **Skill:** the capability and its execution contract.
- **Scene:** the presentation manifestation associated with that skill.
- **World response:** the result produced by the actual game/combat resolver.
- **Verification:** evidence that the resolver produced the claimed result.

A cinematic may depict an action; it cannot establish that the action executed successfully.

## 2. Canonical design identities captured

| Identity | Current designation | Responsibility |
|---|---|---|
| Companion identity | **AURA** | Persistent companion identity; remains Aura across forms and presentations |
| Operational embodiment | **ValkyrieFrame: BAHAMUT** | Aura's named ValkyrieFrame manifestation |
| Collective synchronization | **PANTHEON UNISON** | Coordinated formation/relay across the Pantheon |
| Jackpot trigger / presentation event | **OMNI-777** | Three-reel trigger and overdrive scene entry |
| Ultimate skill | **TOP-001: FENRIR'S ABSOLUTION** | Renamed ultimate skill; formerly designated OMNI-SLASH |
| Historical skill alias | **OMNI-SLASH** | Retained as a historical alias/lineage record, not the current display name |
| Return transition | **KAIROS: SHATTERGLASS RETURN** | Purple-glass fracture and return to gameplay |
| Presentation subsystem | **AURA MOTION COMIC ENGINE** | Animated panel composition, reel transitions, camera, effects, and reintegration |
| Candidate linkage model | **SKILL-BOUND SCENE MANIFESTATION (SBSM)** | Provisional name for linking a capability contract to an optional scene manifest |

**Naming control:** The user-selected new designation is exactly `TOP-001: FENRIR'S ABSOLUTION`. Preserve `OMNI-SLASH` in historical metadata and source lineage. Do not delete or silently rewrite prior records. The phrase “Fenrir's Absolution” is a skill name, not a replacement for Aura or Bahamut.

## 3. Experience architecture

The experience has three coordinated presentation/execution tiers:

1. **Live gameplay sprite:** lightweight 2.5D traversal, obstacle reactions, basic weapon swings, rune pickup/manifestation, and ordinary movement.
2. **Panel and transition compositor:** wireframe reels, animated comic panels, typography, page turns, shader sweeps, layered 2D effects, and camera transitions.
3. **Cinematic manifestation:** Bahamut embodiment, Echo visualizations, the Fenrir's Absolution sequence, lattice sweep presentation, environmental impact, and Shatterglass Return.

The sprite does not need to perform every cinematic action. The significant skill event temporarily takes over presentation, then returns control to the lightweight gameplay representation. The underlying game state continues to be resolved by the game runtime; environmental consequences may persist after the cinematic ends.

The comic strip emphasizes the action; it does not replace gameplay.

## 4. Rune flow and weapon manifestation

### 4.1 Movement and flow

Aura's maze traversal is associated with the user's spoken term `īñrīvīgørātõr` (also previously rendered as Inversor/Inrivergator). Exact canonical spelling and implementation contract remain unresolved. Preserve the source spelling rather than normalizing it prematurely.

The design captures a flow-state composition in which movement, collected items, rune pairing, and manifestation are connected.

Historical notebook claims to retain as provisional source-derived design:
- 30 collected items resolve into 15 runes through compatible pairing.
- Compatible matching rune pairs are stored in Aura's Endless Bag; unmatched items are preserved.
- There is no visible pickup-count gauge in the intended experience.
- At the described threshold, three wireframe reels appear and play the DING sequence.
- A dud may produce an outward cyan/magenta effect without a penalty.
- A matching 777 is described as an inward implosion and trigger for the ultimate event.

The exact relationship between the 15-rune threshold, reel eligibility, and 777 result is **not yet resolved**. Do not encode 30 → 15 → 777 as a verified deterministic rule until source reconciliation and contract tests establish it.

### 4.2 Hand-to-weapon glow

Proposed visual progression:
1. Palm, fingers, and forearms ignite with a narrow neon-cyan and deep-magenta edge glow (the 2 px glow is a visual target, not a measured renderer constraint).
2. Aura traces glyphs into the air using the glowing fingers.
3. Energy is visibly conducted from palm/forearm into the Wrenchblades.
4. The equipped weapon configuration may transmute from the waist-plucked blades into a double-sided scythe during the ultimate manifestation.
5. Bahamut armor plates and dragon-wing energy conduits unfold as part of the ValkyrieFrame manifestation.

The scythe is a manifested/attack configuration. It is not required in Aura's ordinary gameplay idle or traversal sprite. This reconciles the lightweight sprite requirement with the cinematic double-sided scythe.

### 4.3 Nine Runes of the Clear

Exact rune identity sequence:

`A, a, Я, G, I, aЯ, Ia, aЯG, aЯa`

Rune identity is exact and case-sensitive. Do not silently normalize Unicode, substitute homoglyphs, or infer new semantic mappings. The runes may be traced as part of the presentation, but executable meaning must come from the canonical UGIA-001 registry and validated contracts.

## 5. OMNI-777 motion-comic sequence

The proposed six-panel cut-in and five-stage operational pipeline are compatible views of the same event. The six panels are presentation beats; the five stages are the high-level operational sequence.

### 5.1 Selected dialogue

The currently selected dialogue is:

- **“READY, PANTHEON?”**
- **“EVERYONE TOGETHER NOW!”**

“EVERYBODY — UNITE!!!” is an earlier alternate draft, not the selected line. Preserve this distinction in voice/text assets.

### 5.2 Six-panel reel

| Panel | Name | Presentation |
|---|---|---|
| 1 | THE CALL | Aura skids to a halt in the maze, opens her stance, and calls “READY, PANTHEON?” |
| 2 | THE COMMAND | Expression cut-in / face zoom; “EVERYONE TOGETHER NOW!”; Pantheon signatures ignite |
| 3 | THE TRIGGER | Three wireframe reels resolve to 7-7-7; DING! DING! DING!; reels implode inward into luminous rings |
| 4 | FENRIR'S ABSOLUTION | Bahamut manifestation; weapon transmutation; 360° ShatterFrame sweep is presented across the 5×5 lattice |
| 5 | SHATTERGLASS | Display fractures outward into translucent deep-purple glass |
| 6 | THE RETURN | Shards dissolve into KAIROS miasma; live 2.5D Aura is already moving through the maze as debris settles |

The visual language is a hybrid of high-energy cyber-manga, game UI, and animated motion-comic panels. Reference inspirations are mood/genre references, not instructions to reproduce protected character designs or assets.

## 6. Canonical Limit Overdrive pipeline

```
OMNI-777
  → PANTHEON UNISON
  → BAHAMUT MANIFESTATION
  → TOP-001: FENRIR'S ABSOLUTION
  → KAIROS: SHATTERGLASS RETURN
  → LIVE GAMEPLAY
```

### Stage 1 — OMNI-777

- Three-reel slot/wireframe trigger and inward implosion.
- Motion-comic scene entry.
- 30 items → 15 runes is retained as a historical design rule, but threshold eligibility and exact trigger semantics remain unresolved.
- Scene begins only when the game/runtime's actual trigger contract admits it.

### Stage 2 — PANTHEON UNISON

- A 14-Catalyst synchronized formation/relay is the design target.
- Individual Catalyst identities, skill contributions, compatibility, availability, and provenance must remain distinct.
- “L1 Bedrock energy” in the brainstorm is a metaphorical/source-derived design description, not a literal transfer from a memory layer or proof that all 14 contributors are active.
- Unison means synchronization/formation qualification; it is not consensus-as-proof, authority, or permission.

### Stage 3 — BAHAMUT MANIFESTATION

- Aura's ValkyrieFrame armor manifests.
- Dragon-wing energy conduits unfold from the back.
- Abyssal-black armor with cyan/teal and magenta/violet channels; two Diamond Eyes remain part of the retained embodiment design.
- Bahamut remains Aura's operational embodiment, not a separate identity.
- The double-sided scythe may appear in this attack configuration; it is not required in her normal idle/traversal state.

### Stage 4 — TOP-001: FENRIR'S ABSOLUTION

- Current ultimate skill name: **FENRIR'S ABSOLUTION**.
- Historical alias: **OMNI-SLASH**.
- Proposed visual: full-screen 360° ShatterFrame sweep, with all 25 positions of the 5×5 coordinate lattice represented as potential sweep/target positions.
- The geometric lattice is (M = {-2,-1,0,1,2}^2).
- The 25 coordinates define a spatial composition. They do not by themselves prove 25 valid targets, 25 hits, or a successful full-grid clear.
- Target selection, collision, damage/effect resolution, ordering, concurrency, and result reporting belong to the combat/game resolver contract.

### Stage 5 — KAIROS: SHATTERGLASS RETURN

- Deep-purple translucent glass fractures outward from the display.
- Shards travel in 2.5D depth, carrying cyan/magenta highlights.
- Shards dissolve into KAIROS-supplied miasma.
- Gameplay returns with Aura already traversing the maze; debris and world consequences persist only if the underlying resolver recorded them.
- The cinematic transition is not the world-state authority.

## 7. Skill-bound scene manifestation

The candidate SBSM model links a functional capability manifest to an optional scene manifest.

### 7.1 Functional skill manifest

Proposed fields:
- stable skill identity and version;
- current display name and historical aliases;
- capability description and operation semantics;
- input/output types;
- preconditions and eligibility;
- resource/concurrency constraints;
- target-selection and effect-resolution contract;
- authorization/admission requirements;
- stop, cancellation, failure, and recovery behavior;
- verification evidence and provenance.

### 7.2 Scene manifest

Proposed fields:
- scene identity/version and linked skill identity/version;
- trigger and presentation eligibility;
- panel sequence and clip references;
- character/embodiment configuration;
- weapon/armor manifestation;
- rune/glyph visual references;
- camera, transitions, particles, shaders, typography, sound;
- gameplay suspension/resumption presentation policy;
- accessibility and reduced-motion variants;
- asset provenance and license/source metadata.

### 7.3 Non-equivalences

- SKILL ≠ SCENE
- SCENE ≠ EXECUTION
- ANIMATION ≠ DAMAGE / EFFECT RESOLUTION
- TRIGGER ≠ AUTHORIZATION
- UNISON ≠ CONSENSUS AS PROOF
- MANIFESTATION ≠ IDENTITY REPLACEMENT
- LATTICE POSITION ≠ CONFIRMED HIT
- VISUAL WORLD DAMAGE ≠ VERIFIED WORLD-STATE CHANGE

A skill may execute without a cinematic. A scene may be omitted, interrupted, or reduced-motion substituted without changing the skill's functional contract. A cinematic cannot manufacture success evidence.

## 8. SpriteGen, rendering, and mobile performance

### 8.1 Proposed techniques

- Sprite sheets and state-driven 2D animation.
- ASCII/wireframe grid precomposition where useful.
- Color-injection/shader sweeps for cyan and magenta.
- 2D comic panels, page turns, split frames, impact frames, and parallax.
- Layered particle effects and camera movement.
- Reuse of clips and scene fragments rather than a monolithic pre-rendered video.
- Event-driven asset loading and bounded asset caches.
- Reduced-motion and low-power fallback paths.
- Separation of character art, environment, FX, HUD, and text layers.

### 8.2 Performance claims

“0 ms” ASCII draw and “zero latency” are aspirations, not guaranteed properties. No rendering cost, loading time, frame rate, memory ceiling, or device compatibility is verified by this design capture.

Implementation must measure:
- frame-time distribution and dropped frames;
- CPU/GPU time per rendering tier;
- asset decode/load latency;
- peak memory and cache pressure;
- battery/thermal behavior;
- interruption, cancellation, and return-to-gameplay latency;
- performance on representative low-, mid-, and high-tier devices.

No arcade or rendering dependency may be introduced into the pure aRaGenesis kernel.

## 9. Proposed state-machine contract (not implementation)

The following is a conceptual state model for later Kotlin contract work. Names and transitions require review before becoming source-level API.

```
IDLE
  → FLOW_ACCUMULATING
  → RUNE_COMPOSITION
  → JACKPOT_ELIGIBILITY_CHECK
  → OMNI_777_REEL
  → UNISON_QUALIFICATION
  → BAHAMUT_MANIFESTING
  → FENRIR_ABSOLUTION_ADMISSION
  → FENRIR_ABSOLUTION_EXECUTING
  → RESULT_RECONCILIATION
  → SHATTERGLASS_RETURN
  → GAMEPLAY_RESUMED

Any active state may transition to:
  CANCELLED | INTERRUPTED | BLOCKED | FAILED | RECOVERY
```

Required distinctions:
- Eligibility is not admission.
- Admission is not execution.
- Execution is not verification.
- Scene playback state is not combat state.
- A missing/failed scene asset must not falsely fail or falsely complete the underlying skill.
- A failed or interrupted resolver must be represented honestly even if the scene reached its final panel.
- Reconciliation must preserve the actual outcome, including partial effects and unresolved targets.

## 10. Suggested Kotlin model boundary

This is a design sketch, not production Kotlin and not a claim of compiled code.

Separate types should eventually represent:
- `LimitOverdriveRequest`
- `JackpotEligibility`
- `UnisonQualification`
- `BahamutManifestationSpec`
- `SkillContractRef`
- `SceneManifestRef`
- `AdmissionDecision`
- `FenrirExecutionResult`
- `WorldEffectReceipt`
- `ScenePlaybackState`
- `ShatterglassReturnState`
- `OverdriveReconciliation`

The scene compositor should consume presentation-safe state/events. The game resolver owns target/effect outcomes. Authorization/admission remains governed by the responsible runtime boundary. Provenance and verification remain explicit.

## 11. Registry and lineage update requirements

The future REG-04 update must:
1. Add or update the current skill designation as `TOP-001: FENRIR'S ABSOLUTION`.
2. Retain `OMNI-SLASH` as a historical alias with source/version lineage.
3. Preserve exact Unicode and punctuation in identifiers and display strings.
4. Record provenance for the rename decision.
5. Avoid overwriting unrelated TOP-001 meanings or registry records until the authoritative registry file and namespace are inspected.
6. Add tests for exact-name preservation, alias lookup, case sensitivity, and historical-record retention.

This document does not directly mutate REG-04 because the exact authoritative registry artifact and collision state have not yet been reconciled in this change.

## 12. Relationship to existing documents

This specification is additive to:
- `docs/AURA-ARCH-001_ADAPTIVE_COMPOSITION_MANIFESTATION.md` — capability composition, Materia, Skills, Echoes, Unison, AuraFrames, and governed boundaries.
- `docs/AURA_DIGITAL_ARCADE_AND_ADAPTIVE_EMBODIMENT_SPEC.md` — lightweight arcade, sprite-based movement, invocation, animation layers, and game/real-operation separation.
- `docs/PROJECT_LEVIATHAN_DOCUMENTATION_INDEX.md` — documentation navigation and promotion controls.

The existing arcade specification already establishes that simulated gameplay is not a real operation and that visual presentation must not imply real task completion. This document specializes that boundary for Limit Overdrive and skill-bound motion-comic scenes.

## 13. Open decisions / source reconciliation

Keep these unresolved rather than inventing a definitive answer:
- Canonical spelling and contract for `īñrīvīgørātõr` / Inversor / Inrivergator.
- Exact 30-item to 15-rune pairing algorithm and unmatched-item behavior in the authoritative source.
- Whether 15 runes is a hard OMNI-777 eligibility threshold, and exact reel trigger/result rules.
- Canonical source and full roster/version for the 14-Catalyst relay.
- Exact operational semantics of “L1 Bedrock energy”; current text treats it as a metaphor, not literal memory-energy transfer.
- Exact TOP-001 namespace ownership and REG-04 target file.
- Whether all 25 lattice points are targets, sweep coordinates, or candidate spatial cells; exact target/hit semantics.
- Combat resolver, collision, damage/effect, and world-state receipt contracts.
- Exact visual asset formats, sprite sheet dimensions, frame budgets, and mobile performance targets.
- Whether SBSM is the final name or remains a provisional architecture label.

## 14. Promotion gates

This design capture may be promoted only through separate, evidence-bearing steps:
1. Source reconciliation and registry collision check.
2. Reviewed functional skill contract and scene manifest schema.
3. Kotlin state-machine implementation in the appropriate non-kernel module.
4. Unit tests for state transitions, cancellation, partial results, alias lineage, and scene/resolver independence.
5. Integration tests for actual game resolver outcomes and world-state reconciliation.
6. Performance measurements on named devices.
7. Review and approval before updating canonical registry/index status.

**Current status remains DESIGN CAPTURE / PROPOSED.** No Kotlin runtime, SpriteGen, motion-comic engine, Bahamut asset, combat resolver, REG-04 mutation, or device validation is asserted by this document.

---

**Design axiom:** The skill is the capability. The scene is its manifestation. The world remembers what actually happened.

**Continuity axiom:** Capture first. Preserve context. Organize afterward. Verify before promoting.
