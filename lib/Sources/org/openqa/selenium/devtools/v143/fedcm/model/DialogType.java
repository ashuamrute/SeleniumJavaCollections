package org.openqa.selenium.devtools.v143.fedcm.model;

import org.openqa.selenium.Beta;
import org.openqa.selenium.json.JsonInput;

/**
 * The types of FedCM dialogs.
 */
public enum DialogType {

    ACCOUNTCHOOSER("AccountChooser"), AUTOREAUTHN("AutoReauthn"), CONFIRMIDPLOGIN("ConfirmIdpLogin"), ERROR("Error");

    private String value;

    DialogType(String value) {
        this.value = value;
    }

    public static DialogType fromString(String s) {
        return java.util.Arrays.stream(DialogType.values()).filter(rs -> rs.value.equalsIgnoreCase(s)).findFirst().orElseThrow(() -> new org.openqa.selenium.devtools.DevToolsException("Given value " + s + " is not found within DialogType "));
    }

    public String toString() {
        return value;
    }

    public String toJson() {
        return value;
    }

    private static DialogType fromJson(JsonInput input) {
        return fromString(input.nextString());
    }
}
