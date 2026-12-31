# Leviathan Branch Recovery — Pass 22: HUNTERS Provider Contracts and Admission Gaps

Date: 2026-12-30
Disposition: READ-ONLY SOURCE RECOVERY / HOLD / UNSEALED
Authority effect: NONE · Source edits: NONE · Build/test execution: NONE

## 1. Branch and build state

Primary integration branch: fix/hunters-contracts-module-integration-2026-12-19
Head: caf1e477dc3c3541fb55ec069f9538b40487db91
Current main comparison: 10 ahead / 420 behind at prior comparison; refreshed branch family has been confirmed as a separate HUNTERS module lineage.

Related branch: fix/register-existing-windows-host-project-2026-12-18
Head: d2976855ac36ed3d174042ece209dc90814ef4d3
Current main comparison: 11 ahead / 422 behind at the reviewed comparison.

Related branch: build/activate-windows-host
Head: c03debfcd5cecce6265c4a0c0233c3e0112d30a2
Current main comparison: 4 ahead / 30 behind at the reviewed comparison.

Current main contains .github/workflows/hunters-contracts.yml but:
- root settings.gradle.kts does not include hunters-contracts;
- the current main tree does not contain a hunters-contracts module directory;
- the workflow invokes ./gradlew :hunters-contracts:test.

This is a static workflow/build-graph mismatch on main. No workflow was run.

The fix/register branch adds hunters-contracts to settings and provides the module/workflow. The build/activate-windows-host branch removes the HUNTERS workflow while activating windows-host without including the HUNTERS module. The alpha/unification branch includes windows-host and homunculus-boundary but not hunters-contracts. These settings/workflow variants must be reconciled field by field, not selected wholesale.

## 2. Source inventory

Branch: fix/hunters-contracts-module-integration-2026-12-19

- DiscoveryFieldCode.kt — blob ef7a93b1e59a7b71047daebebaaa38efbd46f67b
- DiscoveryRequest.kt — blob 06538eb601664fd16d176520d3068226eab4ce48
- ProviderCapabilityManifest.kt — blob 70a4763f9ef46ee643adbe32ddb422192c03b20a
- DiscoveryRequestTest.kt — blob b981e552d06c1f71e6aaac5ca123e1724f9ec0f0
- ProviderCapabilityManifestTest.kt — blob a9485fbf5c55a42be6da9c9f3dc706095215565d
- hunters-contracts/build.gradle.kts — blob 6251a9820db62d8444c4c660d9753ccdea8b165e
- settings.gradle.kts in the integration branch — blob 1e882dbd1a72225f7653649226c7261b0ee4e063
- HUNTERS workflow in the registration branch — blob 3f31cd6ea705598c5248a91729137a73bf44a579

The module is Kotlin/JVM with JUnit 5 tests and a JVM 21 toolchain. It is a contract module only; no provider client or credential/network implementation is included.

## 3. Provider manifest contract

ProviderCapabilityManifest defines:
- ProviderId: SPOKEO, MELISSA_PERSONATOR_IDENTITY, APIFY.
- ProviderAdmissionState: UNVERIFIED, DOCUMENTED, LICENSED, APPROVED_FOR_PURPOSE, SUSPENDED, RETIRED.
- ProviderOperation: DISCOVER, CHECK, VERIFY, SCREEN, RUN_ACTOR, FETCH_DATASET.
- allowedOperations;
- permittedPurposeCodes;
- allowedSourceRefs;
- providerContractRef;
- licenseRef;
- permittedUseReviewRef;
- retentionPolicyRef;
- maxItemsPerRequest.

The constructor enforces:
- positive request item limit;
- nonblank retention policy reference;
- provider-specific operation allowlists;
- contract reference for non-UNVERIFIED providers;
- license reference for Melissa in LICENSED or APPROVED_FOR_PURPOSE states;
- purpose review reference and non-empty operation/purpose sets for APPROVED_FOR_PURPOSE;
- non-empty source/Actor allowlist for approved Apify.

canDispatch refuses unless admissionState is APPROVED_FOR_PURPOSE, operation and purpose match, and the applicable source reference is allowlisted. Apify requires a non-null source reference.

The manifest collections are defensively copied into unmodifiable sets. This is a useful ownership property absent from several other contract modules reviewed in earlier passes.

## 4. Discovery request contract

DiscoveryFieldCode is a deliberately narrow initial allowlist:
- BUSINESS_NAME;
- BUSINESS_DOMAIN;
- BUSINESS_REGISTRY_REFERENCE;
- FIRST_PARTY_CONTACT_NAME;
- FIRST_PARTY_CONTACT_EMAIL;
- FIRST_PARTY_CONTACT_PHONE.

Its comment says high-risk identifiers and inferred personal attributes are intentionally not representable in this first slice.

DiscoveryRequest carries references and field codes, not raw names, addresses, phone numbers, emails, credentials or provider payloads.

It records:
- request ID;
- purpose code;
- subject-scope reference;
- authorization-basis reference;
- retention-policy reference;
- permitted provider set;
- requested field-code set;
- requested item count;
- request admission state;
- admission review reference;
- creation and expiry times.

The constructor enforces nonblank references, nonempty provider and field sets, positive item count, an admission review reference for APPROVED_FOR_PURPOSE, and expiry later than creation. Provider and field collections are defensively copied and unmodifiable.

DiscoveryRequest.permits checks:
- request state is APPROVED_FOR_PURPOSE;
- a review reference exists;
- current time is within request creation/expiry interval;
- requested item count does not exceed provider maximum;
- manifest provider is explicitly permitted by the request;
- manifest canDispatch permits operation, purpose and source.

The method's own comment states it checks local request/manifest eligibility only; it does not independently verify the referenced authorization record or execute a provider call.

## 5. Remaining contract gaps

1. **Requested fields are not provider-authorized.** DiscoveryRequest requires a non-empty requestedFieldCodes set, but ProviderCapabilityManifest has no supported-field allowlist and permits() does not compare requested fields with provider capabilities or purpose-specific field permissions.
2. **Retention references are not reconciled.** Both request and manifest contain retentionPolicyRef, but permits() does not require them to match or resolve either reference to an actual retention policy.
3. **Authorization basis is opaque.** authorizationBasisRef is nonblank but is not resolved or verified by this module.
4. **Review reference is opaque.** admissionReviewRef and permittedUseReviewRef are required in some states but are not independently validated or cryptographically bound to the request/manifest.
5. **Provider contract/license references are opaque.** Constructor checks presence where required; it does not establish current license validity, permitted use, or contractual scope.
6. **Admission states are caller-supplied.** The data models can be constructed with APPROVED_FOR_PURPOSE and a nonblank review string. This is not proof that an independent reviewer approved the request or provider.
7. **No credential or network layer.** There is no credential custody, provider request adapter, response parser, retry/backoff, provider-side retention enforcement, deletion workflow, or request/response receipt implementation in this module.
8. **No result provenance contract.** The current module describes request eligibility but does not model a complete provider result with raw response digest, retrieval time, source lineage, transformations, field-level provenance and deletion/retention status.
9. **Provider identity is closed.** ProviderId is an enum for three providers. Extensibility requires versioned provider identities or an explicit registry strategy rather than silently adding provider names to arbitrary strings.
10. **Purpose/field coupling is not enforced.** A request may combine any nonempty field-code set with a purpose string as long as the manifest permits that purpose; the module does not define a field-to-purpose policy matrix.

## 6. Test coverage present

Tests cover:
- unverified Spokeo cannot dispatch;
- Melissa CHECK and VERIFY are distinct and SCREEN remains blocked;
- Apify requires an allowlisted Actor/source reference;
- approved manifest requires review and Melissa license references;
- manifest collections are defensively copied and unmodifiable;
- provider operation must be supported;
- request must declare purpose/scope/authorization/retention/provider fields;
- request must be approved and current;
- request must stay within provider item limits;
- request/provider/purpose eligibility must align;
- request collections are defensively copied and unmodifiable;
- expired and pending requests cannot dispatch.

Tests exist in the branch but were not run in this recovery pass.

## 7. HUNTERS / HUNTRESS / Raven / Corvid distinctions

Keep these source identities and responsibilities distinct:
- HUNTERS: provider discovery capability contracts and provider request eligibility.
- HUNTRESS: defensive/reconnaissance operations and their own host/execution boundary.
- Ravens: observation/reconnaissance roles and observation lineage.
- Corvid tools: named specialist tool family, not additional Raven identities.

A provider contract does not grant host permission, a provider manifest is not a credential, and request eligibility is not evidence that a provider call occurred.

## 8. Transfer classification

HUNTERS contracts are a valuable additive policy-contract candidate:
- typed provider identities and operation allowlists;
- request-scoped purpose, provider and source references;
- explicit provider admission states;
- bounded item counts;
- licensing/contract/retention reference fields;
- narrow field vocabulary;
- defensive collection ownership;
- deterministic tests.

They are not a complete discovery engine or provider integration. The module is absent from main's build graph while its workflow currently references it. Integrate only after the field/purpose/retention/authorization contract gaps are addressed and the workflow/settings conflict is reconciled.

## 9. Next actions

1. Define provider-specific allowed field sets and purpose-to-field constraints.
2. Bind request retention policy to provider retention policy and actual policy records.
3. Resolve authorization and review references through a trusted external evidence source.
4. Define result provenance, raw-response preservation, deletion and retention enforcement.
5. Keep provider credentials/network adapters outside the contract module.
6. Reconcile root settings and workflow Java/tool versions; avoid losing the HUNTERS workflow while activating Windows host.
7. Keep HUNTERS separate from HUNTRESS, Raven and Corvid responsibilities.

## 10. Evidence limits

All findings are static source/test/build/branch inspection. No builds, tests, scripts, provider calls, runtime/device operations, source edits, merges, cherry-picks, rebases, deletions or renames were performed.

HOLD / UNSEALED; authority effect NONE.
