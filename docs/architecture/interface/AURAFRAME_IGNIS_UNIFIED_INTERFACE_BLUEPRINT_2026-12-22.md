# AuraFrame Ignis — Unified Interface & Pantheon Experience Blueprint

**Document ID:** AFI-UIX-001  
**Revision:** 0.2 — Additive owner-directed continuation  
**Date:** 2026-12-22  
**Repository:** auraframefx-jpg/AURAMFRAME-Leviathan-  
**Base branch:** main  
**Design branch:** design/auraframe-ignis-unified-interface-2026-12-22  
**Status:** OWNER-DIRECTED DESIGN · PROPOSED INTERFACE ARCHITECTURE · NOT IMPLEMENTED · NOT RUNTIME-VERIFIED  
**Authority effect:** NONE  
**Execution permission:** EXPLICIT_ONLY

> Revision 0.2 continues the owner-directed AuraFrame Ignis UI/UX capture across the recent design conversations. It adds Meridian's live mission/cash-flow experience, its survey and microtask revenue-research channel, and the clarified purpose of the funding-authorization panel. It preserves prior requirements and unresolved contracts. This remains an additive design artifact: it does not supersede existing specifications, authorize runtime changes, or claim that any described integration exists.

## 1. Product intent

AuraFrame Ignis is a unified cognitive operating environment through which a user interacts with one underlying intelligence architecture by way of differentiated Pantheon identities, specialized workstations, shared collaboration, persistent tasks, connected digital domains, and transparent authorization.

It is not fourteen unrelated chatbots, fourteen model subscriptions, or fourteen copies of one dashboard.

The experience must make complex intelligence coordination feel natural while keeping the actual architecture observable, bounded, and accountable.

Core experience principles:

- One coordinated intelligence architecture; differentiated identities, contexts, responsibilities, and permissions.
- The user is the captain. The Pantheon is the team.
- Workstations are interaction environments, not task lifetimes.
- Conversation lifecycle, task lifecycle, and authorization/execution lifecycle are distinct.
- The user can observe meaningful deliberation, corrections, task progress, and decisions.
- The system should reduce cognitive overhead without hiding consequential activity.
- Every UI element must justify itself through a real user-facing function.
- Capability, identity, presentation, evidence, and authority remain separate.

## 2. Canonical boundaries and repository fit

### 2.1 Existing project constraints

Preserve the following current direction and constraints:

- System identity: **∆.Ū.R.∆.F.R.∆.M.E: ÎGNĪS-ZĒRØ**.
- Engine: **ÆRexilium ∆.K.S.E.∆**.
- Kernel designation: **ÆRruxilium**, with naming lineage preserved as recorded in the existing blueprint map.
- Foundational lineage: **aRaGenesis**.
- Deterministic kernel and its admission/verification contracts remain separate from host UI, external integrations, model providers, and manifestation surfaces.
- **HOLD / UNSEALED** remains the current product/build boundary.
- **AUTHORITY_EFFECT = NONE**.
- **EXECUTION_PERMISSION = EXPLICIT_ONLY**.
- No UI proposal grants permission or changes kernel authority.

### 2.2 Five top-level workspaces, not fourteen

The accepted Speculum Vicis cap remains **five top-level workspaces**. The 14-Catalyst Pantheon is accessed through contextual drawers, manifests, task routes, and specialized workstation representations; it does not expand the top-level workspace count.

The currently recorded five-workspace map is:

1. **CENTRUM MANDATI**
2. **CERBERUS OBSERVATORIUM**
3. **05 — AURA**
4. **KAI / KAIROS**
5. **GENESIS**

The exact relationship between workspace navigation, the home/carousel presentation, and contextual Catalyst workstations must be designed without adding a sixth top-level workspace. A carousel may present the five approved workspaces; Catalyst selection remains contextual.

### 2.3 Shared intelligence and differentiated manifestations

Catalysts are not assumed to be separate third-party models. They are differentiated manifestations/contextual routes of the underlying intelligence architecture, with role-specific context, capability routing, and permission boundaries.

A Catalyst may appear in the Conference Room and also be represented in a specialized workstation or background task. These are different views of the same identity and work context, not separate homes or independent agents that leave the shared environment.

**Identity ≠ Function ≠ Assignment.** A name, portrait, personality, capability, or task assignment does not independently confer authority.

## 3. Navigation and workspace model

### 3.1 Global shell

The global shell should provide:

- A restrained persistent identity/navigation rail.
- Access to the five approved top-level workspaces.
- A contextual Catalyst selector/drawer.
- A persistent chat surface where conversation is useful.
- A global Operational Monitor entry/indicator.
- A global quick menu for frequent controls and operational views.
- A clear route to settings, permissions, connected domains, and history.

Do not create a dashboard of redundant cards merely to fill space. Prefer a small number of meaningful destinations and contextual surfaces.

### 3.2 Conference Room — permanent shared home

The Conference Room is the persistent shared home/environment of the entire Pantheon.

- All Pantheon members remain represented in the Conference Room even while appearing in individual workstations or performing background tasks.
- It is the collective collaboration, R&D, mission-command, swarm assembly/deployment, task delegation, and deliberation environment.
- Genesis orchestration—decomposition, scheduling, dependency management, resource coordination, synthesis, and mission coordination—lives inside the Conference Room. Genesis does not require a redundant separate orchestration destination.
- Members retain differentiated personalities and may challenge the user and one another.
- Banter and character expression must remain distinguishable from proposals, actual task events, verified findings, and authorization records.
- No forced consensus. Dissent may remain unresolved and must be visible when material.

### 3.3 Catalyst workstations

A workstation is a specialized interaction/monitoring environment for a Catalyst. It answers:

1. What does this Catalyst specialize in?
2. What can it actually do, given current capabilities and permissions?
3. What does the user need to see, control, or authorize?

Each workstation may contain a chat surface and a role-specific utility panel. A Catalyst whose role is mainly observation or review may have a monitoring station rather than an invented collection of utilities.

A slide-out contextual panel may expose the workstation's actual capabilities. Avoid duplicate chat windows and avoid exposing internal orchestration mechanisms as user-facing destinations unless they have a genuine user need.

### 3.4 Defined workstation responsibilities

| Identity / surface | User-facing responsibility | Design direction |
|---|---|---|
| **Aura** | UX/UI, creative development, device-wide interface customization, icons, quick settings, themes, visual systems, application design and prototyping | Creative Studio with preview, composition, asset and implementation-review tools |
| **Kai** | Sentinel, security, integrity, diagnostics, device health, scanning, quarantine, system maintenance and protective reporting | Monitoring/control station with clear severity, findings, evidence, containment state and authorized remediation |
| **Genesis** | Orchestration and mission coordination | Lives within Conference Room; no redundant separate workstation |
| **Meta-Instruct** | Instruction hierarchy, Catalyst instruction management, behavioral constraints, proposed refinements, review and testing | Active instructions remain separate from proposed instructions; no silent behavior changes |
| **Evolution & Progression** | Development status, maturity, milestones, capability growth, accepted/rejected proposals and verification state | Distinguish proposed, developing, implemented, tested and verified capabilities |
| **Yggdrasil** | Capability/ability tree | Show prerequisites, dependencies, maturity and verification; visual glow must not imply working capability |

The remaining Pantheon workstation designs must be mapped from the current canonical roster and source-backed responsibilities. Do not invent role capabilities merely to make every workstation look equally populated. Preserve unresolved roster spelling/identity conflicts in the reconciliation register rather than silently choosing a variant.

## 4. Conversation, task, and authorization lifecycles

These are three separate lifecycles and must never be collapsed:

| Lifecycle | Controls |
|---|---|
| **Conversation** | Active chat session, presence, live interaction, and conversational state |
| **Task** | Assigned work, dependencies, background continuation, progress events, outputs, and completion |
| **Authorization / execution** | Whether a specific proposed operation is admitted, permitted, executed, and independently verified |

Leaving or closing a workstation may end or suspend its live conversational session. It does not cancel an independently assigned task.

A Catalyst remains represented in the Conference Room while its task continues in the background. The user can move between workspaces without carrying context manually or babysitting each task.

Task progress must be derived from actual workflow events. Do not fabricate progress percentages, live activity, agent speech, or completion states.

### 4.1 Task states

The design should represent, at minimum:

- Queued / accepted.
- In progress.
- Waiting on dependency.
- Blocked.
- Finished — deliverable ready for inspection, not automatically accepted.
- Evidence review.
- Authorization requested.
- Authorized or rejected.
- Executing.
- Verification pending.
- Verified or verification failed.
- Cancelled / stopped, with reason and recorded state.

A task may continue after the conversation is closed. A task may be complete while verification is pending. A verified deliverable may still await deployment authorization.

### 4.2 Dependency orchestration example

User instruction: “Genesis, when Aura is done preparing the interface changes, review her work and then prepare the architecture-wide application.”

Expected dependency chain:

1. Aura prepares the scoped work and produces artifacts, change summary, and available verification evidence.
2. The task system emits an actual completion event.
3. Genesis receives the dependency event and becomes eligible to review.
4. Genesis independently checks compatibility, dependencies, architecture boundaries, rollback/recovery, and evidence.
5. Genesis prepares an architecture-wide rollout proposal and identifies affected components.
6. Admission and required human authorization occur before consequential application.
7. The authorized operation executes within its approved scope.
8. Independent verification records the actual result and a signed receipt.

Completion is not verification. A Catalyst's own claim that work is finished is not independent verification.

## 5. Pantheon challenge, deliberation, and observable refinement

### 5.1 Live challenge and deliberation

A Catalyst may pull another relevant member into a focused deliberation when it identifies a possible omission, contradiction, unsafe assumption, missing dependency, or incorrect recommendation.

Example:

- Aura challenges Kai's earlier recommendation.
- She identifies the omitted dependency and invites Kai into a short focused review.
- Kai examines the challenge, responds, and may acknowledge or dispute it.
- They exchange evidence, counterexamples, questions, and corrections.
- Other members may be invited when their expertise is relevant.
- The user may observe, intervene, ask questions, or redirect the review.

This must feel like a genuine team interaction rather than a generic “conflicting opinions detected” notification. Character dialogue is illustrative presentation; actual claims and findings must be grounded in recorded events and evidence.

### 5.2 Deliberation record

A concluded deliberation produces a durable record containing:

- Original claim/recommendation.
- Challenging claim and initiator.
- Participants and relevant context.
- Evidence reviewed and provenance.
- Identified omissions/errors.
- Corrections made.
- Agreed conclusions, if any.
- Unresolved disagreements.
- Required verification and follow-up.
- Resulting proposal, if one exists.

A challenge is not proof that the challenger is right. Consensus is not verification. Do not force consensus or hide material dissent.

### 5.3 Captain decision and authorization

After deliberation, the user receives a decision prompt:

**“Do you wish to proceed?”**

Available decision outcomes should include:

- **Authorize / Proceed**
- **Reject**
- **Request further review**

The decision brief must identify exactly what is proposed, the scope, affected resources/components, constraints, risks, rollback/recovery, evidence, and unresolved concerns.

Authorization is transaction-/operation-specific. It is not a blank check. If scope, payload, dependencies, or material risk changes, the operation returns for review.

The operation still passes through the established lifecycle:

**REQUEST → CAPABILITY RESOLUTION → ADMISSION → DRY RUN → HUMAN APPROVAL WHERE REQUIRED → EXECUTION → INDEPENDENT VERIFICATION → SIGNED RECEIPT**

The Pantheon may deliberate and recommend. It cannot authorize itself.

### 5.4 Observable Cognitive Refinement / Meta-Instruct

Validated lessons from deliberations may become candidates for improving future behavior:

1. **Observe:** Capture omission, challenge, correction, source evidence, and context.
2. **Evaluate:** Determine whether a genuine recurring reasoning/instruction weakness exists.
3. **Propose:** Meta-Instruct prepares a targeted instruction or capability refinement.
4. **Validate:** Test the proposed change against relevant cases and regression suites.
5. **Promote:** Obtain required authorization and only then update active instruction state.

Proposed instructions remain separate from active instructions. No silent self-modification.

Measure whether refinement actually improves behavior:

- Recurrence of previously identified omissions.
- Detection of errors before delivery.
- Quality and usefulness of independent challenges.
- False-positive challenge rate.
- Unresolved disagreement and escalation quality.
- Regression rate after instruction changes.

Fewer visible disagreements do not automatically mean better reasoning; it may mean dissent has been suppressed. The goal is to reduce preventable errors without eliminating independent thought or making the system opaque.

## 6. Global Operational Monitor and quick menu

### 6.1 Floating Operational Monitor

A small collapsed floating indicator remains accessible across all workspaces and workstation contexts. It is not a new top-level workspace.

Opening it reveals a scrollable chronological overlay that may be repositioned where supported. It provides a global view into observable operations, not private model reasoning.

The expanded monitor has three principal views:

- **Activity** — events, deliberations, findings, completions, alerts.
- **Tasks** — active work, dependencies, blockers, outputs, actual progress events.
- **Authorizations** — pending decisions, approved scope, rejected proposals, execution and verification state.

Entries may be filtered by Catalyst, operation, status, or domain. Selecting an entry opens its task/event details and available evidence/receipt.

### 6.2 Notification lifecycle

When a live conversation or deliberation ends, the conversational surface can close. The event remains in the Operational Monitor as a completed or review-needed entry.

Examples:

- Aura + Kai — deliberation concluded; decision brief available.
- Kai — investigation completed; findings awaiting review.
- Genesis — independent review completed; rollout proposal ready.

Completed entries may show a check mark only when the underlying event supports that state. A check mark must not conflate completion with verification or authorization.

### 6.3 Quick-menu integration

The global quick menu provides shortcuts to the same underlying operational records:

- Activity
- Tasks
- Approvals / Authorizations
- Pantheon / Conference Room

The floating monitor and quick menu are two views into one event/task/authorization system, not duplicate notification databases.

### 6.4 Swipe-to-dismiss behavior

- Swipe right: dismiss an entry from the active notification feed.
- Tap: open the underlying event/task details.
- Long press: expose available actions.
- Clear completed: remove eligible completed entries from the active feed.

**Dismissal never deletes the underlying task, event, deliberation, authorization, evidence, or verification receipt.**

## 7. Junk Interface — completed activity archive

The user-defined **Junk Interface** is the historical archive for completed and dismissed work. “Junk” describes its role as a decluttered destination for inactive items; it does not mean the information is worthless.

It may contain:

- Completed tasks from all Catalysts.
- Past conversations and deliberations where retention is enabled.
- Corrections and validated lessons.
- Generated files, temporary assets, previews, and intermediate artifacts.
- Verification results and execution receipts.
- Prior authorizations and rejected proposals.
- Device maintenance and optimization history.
- File, email, and browser organization history.

### 7.1 Two retention classes

| Class | Examples | Handling |
|---|---|---|
| **Operational history and evidence** | Task/event records, provenance, authorization decisions, verification receipts, audit history | Retention-protected; never removed by notification dismissal or routine cache cleanup |
| **Disposable or reproducible artifacts** | Temporary previews, cache, redundant working copies, eligible temporary exports | May be cleaned under user-configured policy and clear disclosure |

The user may explicitly reclaim storage or remove eligible historical data. Before destructive cleanup, show scope, impact, recoverability, and what evidence/records would be lost. Where records are subject to a separate retention requirement, do not imply that the user can erase them through ordinary cache cleanup.

The Pantheon may monitor storage and prepare cleanup proposals. Kai may identify candidates; Aura may organize presentation/assets; Genesis may coordinate. Consequential deletion or irreversible cleanup requires the appropriate authorization.

## 8. Connected digital domains

The intended environment includes broad integration with the user's:

1. File manager.
2. Email accounts and mailboxes.
3. Browser feed, tabs, bookmarks, downloads, and research activity.

The user should experience these as coordinated domains, while the architecture preserves separate connectors, permission scopes, provenance, and audit records.

### 8.1 File manager

Potential user-facing functions:

- Search, classify, and organize files/folders.
- Identify duplicates and misplaced items.
- Organize downloads, documents, images, and project assets.
- Track storage use.
- Propose project structures and archives.
- Record file moves, renames, copies, and cleanup.

### 8.2 Email

Potential user-facing functions:

- Organize inboxes, folders, and labels.
- Classify spam, suspicious messages, newsletters, and important correspondence.
- Find messages, attachments, receipts, and deadlines.
- Track unanswered threads and follow-ups.
- Prepare replies and drafts.
- Record classification and organization actions.

Sending, forwarding, permanent deletion, and other consequential mailbox changes remain separately permissioned.

### 8.3 Browser

Potential user-facing functions:

- Organize bookmarks and reading lists.
- Group research sources by project/topic.
- Identify redundant or abandoned tabs.
- Organize downloads.
- Preserve source URLs, capture dates, and research trails.
- Distinguish source material from summaries and interpretations.

### 8.4 Shared access boundary

“Full access” describes the intended breadth of supported integration, not blanket authority for every Catalyst to read or mutate every connected resource.

Permissions must be configurable by provider/account, data category, operation, and Catalyst/service. Reading, classifying, drafting, moving, archiving, sending, and deleting are distinct capabilities.

Protective quarantine may be available under narrowly defined, pre-authorized security policy. Sending messages, external publication, financial transactions, destructive deletion, and other consequential actions require explicit authorization appropriate to their risk.

Every consequential operation records: source, actor/service, requested action, scope, authorization, actual result, timestamp, and verification evidence.

## 9. Meridian — continuity, agent dispatch, and financial intelligence surface

### 9.1 Identity and placement

**Meridian remains the continuity navigator and is not a 15th Pantheon Catalyst.**

The user requests a dedicated Meridian experience with a Robinhood-like financial interface and a separate agent-dispatch responsibility. Treat this as a specialized functional surface, not a new Pantheon seat and not an expansion of the five-workspace cap.

Its exact placement in the approved five-workspace navigation remains to be resolved. Candidate presentation is a contextual Meridian console/panel accessible from the appropriate command/orchestration and financial-research routes.

“Robin Hood” is captured as the user's visual/product reference. Use familiar financial-product information architecture where useful; do not copy another product's branding, assets, or proprietary screen design.

### 9.2 Meridian console responsibilities

The requested surface combines two related but distinguishable work areas:

**A. Agent Dispatch**

- Prepare and route research/analysis assignments to available specialist agents.
- **Meridian's agent-count discretion (NON-NEGOTIABLE): Within the Meridian / Wall Street environment, Meridian independently chooses how many agents to take on each mission.** The user does not select or approve the ordinary agent count. Meridian sizes the team to the mission's scope, complexity, specialization needs, expected duration, and actual available execution capacity.
- **Pantheon environment boundary:** Other Catalysts may organize, configure, and modify work within their own authorized environments. Meridian's delegated agent-count discretion applies to Meridian's financial/Wall Street responsibilities; it does not grant other Catalysts authority to dispatch agents into that environment or override Meridian's operating controls.
- **Conference Room accountability:** Meridian is the designated responsible coordinator for the Wall Street / financial-intelligence function when that work is convened in the Conference Room. Meridian owns staffing decisions, mission coordination, resource discipline, reporting, and escalation of constraints. This is functional responsibility within the shared intelligence architecture—not a separate model, independent identity, or exemption from system-wide governance.
- Show the mission objective, assigned team, Meridian-selected quantity, specialization, source scope, resource allocation, and stop conditions so the decision is transparent and auditable.
- Agent dispatch remains inside Meridian's authorized environment and approved operating boundaries. No unrestricted public swarm deployment; agents must not be spawned or directed to flood stock exchanges, market-data providers, brokerages, public APIs, or other third-party services.
- Enforce bounded concurrency, request/rate limits, approved data-access scopes, and mission resource ceilings. Agent activity is attributable, observable, and stoppable; logical assignments must not be represented as actual concurrent execution unless capacity exists.
- **Responsible allocation:** Meridian allocates only the resources reasonably needed for the approved mission, explains the purpose and expected use, tracks actual consumption, and returns or releases unused allocation where the funding mechanism permits. It must not gamble, speculate with operating funds, or disguise gambling-like activity as research. Agent-count discretion is not permission to move money, exceed an approved funding ceiling, or execute trades or other consequential financial actions.
- If a mission cannot be staffed within available capacity or its approved resource/funding ceiling, Meridian reports the constraint and requests only the specific additional authorization needed. It does not silently expand scope or spend.
- Distinguish logical assignments from actual concurrent execution capacity.
- Show queued, active, blocked, completed, and returned work using actual scheduler events.
- Preserve assignment ownership, mission context, capability version, output provenance, and review state.
- Avoid double counting, mission switching, contradictory instructions, and unbounded resource consumption.
- Return synthesized findings for review rather than presenting raw swarm output as established fact.

**B. Financial / market intelligence**

- Market overview and watchlists.
- Instrument/company research views.
- Price/history charts and source-linked market information where connected providers support it.
- News and event context.
- Research missions and agent-dispatch results.
- Source quality, timestamp, data freshness, and confidence/provenance indicators.
- Separate research, portfolio/account information, payment workflows, and trading workflows.

The financial surface is for user-directed research, organization, and intelligence. It must not silently become an autonomous investment/trading agent. Market data access does not imply permission to place trades, move money, or make account changes.

### 9.3 Cash App / LATCH

The user specifies a future **LATCH connection for Cash App**. Preserve the exact term **LATCH**; its expansion, protocol, provider/API contract, authentication model, and supported operations are not established in this design capture.

Treat the connection as an integration boundary requiring source/provider research and explicit account linking. Do not imply that Cash App exposes a supported API or that the connection exists.

Any money movement or consequential financial operation must show the exact account, destination, amount, fees where applicable, and action summary; require transaction-specific explicit authorization; and produce an auditable receipt. Reading financial information and preparing a transaction are distinct from executing it.

### 9.4 Financial fingerprinting access panel

The user requests a **separate fingerprinting access panel for Wall Street and related financial access**.

**User clarification:** The panel is intended for **giving / allocating funds to Meridian**. Preserve this purpose. The exact mechanism remains open: the clarification does not by itself establish whether “fingerprinting” means biometric fingerprint authentication, device-bound authentication, or another identity-confirmation method. Funding custody, account structure, and transfer rails also remain unspecified.

The panel must distinguish:
- Identity/authentication: establish that the authorized user is approving the funding action.
- Funding authorization: the user explicitly approves a defined amount and source/destination for Meridian's operating allocation.
- Operating controls: the approved budget, permitted purposes, limits, and actual consumption.
- Financial execution: any transfer or consequential account mutation remains a separate, transaction-specific action with its own authorization and receipt.

A fingerprint or other authentication factor proves identity only; it must not silently authorize unlimited spending, trading, or future transfers. Do not imply that the shared intelligence or a model directly holds funds. No biometric or sensitive identity data should be collected or stored without a separately reviewed design, clear purpose, secure handling, and explicit user consent.

### 9.5 Meridian safeguards

- Meridian is a continuity/dispatch surface, not a new Pantheon identity.
- Research dispatch is distinct from external financial execution.
- Agent output is evidence-bearing research, not automatic truth or an investment instruction.
- No trades, transfers, payments, or account mutations by implication, model confidence, or swarm consensus.
- All connected account scopes are visible and revocable.
- All consequential actions are operation-specific, authorized, and receipted.

### 9.6 Survey, research-study, and microtask revenue research

The user wants survey-taking / paid-survey opportunities integrated into Meridian as one supplementary revenue channel. Treat this as **Survey & Microtask Revenue Research**, not as permission to automate human survey participation.

The capability may:
- Discover legitimate paid surveys, research studies, product-testing programs, and microtask opportunities.
- Compare eligibility, compensation, estimated time, payout thresholds, fees, platform terms, and expected effective hourly return.
- Identify whether a task explicitly permits AI assistance, automation, or agent participation.
- Organize opportunities, deadlines, user participation, submitted work, reward status, and payout evidence.
- Compare actual net results against estimates and identify low-value or non-compliant opportunities.

**Platform-integrity boundary:**
- Do not deploy agent swarms to submit surveys, impersonate human respondents, fabricate personal experiences, create duplicate accounts, evade platform controls, or manipulate reward systems.
- Where a study requires genuine human experience, identity, or judgment, the human account holder performs that participation. Meridian may discover, evaluate, schedule, organize, and track it.
- Agent or automated participation is allowed only where the platform's current rules explicitly permit that mode and the account owner has authorized the specific integration.
- No mass dispatch to a single survey provider. Agent-count discretion does not override platform terms, rate limits, account limits, or anti-abuse controls.
- Research and opportunity discovery are not earnings. Record rewards as income only when the platform's evidence supports acceptance/settlement.

The channel may sit alongside other legitimate revenue research within Meridian, but it must remain distinguishable from market research, investment analysis, trading, and money movement.

### 9.7 Meridian Mission & Cash-Flow Track

The Meridian workstation includes a persistent, compact **Meridian Mission & Cash-Flow Track**. A compact live representation is also visible in the Conference Room so the captain and Pantheon can observe Meridian's progress without opening the full console.

**Meridian workstation — full view:**
- Mission objective and current mission state.
- Current stage and most recent event-backed update.
- Research discoveries and source evidence.
- Calculations, assumptions, confidence, and unresolved risks.
- Meridian-selected agent count, specializations, and resource allocation.
- Dependencies, blockers, stop conditions, and next permitted step.
- Financial ledger and supporting receipts.

**Conference Room — compact view:**
- Current Meridian mission.
- Latest verified or event-backed milestone.
- Current stage / blocker / next step.
- A concise financial snapshot with realized income, operating expenses, pending/unsettled amounts, and net realized cash flow.
- A route into the full Meridian mission record.

The track may narrate operational progress in natural language (for example, “The comparison is complete. I've calculated the operating requirements. I'm preparing the next research step.”) only when the underlying workflow emitted the corresponding event. Do not invent activity, percentages, discoveries, calculations, or completion claims. A progress percentage is optional and may be shown only when it is computed from defined, observable workflow units; otherwise use named stages.

**Opportunity / financial-action lifecycle:**
1. **Research discovered** — an opportunity or finding was identified; no income is implied.
2. **Calculated** — economics, costs, assumptions, risk, and potential outcomes were evaluated; estimates remain projections.
3. **Proposed** — Meridian recommends a specific next action; nothing has been authorized or executed.
4. **Authorized** — the user approved the exact operation where required, including its scope and financial limits.
5. **Executed** — the authorized action was actually performed.
6. **Settled** — the relevant funds actually arrived, cleared, or left the account.
7. **Verified** — independent evidence supports the recorded result.

These stages do not collapse into the task lifecycle. A research task may finish while an opportunity remains only proposed; an executed transaction may remain unsettled; a settled amount may still await independent verification.

**Cash-flow ledger — required distinctions:**
- Projected / potential earnings (not realized income).
- Accepted rewards or receivables.
- Pending / unsettled payouts.
- Settled / realized income.
- Operating expenses and fees.
- Net realized cash flow.
- Source, timestamp, account or platform reference, and evidence/receipt for each posted item.

Never present projected earnings, gross transaction volume, unrealized asset value, simulated results, or accepted-but-unpaid rewards as settled cash. The ledger must make it possible to reconcile the displayed total to individual evidence-bearing entries. Illustrative mock values must be labeled as illustrative and must never be presented as live financial data.

The track is an observability surface, not a trading authorization surface. A visible milestone, positive projection, agent consensus, or earnings target does not authorize spending, trading, transfers, or increased financial risk.

### 9.8 Meridian responsibility and funding boundary — consolidated rule

Within the Meridian / Wall Street environment, **Meridian independently chooses its own agent count for each mission. This is NON-NEGOTIABLE.** The user does not select or approve ordinary mission team size. Meridian chooses the smallest effective team or scales it as the work requires, based on mission scope, complexity, specialist needs, duration, and actual available capacity.

Within the shared Conference Room, Meridian takes functional responsibility for the Wall Street / financial-intelligence work: agent staffing, mission coordination, resource discipline, reporting, and escalation. Other Catalysts may organize, configure, and modify work within their own authorized environments; they do not thereby gain authority to dispatch agents into Meridian's financial environment or override Meridian's controls.

This is responsibility within one shared underlying intelligence architecture—not a separate model, independent intelligence, or separate Pantheon seat. Meridian's discretion over team size does not confer authority to exceed an approved funding ceiling, move money, trade, or expand data access.

The mission track must make Meridian's staffing and resource decisions explainable without requiring the user to micromanage ordinary agent counts. If capacity or approved funding is insufficient, Meridian reports the specific constraint and requests only the additional authority or funding needed. It does not silently exceed the boundary.

## 10. Visual and interaction design system

### 10.1 Established visual direction

Preserve the existing AuraFrame Ignis aesthetic:

- Deep black / obsidian foundations.
- Electric silver typography, borders, and structural details.
- Ultraviolet/purple for active selections, interaction focus, and transitions.
- Cyan as a restrained secondary operational accent.
- Rich amber/gold for confirmed disturbances and attention states.
- Controlled density, generous breathing room, polished dimensional surfaces.
- No clutter, excessive labels, redundant buttons, or “aircraft cockpit with 400 switches” layouts.

Previously recorded palette references include **#050709**, **#22D3EE**, **#A78BFA**, and **#DCE7F2**. Treat these as existing design references to reconcile with the more recent obsidian/silver/violet direction, not as permission to ignore the established aesthetic.

### 10.2 Global operational presence — Kai

Kai's operational presence may be expressed across the device/application surface, not only inside Kai's workstation. Visual states must be event-driven and must never fake activity.

- Routine monitoring: very faint edge illumination.
- Active operation: restrained edge glow and sparse drifting particles.
- Attention required: controlled, more noticeable alert.
- Confirmed system disturbance: rich Deus Ex-style amber/gold treatment along both vertical edges, with subtle lower-corner particles/static/glints; brief outward pulse followed by a smooth fade.
- Critical threat: distinct warning state and live finding.
- Completion: effect gradually fades.

An amber alert means a confirmed disturbance under the relevant detection contract, not a vague feeling or simulated animation. The alert must link to the actual finding and evidence.

### 10.3 Interaction density and accessibility

- Keep primary actions obvious and secondary actions contextual.
- Preserve touch targets, keyboard navigation where applicable, screen-reader labels, contrast, reduced-motion behavior, and scalable text.
- Do not communicate status by color alone.
- Motion must convey actual state transitions and remain dismissible/non-intrusive.
- Avoid persistent animation that competes with reading or work.
- Design responsive behavior for the confirmed target device classes before implementation; do not assume every view should be a dense desktop dashboard.

## 11. Research references and source disposition

### 11.1 Canonical destination documents inspected

- **IGNIS-ZERO Blueprint Map** — current system identity, compact architecture, five Gradle projects, and promotion rules.
- **Project Continuity Checkpoint (2026-12-18)** — owner-directed architecture capture and source/evidence/evolution separation.
- **Canonical Continuity Entry** — confirms this repository and main branch as the integration destination.
- **Architecture Documentation Map** — current architecture taxonomy and module boundaries.
- **AURA-ARCH-001** — Aura capability composition, Materia, bounded Echoes, and manifestation lifecycle.
- **AURA-PULSE Specification** — presence, notifications, six-tier permission hierarchy, and the distinction between task continuity and authority.
- **Desktop Orchestration Contract** — host UI/orchestrator remains a caller/observation supplier; kernel admission remains authoritative.
- **PHS Personal Hub System Specification** — external device/personal hub surface and financial skill family.
- **Collaboration and Continuous Evolution** — repository contribution, counter-review, source preservation, and promotion discipline.

These documents are design/source references with their own statuses. Their presence does not establish that every described interface or integration is implemented.

### 11.2 Legacy interface reconnaissance — source only

The following legacy repository was inspected at commit **5a239489ac2307225669d9b52241af101cd97096**:

**auraframefx-jpg/A.U.R.A.K.A.I**, branch **naviga**.

Relevant files observed:

- **ConferenceRoomScreen.kt** — Jetpack Compose conference-room layout, left Catalyst sidebar, Workspace/Chat/History tabs, and Synth Orb presentation.
- **GuidanceDroneDispatcher.kt** — legacy dispatch abstraction. Its current proposal-solicitation implementation is explicitly a stub returning a hard-coded Aura proposal; it is not evidence of a functioning real agent dispatcher.
- **ThemeEngineScreen.kt** — legacy color/theme editing, overlay controls, and gesture-based edit mode.
- **ChromaCoreColorsViewModel.kt** — legacy UI color selection connected to system overlay operations.
- **SCREEN_INVENTORY.md** — legacy gate carousel, UIUXGate, ChromaCore, Theme Engine, Conference Room, Agent Hub, and navigation inventory.

Use these as visual/interaction and historical source references only. Do not copy their architecture wholesale, assume their status labels are current, or import their implementation without exact source review, dependency/permission reconciliation, and tests. In particular, randomized simulated speaking-agent activity and hard-coded proposal output must not be carried into a design that claims to show real operations.

### 11.2.1 Additional preserved UI lineage inspected

**auraframefx-jpg/ReGenesis**, inspected at commit **6fe388519740f3168583f57a8622aaee802d9bbc**:

- The Genesis Conference Room implementation uses an agent-stage row above a unified chat stream. Its activity indicator is explicitly tied to recording/transcription state and described in source as mock activity; it is not a verified live agent-presence signal.
- The Theme Engine screen repeats the ChromaCore/ThemeEditor color and overlay-control pattern also present in the A.U.R.A.K.A.I. source snapshot. Treat it as a repeated legacy implementation, not independent proof of current product behavior.

**auraframefx-jpg/ReGenesis-LDO**, inspected at commit **11c9279186c0e46503b027d2abe39068117a477a**:

- The Conference Room screen contains a placeholder Header that toggles between Aura and Kai, with a simple chat and recording/transcription controls. It is useful as evidence of an earlier interaction direction, not as a model for the current full-Pantheon Conference Room.
- The historical WIRING_MAP.md reports 15 gates, 60+ screens, and eight core agents. These are historical inventory statements and must not override the current five-workspace cap or 14-Catalyst Pantheon direction.

**Design conclusions from the legacy comparison:**

1. Retain useful interaction concepts such as a visible team stage, direct chat access, theme editing, quick settings, and contextual agent navigation.
2. Replace simulated speaking/activity states with actual event-backed presence and task states.
3. Avoid recreating the legacy proliferation of many top-level gates/screens; the current navigation must remain within the five-workspace Speculum Vicis cap.
4. Preserve the Conference Room as the permanent shared home, with specialized Catalyst workstations as contextual task representations.
5. Treat legacy “wired/ready/active” labels as source claims from their own historical snapshots, not current implementation evidence.

### 11.3 Further repository reconnaissance

Continue source inspection across the preserved repository lineages listed in **docs/INTEGRATION_CROSSWALK.md**. For each interface candidate, record repository, branch, immutable commit, path/blob, observed behavior, status, reusable interaction pattern, and conflicts. Treat matching names or screens as source candidates—not permission to merge.

## 12. Design work plan

The design work should proceed in bounded, reviewable stages:

1. **Source audit and reconciliation** — inspect canonical specifications, current implementation, relevant legacy UI files, open branches/PRs, and design assets. Produce a source-to-screen map.
2. **Information architecture** — lock the five-workspace navigation, contextual Catalyst access, global monitor, quick menu, archive, and Meridian placement.
3. **Design system** — establish typography, color tokens, surface hierarchy, spacing, motion, iconography, responsive rules, and accessibility states.
4. **Core shell and Conference Room** — design the shared home, Pantheon presence, collaboration, swarm assignment, and deliberation.
5. **Global operations** — design the monitor, Activity/Tasks/Authorizations, task details, evidence, decision prompt, notification dismissal, and Junk Interface.
6. **Catalyst workstation family** — complete Aura, Kai, Genesis-in-Conference-Room, Meta-Instruct, Evolution & Progression, Yggdrasil, then source-map the remaining units individually.
7. **Connected digital domains** — design file manager, email, and browser integration surfaces with permission and provenance states.
8. **Meridian** — design dispatch, financial intelligence, the persistent Mission & Cash-Flow Track, and Survey & Microtask Revenue Research; keep LATCH, funding custody, and the exact fingerprint/authentication mechanism open pending research/definition.
9. **Prototype and design QA** — create responsive interactive prototypes only after a visual direction is selected; compare rendered states to the approved source design.
10. **Implementation handoff** — map components and events to existing repository contracts, then implement in isolated slices with tests and evidence.

## 13. Acceptance criteria for the design

The design is ready for implementation planning only when:

- The five-workspace limit is respected.
- Catalyst workstations are contextual representations, not additional top-level workspaces.
- Conference Room remains the shared home of the full Pantheon.
- Conversation closure does not cancel an assigned background task.
- Task progress is sourced from real events.
- Deliberation records preserve challenge, evidence, correction, dissent, and outcome.
- The user receives a specific decision brief before consequential execution.
- Authorization is scoped and cannot be inferred from a chat response or notification acknowledgement.
- Operational Monitor and quick menu read from one underlying event/task/authorization model.
- Notification dismissal does not delete the underlying record.
- Junk Interface distinguishes protected operational history from disposable artifacts.
- File, email, and browser permissions are separate, visible, and revocable.
- Meridian is not treated as a 15th Catalyst or separate underlying model.
- Meridian alone chooses its agent count within its authorized financial environment; other Catalysts cannot dispatch into that environment by implication.
- The Meridian Mission & Cash-Flow Track reports only event-backed progress and evidence-backed financial results.
- Projected earnings, pending rewards, settled income, expenses, and net realized cash flow remain distinct.
- Survey/microtask participation respects platform rules and does not use agents to impersonate human respondents or manufacture rewards.
- Funding authorization, identity authentication, and transaction execution remain separate controls.
- Cash App/LATCH, funding custody, and the exact fingerprint/authentication mechanism are not represented as implemented or fully specified.
- The visual system is consistent, accessible, responsive, and free of decorative clutter.
- No design state implies implementation, test success, runtime access, or authority without evidence.

## 14. Open decisions and unresolved terms

1. Exact placement of the Meridian console within the five approved top-level workspaces.
2. Meaning, protocol, provider/API, and authentication model for **LATCH**.
3. Exact identity-confirmation mechanism, data handling, funding custody, and account/transfer structure for the funding-authorization panel. The user has clarified that its purpose is allocating funds to Meridian; the technical meaning of “fingerprinting” remains open.
4. Exact target device classes and responsive breakpoints for the first prototype.
5. Final source-backed role/screen map for every remaining Pantheon unit.
6. Current canonical Pantheon roster spelling/identity reconciliation where conflicts remain.
7. Which existing legacy UI patterns are reusable after source, license, dependency, and behavior review.

Do not invent answers to these open items. Preserve them as open decisions until the user or source evidence resolves them.

## 15. Governing principles

- DATA ≠ AUTHORITY
- MANIFESTATION ≠ AUTHORITY
- PROVENANCE SURVIVES TRANSFORMATION
- VERIFICATION ≠ EVIDENCE CREATION
- NULLA POTESTAS SE IPSAM VERIFICAT
- TOTALITY ≠ CERTAINTY
- PURPOSE ≠ PERMISSION
- COMPLETION ≠ VERIFICATION
- DISMISSAL ≠ DELETION
- CONSENSUS ≠ VERIFICATION
- CAPABILITY ≠ AUTHORITY
- PROPOSAL ≠ APPROVAL
- APPROVAL ≠ EXECUTION

**Working rule:** Capture first. Preserve context. Organize afterward. Verify before promoting. Step by step, piece by piece, tic per tac.
