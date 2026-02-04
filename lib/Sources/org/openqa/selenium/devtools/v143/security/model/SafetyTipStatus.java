package org.openqa.selenium.devtools.v143.security.model;

import org.openqa.selenium.Beta;
import org.openqa.selenium.json.JsonInput;

@org.openqa.selenium.Beta()
public enum SafetyTipStatus {

    BADREPUTATION("badReputation"), LOOKALIKE("lookalike");

    private String value;

    SafetyTipStatus(String value) {
        this.value = value;
    }

    public static SafetyTipStatus fromString(String s) {
        return java.util.Arrays.stream(SafetyTipStatus.values()).filter(rs -> rs.value.equalsIgnoreCase(s)).findFirst().orElseThrow(() -> new org.openqa.selenium.devtools.DevToolsException("Given value " + s + " is not found within SafetyTipStatus "));
    }

    public String toString() {
        return value;
    }

    public String toJson() {
        return value;
    }

    private static SafetyTipStatus fromJson(JsonInput input) {
        return fromString(input.nextString());
    }
}
