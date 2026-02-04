package org.openqa.selenium.devtools.v142.layertree.model;

import org.openqa.selenium.Beta;
import org.openqa.selenium.json.JsonInput;

/**
 * Array of timings, one per paint step.
 */
public class PaintProfile {

    private final java.util.List<java.lang.Number> paintProfile;

    public PaintProfile(java.util.List<java.lang.Number> paintProfile) {
        this.paintProfile = java.util.Objects.requireNonNull(paintProfile, "Missing value for PaintProfile");
    }

    private static PaintProfile fromJson(JsonInput input) {
        return new PaintProfile(input.readArray(java.lang.Number.class));
    }

    public java.util.List<java.lang.Number> getPaintProfile() {
        return paintProfile;
    }

    public String toString() {
        return paintProfile.toString();
    }
}
