package org.openqa.selenium.devtools.v141.audits.model;

import org.openqa.selenium.Beta;
import org.openqa.selenium.json.JsonInput;

/**
 * Represents the failure reason when a federated authentication reason fails.
 * Should be updated alongside RequestIdTokenStatus in
 * third_party/blink/public/mojom/devtools/inspector_issue.mojom to include
 * all cases except for success.
 */
public enum FederatedAuthRequestIssueReason {

    SHOULDEMBARGO("ShouldEmbargo"),
    TOOMANYREQUESTS("TooManyRequests"),
    WELLKNOWNHTTPNOTFOUND("WellKnownHttpNotFound"),
    WELLKNOWNNORESPONSE("WellKnownNoResponse"),
    WELLKNOWNINVALIDRESPONSE("WellKnownInvalidResponse"),
    WELLKNOWNLISTEMPTY("WellKnownListEmpty"),
    WELLKNOWNINVALIDCONTENTTYPE("WellKnownInvalidContentType"),
    CONFIGNOTINWELLKNOWN("ConfigNotInWellKnown"),
    WELLKNOWNTOOBIG("WellKnownTooBig"),
    CONFIGHTTPNOTFOUND("ConfigHttpNotFound"),
    CONFIGNORESPONSE("ConfigNoResponse"),
    CONFIGINVALIDRESPONSE("ConfigInvalidResponse"),
    CONFIGINVALIDCONTENTTYPE("ConfigInvalidContentType"),
    CLIENTMETADATAHTTPNOTFOUND("ClientMetadataHttpNotFound"),
    CLIENTMETADATANORESPONSE("ClientMetadataNoResponse"),
    CLIENTMETADATAINVALIDRESPONSE("ClientMetadataInvalidResponse"),
    CLIENTMETADATAINVALIDCONTENTTYPE("ClientMetadataInvalidContentType"),
    IDPNOTPOTENTIALLYTRUSTWORTHY("IdpNotPotentiallyTrustworthy"),
    DISABLEDINSETTINGS("DisabledInSettings"),
    DISABLEDINFLAGS("DisabledInFlags"),
    ERRORFETCHINGSIGNIN("ErrorFetchingSignin"),
    INVALIDSIGNINRESPONSE("InvalidSigninResponse"),
    ACCOUNTSHTTPNOTFOUND("AccountsHttpNotFound"),
    ACCOUNTSNORESPONSE("AccountsNoResponse"),
    ACCOUNTSINVALIDRESPONSE("AccountsInvalidResponse"),
    ACCOUNTSLISTEMPTY("AccountsListEmpty"),
    ACCOUNTSINVALIDCONTENTTYPE("AccountsInvalidContentType"),
    IDTOKENHTTPNOTFOUND("IdTokenHttpNotFound"),
    IDTOKENNORESPONSE("IdTokenNoResponse"),
    IDTOKENINVALIDRESPONSE("IdTokenInvalidResponse"),
    IDTOKENIDPERRORRESPONSE("IdTokenIdpErrorResponse"),
    IDTOKENCROSSSITEIDPERRORRESPONSE("IdTokenCrossSiteIdpErrorResponse"),
    IDTOKENINVALIDREQUEST("IdTokenInvalidRequest"),
    IDTOKENINVALIDCONTENTTYPE("IdTokenInvalidContentType"),
    ERRORIDTOKEN("ErrorIdToken"),
    CANCELED("Canceled"),
    RPPAGENOTVISIBLE("RpPageNotVisible"),
    SILENTMEDIATIONFAILURE("SilentMediationFailure"),
    THIRDPARTYCOOKIESBLOCKED("ThirdPartyCookiesBlocked"),
    NOTSIGNEDINWITHIDP("NotSignedInWithIdp"),
    MISSINGTRANSIENTUSERACTIVATION("MissingTransientUserActivation"),
    REPLACEDBYACTIVEMODE("ReplacedByActiveMode"),
    INVALIDFIELDSSPECIFIED("InvalidFieldsSpecified"),
    RELYINGPARTYORIGINISOPAQUE("RelyingPartyOriginIsOpaque"),
    TYPENOTMATCHING("TypeNotMatching"),
    UIDISMISSEDNOEMBARGO("UiDismissedNoEmbargo"),
    CORSERROR("CorsError"),
    SUPPRESSEDBYSEGMENTATIONPLATFORM("SuppressedBySegmentationPlatform");

    private String value;

    FederatedAuthRequestIssueReason(String value) {
        this.value = value;
    }

    public static FederatedAuthRequestIssueReason fromString(String s) {
        return java.util.Arrays.stream(FederatedAuthRequestIssueReason.values()).filter(rs -> rs.value.equalsIgnoreCase(s)).findFirst().orElseThrow(() -> new org.openqa.selenium.devtools.DevToolsException("Given value " + s + " is not found within FederatedAuthRequestIssueReason "));
    }

    public String toString() {
        return value;
    }

    public String toJson() {
        return value;
    }

    private static FederatedAuthRequestIssueReason fromJson(JsonInput input) {
        return fromString(input.nextString());
    }
}
