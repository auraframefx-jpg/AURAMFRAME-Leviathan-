package dev.aurakai.homunculus

import dev.aurakai.homunculus.authorization.*
import dev.aurakai.homunculus.contracts.*
import dev.aurakai.homunculus.privacy.*
import dev.aurakai.homunculus.router.*
import java.time.Instant
import kotlin.test.*

class LocalFallbackCoordinatorTest {
 private val now=Instant.parse("2026-11-29T21:00:00Z")
 private val primaryUrl="https://api.example.test/summarize"
 private val localUrl="device://local/explain"
 private fun descriptor(id:String,purpose:String,locality:ExecutionLocality,tier:ActionRiskTier=ActionRiskTier.TIER_1_ASSIST,classification:DataClassification=DataClassification.MINIMIZED_INTENT)=CapabilityDescriptor(id,purpose,locality,tier,MaturityState.DEMONSTRATED,"sha256:$id",classification)
 private fun grant(id:String,purpose:String,dest:String,tier:ActionRiskTier=ActionRiskTier.TIER_1_ASSIST,classification:DataClassification=DataClassification.MINIMIZED_INTENT,expires:Instant?=now.plusSeconds(120))=AuthorizationContract(id,purpose,setOf("context.read"),classification,dest,PermissionSource.EXPLICIT_USER_GRANT,expires,tier,auditReference="grant:$id")
 private fun req(id:String,purpose:String,dest:String,tier:ActionRiskTier=ActionRiskTier.TIER_1_ASSIST)=CapabilityRequest("primary-req",id,purpose,setOf("context.read"),tier,dest,now)
 private fun ctx(classification:DataClassification=DataClassification.MINIMIZED_INTENT)=MinimizedContext("obs-fb","Explain error","Retryable",classification,1)
 private fun localTarget(contract:AuthorizationContract?=grant("local.explain","Explain locally",localUrl))=FallbackTarget(descriptor("local.explain","Explain locally",ExecutionLocality.LOCAL_ON_DEVICE),contract,setOf("context.read"),localUrl){_,_,_->"local answer"}
 private fun coordinator()=LocalFallbackCoordinator(AdmissionEvaluator(),EgressFilter(),{_,_,_->"primary answer"})
 @Test fun primarySuccessDoesNotTriggerFallback(){ val p=descriptor("remote.summarize","Summarize",ExecutionLocality.EXTERNAL_NETWORK); val result=coordinator().dispatch(p,req(p.capabilityId,p.purpose,primaryUrl),grant(p.capabilityId,p.purpose,primaryUrl),ctx(),localTarget(),now); assertTrue(result.succeeded); assertFalse(result.provenance.fallbackTriggered); assertEquals(ExecutionLocality.EXTERNAL_NETWORK,result.provenance.localityExecuted); assertNotNull(result.provenance.egressAuditRef) }
 @Test fun blockedPrimaryUsesLocallyAuthorizedFallbackAndLinksBothAttempts(){ val p=descriptor("remote.summarize","Summarize",ExecutionLocality.EXTERNAL_NETWORK); val primaryGrant=grant(p.capabilityId,p.purpose,primaryUrl,classification=DataClassification.PUBLIC_GENERIC); val result=coordinator().dispatch(p,req(p.capabilityId,p.purpose,primaryUrl),primaryGrant,ctx(),localTarget(),now); assertTrue(result.succeeded); assertTrue(result.provenance.fallbackTriggered); assertEquals("local.explain",result.provenance.capabilityId); assertEquals(ExecutionLocality.LOCAL_ON_DEVICE,result.provenance.localityExecuted); assertNull(result.provenance.egressAuditRef); assertNotNull(result.provenance.primaryAttemptAuditRef); assertNotNull(result.provenance.primaryBlockReason); assertEquals("local answer",result.output.substringAfter(". ")) }
 @Test fun fallbackWithoutGrantIsDeniedAndNeverInvoked(){ val p=descriptor("remote.summarize","Summarize",ExecutionLocality.EXTERNAL_NETWORK); var invoked=false; val fallback=localTarget(null).copy(handler={_,_,_->invoked=true;"should not run"}); val result=coordinator().dispatch(p,req(p.capabilityId,p.purpose,primaryUrl),null,ctx(),fallback,now); assertFalse(result.succeeded); assertFalse(invoked); assertTrue(result.output.contains("fallback blocked")) }
 @Test fun fallbackWithRiskCeilingViolationIsDenied(){ val p=descriptor("remote.summarize","Summarize",ExecutionLocality.EXTERNAL_NETWORK); val f=localTarget(grant("local.explain","Explain locally",localUrl,tier=ActionRiskTier.TIER_0_OBSERVE)); val result=coordinator().dispatch(p,req(p.capabilityId,p.purpose,primaryUrl),null,ctx(),f,now); assertFalse(result.succeeded); assertFalse(result.provenance.fallbackTriggered); assertTrue(result.provenance.fallbackAttempted) }
 @Test fun fallbackRejectsLanAndExternalTargets(){ val p=descriptor("remote.summarize","Summarize",ExecutionLocality.EXTERNAL_NETWORK); val lan=localTarget().copy(descriptor=descriptor("lan.helper","Explain locally",ExecutionLocality.LOCAL_LAN_OWNED)); val result=coordinator().dispatch(p,req(p.capabilityId,p.purpose,primaryUrl),null,ctx(),lan,now); assertFalse(result.succeeded); assertTrue(result.output.contains("must be on-device")) }
 @Test fun fallbackRequiresItsOwnPurposeAndDestinationBinding(){ val p=descriptor("remote.summarize","Summarize",ExecutionLocality.EXTERNAL_NETWORK); val bad=localTarget(grant("local.explain","Different purpose",localUrl)); val result=coordinator().dispatch(p,req(p.capabilityId,p.purpose,primaryUrl),null,ctx(),bad,now); assertFalse(result.succeeded) }
 @Test fun fallbackClassificationCeilingBlocksSensitiveContext(){ val p=descriptor("remote.summarize","Summarize",ExecutionLocality.EXTERNAL_NETWORK); val f=localTarget(grant("local.explain","Explain locally",localUrl,classification=DataClassification.PUBLIC_GENERIC)); val result=coordinator().dispatch(p,req(p.capabilityId,p.purpose,primaryUrl),null,ctx(DataClassification.PERSONAL_CONTEXT),f,now); assertFalse(result.succeeded) }
}
