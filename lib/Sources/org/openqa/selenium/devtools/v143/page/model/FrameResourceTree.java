package org.openqa.selenium.devtools.v143.page.model;

import org.openqa.selenium.Beta;
import org.openqa.selenium.json.JsonInput;

/**
 * Information about the Frame hierarchy along with their cached resources.
 */
@org.openqa.selenium.Beta()
public class FrameResourceTree {

    private final org.openqa.selenium.devtools.v143.page.model.Frame frame;

    private final java.util.Optional<java.util.List<org.openqa.selenium.devtools.v143.page.model.FrameResourceTree>> childFrames;

    private final java.util.List<org.openqa.selenium.devtools.v143.page.model.FrameResource> resources;

    public FrameResourceTree(org.openqa.selenium.devtools.v143.page.model.Frame frame, java.util.Optional<java.util.List<org.openqa.selenium.devtools.v143.page.model.FrameResourceTree>> childFrames, java.util.List<org.openqa.selenium.devtools.v143.page.model.FrameResource> resources) {
        this.frame = java.util.Objects.requireNonNull(frame, "frame is required");
        this.childFrames = childFrames;
        this.resources = java.util.Objects.requireNonNull(resources, "resources is required");
    }

    /**
     * Frame information for this tree item.
     */
    public org.openqa.selenium.devtools.v143.page.model.Frame getFrame() {
        return frame;
    }

    /**
     * Child frames.
     */
    public java.util.Optional<java.util.List<org.openqa.selenium.devtools.v143.page.model.FrameResourceTree>> getChildFrames() {
        return childFrames;
    }

    /**
     * Information about frame resources.
     */
    public java.util.List<org.openqa.selenium.devtools.v143.page.model.FrameResource> getResources() {
        return resources;
    }

    private static FrameResourceTree fromJson(JsonInput input) {
        org.openqa.selenium.devtools.v143.page.model.Frame frame = null;
        java.util.Optional<java.util.List<org.openqa.selenium.devtools.v143.page.model.FrameResourceTree>> childFrames = java.util.Optional.empty();
        java.util.List<org.openqa.selenium.devtools.v143.page.model.FrameResource> resources = null;
        input.beginObject();
        while (input.hasNext()) {
            switch(input.nextName()) {
                case "frame":
                    frame = input.read(org.openqa.selenium.devtools.v143.page.model.Frame.class);
                    break;
                case "childFrames":
                    childFrames = java.util.Optional.ofNullable(input.readArray(org.openqa.selenium.devtools.v143.page.model.FrameResourceTree.class));
                    break;
                case "resources":
                    resources = input.readArray(org.openqa.selenium.devtools.v143.page.model.FrameResource.class);
                    break;
                default:
                    input.skipValue();
                    break;
            }
        }
        input.endObject();
        return new FrameResourceTree(frame, childFrames, resources);
    }
}
