package org.openqa.selenium.devtools.v143.webauthn.model;

import org.openqa.selenium.Beta;
import org.openqa.selenium.json.JsonInput;

/**
 * Triggered when a credential is updated, e.g. through
 * PublicKeyCredential.signalCurrentUserDetails().
 */
public class CredentialUpdated {

    private final org.openqa.selenium.devtools.v143.webauthn.model.AuthenticatorId authenticatorId;

    private final org.openqa.selenium.devtools.v143.webauthn.model.Credential credential;

    public CredentialUpdated(org.openqa.selenium.devtools.v143.webauthn.model.AuthenticatorId authenticatorId, org.openqa.selenium.devtools.v143.webauthn.model.Credential credential) {
        this.authenticatorId = java.util.Objects.requireNonNull(authenticatorId, "authenticatorId is required");
        this.credential = java.util.Objects.requireNonNull(credential, "credential is required");
    }

    public org.openqa.selenium.devtools.v143.webauthn.model.AuthenticatorId getAuthenticatorId() {
        return authenticatorId;
    }

    public org.openqa.selenium.devtools.v143.webauthn.model.Credential getCredential() {
        return credential;
    }

    private static CredentialUpdated fromJson(JsonInput input) {
        org.openqa.selenium.devtools.v143.webauthn.model.AuthenticatorId authenticatorId = null;
        org.openqa.selenium.devtools.v143.webauthn.model.Credential credential = null;
        input.beginObject();
        while (input.hasNext()) {
            switch(input.nextName()) {
                case "authenticatorId":
                    authenticatorId = input.read(org.openqa.selenium.devtools.v143.webauthn.model.AuthenticatorId.class);
                    break;
                case "credential":
                    credential = input.read(org.openqa.selenium.devtools.v143.webauthn.model.Credential.class);
                    break;
                default:
                    input.skipValue();
                    break;
            }
        }
        input.endObject();
        return new CredentialUpdated(authenticatorId, credential);
    }
}
