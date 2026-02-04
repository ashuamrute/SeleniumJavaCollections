package org.openqa.selenium.devtools.v143.storage.model;

import org.openqa.selenium.Beta;
import org.openqa.selenium.json.JsonInput;

@org.openqa.selenium.Beta()
public enum AttributionReportingSourceRegistrationTimeConfig {

    INCLUDE("include"), EXCLUDE("exclude");

    private String value;

    AttributionReportingSourceRegistrationTimeConfig(String value) {
        this.value = value;
    }

    public static AttributionReportingSourceRegistrationTimeConfig fromString(String s) {
        return java.util.Arrays.stream(AttributionReportingSourceRegistrationTimeConfig.values()).filter(rs -> rs.value.equalsIgnoreCase(s)).findFirst().orElseThrow(() -> new org.openqa.selenium.devtools.DevToolsException("Given value " + s + " is not found within AttributionReportingSourceRegistrationTimeConfig "));
    }

    public String toString() {
        return value;
    }

    public String toJson() {
        return value;
    }

    private static AttributionReportingSourceRegistrationTimeConfig fromJson(JsonInput input) {
        return fromString(input.nextString());
    }
}
