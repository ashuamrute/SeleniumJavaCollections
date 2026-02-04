package org.openqa.selenium.devtools.v142.preload.model;

import org.openqa.selenium.Beta;
import org.openqa.selenium.json.JsonInput;

/**
 * Unique id
 */
public class RuleSetId {

    private final java.lang.String ruleSetId;

    public RuleSetId(java.lang.String ruleSetId) {
        this.ruleSetId = java.util.Objects.requireNonNull(ruleSetId, "Missing value for RuleSetId");
    }

    private static RuleSetId fromJson(JsonInput input) {
        return new RuleSetId(input.nextString());
    }

    public String toJson() {
        return ruleSetId.toString();
    }

    public String toString() {
        return ruleSetId.toString();
    }
}
