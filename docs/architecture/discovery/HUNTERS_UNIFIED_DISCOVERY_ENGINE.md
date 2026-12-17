# HUNTERS — Unified Discovery Engine Architecture

**Document ID:** HUNTERS-UDE-001  
**Version:** 0.1.0  
**Status:** PROPOSED ARCHITECTURE / DRAFT / HOLD  
**Authority effect:** NONE  
**Implementation status:** NOT IMPLEMENTED / NOT VERIFIED  
**Date:** 2026-12-14

> This document defines a provider-neutral discovery and correlation architecture for the Hunters workstream. It is a design proposal, not evidence that any provider integration, identity-resolution service, or data-collection workflow exists.

## 1. Placement and source lineage

The existing **PHS-001 Personal Hub System Specification** assigns contact, prospect, and people-discovery workflows to **Hunters**. PHS may display or link to a selected Hunter result, but must not become a second contact system of record. This document gives that existing boundary a dedicated architecture proposal; it does not move discovery ownership into PHS.

The proposed system coordinates three distinct provider roles:

1. **Spokeo** — candidate-discovery source to investigate.
2. **Melissa Personator Identity** — data-checking and identity-verification service, subject to license and permitted purpose.
3. **Apify** — approved extraction and orchestration platform whose Actor outputs are source observations, not identity truth.

The providers are not interchangeable and their outputs are not automatically independent evidence.

## 2. Goals and non-goals

### Goals

- Preserve the exact source, time, query context, provider product, and transformations for every observation.
- Correlate candidate records without silently merging people or converting a provider match into a fact.
- Represent agreement, disagreement, missing data, stale data, and uncertainty explicitly.
- Make collection purpose, authorization basis, source permissions, retention, and deletion constraints part of the request contract.
- Keep provider adapters replaceable and outside `kernel-core`.
- Make the first implementation slices deterministic and testable without live personal-data collection.

### Non-goals

- Cloning provider databases or building an unrestricted people-search index.
- Scraping websites, bypassing access controls, evading rate limits, or using undocumented/private endpoints.
- Inferring sensitive traits, family relationships, precise location histories, or other attributes unrelated to a documented permitted purpose.
- Treating public availability as permission for unrestricted collection or reuse.
- Automatically merging candidate identities or authorizing contact, financial, device, or other consequential actions.
- Storing provider credentials, raw personal records, or private correspondence in this repository.

## 3. Provider capability and admission matrix

Provider status is evaluated per product, endpoint, license, geography, and permitted purpose. A provider name alone is not an integration contract.

| Provider | Documented role | Current evidence boundary | Proposed admission |
|---|---|---|---|
| Spokeo | People-search/candidate discovery | No official developer/API contract was established in this review. Third-party indexed endpoint descriptions are not proof of a supported public API. | **HOLD / UNVERIFIED.** Do not build an automated adapter, scrape the site, or depend on undocumented endpoints. Revisit only with current official documentation or a written provider agreement and reviewed permitted-use terms. |
| Melissa Personator Identity | Check, Verify, and Screen actions | Official Melissa documentation describes Check as input-data validation, Verify as identity matching against reference data with result codes, and Screen as watchlist/sanctions screening. A Melissa license key is required. | **DOCUMENTED API / LICENSE REQUIRED.** Begin with narrow, purpose-bound Check/Verify use only after licensing, privacy review, and a valid authorization basis. Screen is excluded from the initial milestone and requires a separate legal/compliance decision. |
| Apify API v2 | Run Actors and retrieve structured datasets | Official documentation describes REST endpoints for Actor runs, run status, and dataset items; authenticated API access is required. | **DOCUMENTED PLATFORM API / ACTOR-SPECIFIC REVIEW REQUIRED.** Use only explicitly approved Actor IDs, source domains, input schemas, and output fields. An Actor result remains an observation and does not establish identity. |

### Provider-specific constraints

**Spokeo**
- Keep the adapter state `UNVERIFIED` until official API documentation or written integration authorization is obtained.
- Do not treat third-party endpoint catalogs, reverse-engineered snippets, or observed browser traffic as a supported API.
- Do not automate access through browser scraping or bulk collection as a substitute for a provider integration contract.

**Melissa**
- Preserve the distinction between Check, Verify, and Screen in the adapter interface and result model.
- Retain provider result codes and field-level outcomes verbatim; do not collapse them into a single Boolean such as `isVerified`.
- Do not send date of birth, national ID, or other high-risk identifiers in the initial milestone. Any expansion requires necessity, consent/authority, retention, and compliance review.
- Do not run watchlist, sanctions, PEP, or anti-terrorism screening as a generic people-search feature. Such screening is out of scope for the initial system.

**Apify**
- Maintain a reviewed Actor allowlist. Each Actor entry must declare its owner, version, source domains, permitted purpose, input/output schema, retention, rate limits, and review status.
- Reject arbitrary Actor IDs and arbitrary target URLs in production requests.
- Store run IDs, dataset IDs, timestamps, and output digests as provenance. Do not treat the platform's successful run status as validation of the collected content.
- Use the Authorization header for API tokens; never place secrets in source control, logs, dataset URLs, or user-visible output.

### Endpoint and response-shape map

This is an interface inventory, not permission to call the endpoints. Exact schemas remain versioned by provider documentation and, for Apify, by each Actor.

**Melissa Personator Identity**
- Base URL: `https://globalpersonator.melissadata.net`.
- Endpoint: `POST /v1/doContactVerify` (the reference also documents GET JSON).
- Request is JSON. The documented fields include `TransmissionReference`, `CustomerID`, `Actions`, `FullName`, `PhoneNumber`, `Email`, address fields, and country. The license credential is required.
- `Actions` distinguishes `check`, `verify`, and `screen`; Check is always performed. Verify returns record-level `KV*` result codes. Screen returns watchlist matches.
- Response is a JSON object with grouped `Name`, `Address`, `Email`, `Phone`, and `Identity` sections, plus service-level `TransactionID`, `TransmissionReference`, `Results`, and `Version`. Group sections carry their own `Results` codes. `Identity` can include `Confidence`, `Datasources`, and `Watchlists`; preserve these as provider-reported values and do not promote them to a system-wide identity grade.
- The documented `Privacy` option can redact address, email, name, phone, or all data elements while returning result codes. Prefer redacted output when the purpose needs only result codes. The `Consent` option defaults to `No`; set it to `Yes` only when the request's consent/authority record supports that assertion.
- Initial adapter scope remains Check/Verify only. Screen, watchlist data, date of birth, national ID, and account-number checks remain excluded pending separate review.

**Apify API v2**
- Run an approved Actor: `POST /v2/actors/{actorId}/runs`.
- Inspect the run: `GET /v2/actor-runs/{runId}`.
- Retrieve structured results: `GET /v2/datasets/{datasetId}/items`, using the `defaultDatasetId` returned by the run.
- The run response is generally a JSON object wrapped in `data`, with fields such as run `id`, `status`, `defaultDatasetId`, `defaultKeyValueStoreId`, and `defaultRequestQueueId`. Dataset-items responses are the Actor's raw item objects (or JSONL/CSV/XML/other selected format), not a universal identity schema.
- Actor-specific input/output schemas must be pinned to an Actor ID and version. Record the run ID, build ID, dataset ID, Actor version, timestamps, status, usage/cost limits, and raw output digest.
- Use documented `fields`/`omit` filters and pagination to minimize returned fields. Authenticate with a Bearer token in the Authorization header, not a query-string token.

**Spokeo**
- Endpoint inventory: **not available / not verified**. No official developer API contract or response schema was established in this review.
- No connector or parser should be designed from third-party endpoint descriptions. Until official documentation or a written provider agreement is available, Spokeo remains a blocked discovery lead rather than an automated adapter.

## 4. Proposed system flow

```text
REQUEST INTENT & PURPOSE
        |
        v
SCOPE / AUTHORIZATION / RETENTION GATE
        |
        v
PROVIDER CAPABILITY MANIFESTS
        |
        v
APPROVED PROVIDER ADAPTERS
        |
        v
IMMUTABLE SOURCE OBSERVATIONS
        |
        v
FIELD EXTRACTION + TRANSFORMATION LINEAGE
        |
        v
CANDIDATE CORRELATION GRAPH
        |
        v
CONFLICT / UNCERTAINTY REVIEW
        |
        v
PURPOSE-BOUND REVIEW DISPOSITION
        |
        v
AUDIT / RETENTION / DELETION CONTROLS
```

The discovery system ends at a purpose-bound research disposition. It does not issue permission to contact a person, access an account, move money, change a device, execute a procedure, or invoke a capability. Any consequential follow-on operation must pass its own independent authorization and enforcement chain.

Arcanium Chains / Royal Guard may be evaluated as the separate containment and enforcement boundary in a later integration design. This proposal does not claim that such a connection currently exists.

## 5. Core records and graph vocabulary

The first domain model should preserve source facts and correlation hypotheses as different record types.

### `DiscoveryRequest`

Required fields:
- `request_id`
- `requester_ref`
- `purpose_code` and human-readable purpose
- `scope` (subject or entity scope, geography, fields, and time window)
- `authorization_basis_ref` and consent/notice state where applicable;
- `admission_state` and `admission_review_ref` from the separate purpose/authorization review gate;
- `requested_item_count`, bounded by each provider manifest's `max_items_per_request`;
- `permitted_provider_refs`
- `retention_policy_ref`
- `created_at`, `expires_at`, and request status

A request without an admissible purpose, scope, retention rule, explicit `APPROVED_FOR_PURPOSE` admission state, and external review reference is rejected before provider dispatch. The local eligibility check verifies the presence and consistency of references only; it does not independently prove the underlying authorization or perform a provider call.

### `ProviderCapabilityManifest`

Required fields:
- provider and product identity, API/documentation revision, and adapter version;
- allowed operations and data categories;
- licensing/contract reference and permitted-use constraints;
- geographic coverage and known limitations;
- rate limits, cost controls, and timeout behavior;
- source domains or Actor IDs where applicable;
- retention/deletion requirements;
- operational status: `UNVERIFIED`, `DOCUMENTED`, `LICENSED`, `APPROVED_FOR_PURPOSE`, `SUSPENDED`, or `RETIRED`.

### `SourceObservation`

An immutable record of what a provider returned:
- provider/product and endpoint or Actor identity;
- provider request ID, Actor run ID, dataset ID, or equivalent source locator;
- request reference and purpose scope;
- observed/retrieved timestamps and source freshness;
- raw-payload digest and protected storage reference;
- schema/parser version and collection status;
- upstream lineage, if the provider discloses it.

Raw personal data must remain in a separately controlled, encrypted store with access logging and retention enforcement. The graph and ordinary logs should use opaque references and digests rather than duplicate raw personal records.

### `FieldObservation`

A field-level assertion retaining:
- exact provider field path and raw value or protected value reference;
- source-observation reference;
- provider result code and field status;
- capture timestamp and freshness;
- any transformation identifier, input digest, output digest, and transformation version.

Normalization, parsing, transliteration, formatting, and correction must create explicit derived observations. They must never overwrite the original value or conceal the transformation.

### `CorrelationAssessment`

A non-authoritative assessment connecting candidate records through typed evidence:
- candidate record references;
- exact-match, normalized-match, conflict, missing-field, or other declared comparison basis;
- source-observation and field-observation references;
- transformation IDs used;
- source-independence assessment and known shared upstream sources;
- unresolved questions and reviewer requirements.

Do not introduce an opaque global confidence score in the first release. If a score is proposed later, it requires a labeled evaluation corpus, calibration evidence, error analysis, explainability, and a documented decision threshold. A score must never silently become identity truth.

### `ReviewDisposition`

A review result is scoped to the request and purpose. Initial states:
- `UNRESOLVED`
- `POSSIBLE_MATCH`
- `CONFLICTING_EVIDENCE`
- `REQUIRES_HUMAN_REVIEW`
- `REVIEWED_FOR_DECLARED_PURPOSE`
- `REJECTED`
- `EXPIRED`

Avoid a global `VERIFIED_IDENTITY` flag. A review disposition records who reviewed what evidence, when, under which purpose and policy; it does not establish universal identity or grant downstream authority.

### Relationship vocabulary

Permitted initial edge types:
- `OBSERVED_IN`
- `HAS_FIELD_OBSERVATION`
- `SUPPORTS_CANDIDATE_MATCH`
- `CONTRADICTS_CANDIDATE_MATCH`
- `POSSIBLY_SAME_SUBJECT_AS`
- `DERIVED_FROM`
- `SHARES_UPSTREAM_SOURCE_WITH`
- `REQUIRES_REVIEW`
- `REVIEWED_FOR_PURPOSE`

Do not create an automatic `IS_SAME_AS` edge or merge records merely because names, photos, addresses, or contact fields resemble one another.

## 6. Correlation rules

1. Compare field observations, not flattened provider profiles.
2. Preserve exact values and source paths before any normalization.
3. Record every normalization or correction as a versioned transformation with its own provenance.
4. Treat missing values as missing, not as agreement.
5. Treat conflicting values as conflicts; do not select a preferred value without a documented rule and reviewer.
6. Track provider/upstream lineage so two services repeating the same upstream record are not counted as independent corroboration.
7. Keep time and freshness visible. A historical address or phone number is not automatically current.
8. Keep candidate identity, source record identity, and reviewer disposition separate.
9. Never infer family, household, employment, location, or sensitive attributes from incidental overlap.
10. No automatic identity merge, outreach, or consequential action is permitted in this milestone.

## 7. Privacy, security, and governance controls

Before a provider call:
- validate purpose, scope, legal/contractual basis, consent/notice requirements, and provider-specific permitted use;
- minimize the fields sent to the provider;
- reject out-of-scope fields and unapproved providers/Actors;
- enforce request budgets, rate limits, and time windows.

During and after collection:
- encrypt sensitive source payloads at rest and in transit;
- keep credentials in a secret manager and out of repository files, query strings, logs, and artifacts;
- restrict access by role and purpose; log reads, exports, and changes;
- enforce retention expiry and deletion/suppression workflows;
- propagate deletion or correction requests to controlled derived records where required;
- prevent personal data from entering public CI logs, test artifacts, crash reports, or documentation;
- expose source freshness, uncertainty, and provider limitations to every consumer.

Publicly accessible information is not, by itself, proof of permission for unrestricted collection, combination, retention, or reuse. Product counsel/compliance review is required before production use.

## 8. Implementation sequence

| Milestone | Deliverable | Exit condition |
|---|---|---|
| 0 — Provider capability review | Current official docs, licensing, permitted-use terms, data coverage, retention, and privacy review for each provider | Each provider/product has a reviewed capability manifest or remains explicitly blocked |
| 1 — Provider-neutral contracts | Request, manifest, observation, field provenance, correlation, and review records | Deterministic schema tests; no live provider calls |
| 2 — Correlation core | Exact/normalized comparisons, conflict preservation, source-independence links | Adversarial tests prove no silent merge, no loss of raw values, and no confidence inflation |
| 3 — Fixture adapters | Synthetic fixtures shaped from documented public schemas | Contract tests pass without credentials or real personal records |
| 4 — Melissa pilot | Narrow Check/Verify adapter under an approved license and purpose | Legal/privacy approval, field minimization, credential isolation, result-code preservation, deletion/retention controls |
| 5 — Apify pilot | Allowlisted Actor orchestration and dataset ingestion | Actor/source allowlist, documented permitted use, budgets, provenance, and output review |
| 6 — Spokeo decision | Written determination of supported integration route and permitted use | Official API documentation or written provider authorization; otherwise remain HOLD |

No milestone authorizes unrestricted people search. The first live pilot should use synthetic fixtures and/or first-party records with an explicit lawful basis and documented scope.

## 9. Repository and kernel boundaries

- The proposed Hunters service, provider adapters, persistence, and orchestration belong in external modules or services.
- Do not add HTTP clients, provider SDKs, credentials, database drivers, or personal-data models to `kernel-core`.
- The kernel may receive a typed, minimized evidence envelope through an established boundary, but it must not call providers or own raw personal data.
- Language/rune signatures may label or route a declared workflow; they do not authorize collection or provider access.
- Discovery results do not bypass the admission, authorization, execution, or evidence chain.

## 10. Acceptance criteria for the first engineering slice

- [ ] PHS remains the presentation surface; Hunters remains the discovery owner.
- [ ] Provider status is explicit and operation-specific.
- [ ] Spokeo remains blocked until official integration authority is established.
- [ ] Melissa Check/Verify/Screen are distinct; Screen is not in the initial scope.
- [ ] Apify Actors are allowlisted; arbitrary URLs and Actor IDs are rejected.
- [ ] Every observation has source, timestamp, query/run reference, payload digest, and schema version.
- [ ] Every derived field points to its source observation and transformation.
- [ ] Missing and conflicting evidence remain visible.
- [ ] Shared upstream lineage prevents false claims of independent corroboration.
- [ ] No automatic identity merge, global identity-verification flag, or consequential action is emitted.
- [ ] Purpose, retention, access, deletion, and audit controls are tested.
- [ ] No provider credentials or personal records appear in source control, logs, CI artifacts, or documentation.

## 11. Source references

**Existing repository source**
- `docs/PHS_PERSONAL_HUB_SYSTEM_SPECIFICATION.md` — sections 1, 6, and acceptance criterion 7 assign contact/prospect/people discovery to Hunters and keep PHS from duplicating the contact system of record.

**Provider documentation reviewed for this proposal**
- Melissa, [Personator Identity Reference Guide](https://docs.melissa.com/cloud-api/personator-identity/personator-identity-reference-guide.html) — `/v1/doContactVerify`, request parameters, grouped response fields, provider result codes, consent and response-redaction options.
- Melissa, [Personator Identity Quickstart](https://docs.melissa.com/cloud-api/personator-identity/personator-identity-quickstart.html) — supported verification fields and license-key prerequisite.
- Apify, [API v2 documentation](https://docs.apify.com/api/v2) — Actor run lifecycle, Bearer authentication, response envelope, and dataset retrieval.
- Apify, [Run Actor endpoint](https://docs.apify.com/api/v2/actors-runs-post) and [Get Actor run endpoint](https://docs.apify.com/api/v2/actor-run-get) — run response identifiers and default storage IDs.
- Apify, [Get dataset items endpoint](https://docs.apify.com/api/v2/dataset-items-get) — item formats, fields/omit filtering, and pagination.
- Apify, [Dataset storage documentation](https://docs.apify.com/storage/dataset) — dataset listing and item retrieval.

No official Spokeo developer/API specification was located in this review. Third-party API references remain unverified leads and are intentionally not used as an implementation contract.

---

**Disposition:** PROPOSED / DRAFT / HOLD. No provider integration, live collection, identity determination, authorization, execution, canonical promotion, or Stage 3 effect is claimed.
