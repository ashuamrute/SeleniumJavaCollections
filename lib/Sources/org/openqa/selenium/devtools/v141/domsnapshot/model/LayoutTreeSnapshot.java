package org.openqa.selenium.devtools.v141.domsnapshot.model;

import org.openqa.selenium.Beta;
import org.openqa.selenium.json.JsonInput;

/**
 * Table of details of an element in the DOM tree with a LayoutObject.
 */
public class LayoutTreeSnapshot {

    private final java.util.List<java.lang.Integer> nodeIndex;

    private final java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.ArrayOfStrings> styles;

    private final java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle> bounds;

    private final java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.StringIndex> text;

    private final org.openqa.selenium.devtools.v141.domsnapshot.model.RareBooleanData stackingContexts;

    private final java.util.Optional<java.util.List<java.lang.Integer>> paintOrders;

    private final java.util.Optional<java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle>> offsetRects;

    private final java.util.Optional<java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle>> scrollRects;

    private final java.util.Optional<java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle>> clientRects;

    private final java.util.Optional<java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.StringIndex>> blendedBackgroundColors;

    private final java.util.Optional<java.util.List<java.lang.Number>> textColorOpacities;

    public LayoutTreeSnapshot(java.util.List<java.lang.Integer> nodeIndex, java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.ArrayOfStrings> styles, java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle> bounds, java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.StringIndex> text, org.openqa.selenium.devtools.v141.domsnapshot.model.RareBooleanData stackingContexts, java.util.Optional<java.util.List<java.lang.Integer>> paintOrders, java.util.Optional<java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle>> offsetRects, java.util.Optional<java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle>> scrollRects, java.util.Optional<java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle>> clientRects, java.util.Optional<java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.StringIndex>> blendedBackgroundColors, java.util.Optional<java.util.List<java.lang.Number>> textColorOpacities) {
        this.nodeIndex = java.util.Objects.requireNonNull(nodeIndex, "nodeIndex is required");
        this.styles = java.util.Objects.requireNonNull(styles, "styles is required");
        this.bounds = java.util.Objects.requireNonNull(bounds, "bounds is required");
        this.text = java.util.Objects.requireNonNull(text, "text is required");
        this.stackingContexts = java.util.Objects.requireNonNull(stackingContexts, "stackingContexts is required");
        this.paintOrders = paintOrders;
        this.offsetRects = offsetRects;
        this.scrollRects = scrollRects;
        this.clientRects = clientRects;
        this.blendedBackgroundColors = blendedBackgroundColors;
        this.textColorOpacities = textColorOpacities;
    }

    /**
     * Index of the corresponding node in the `NodeTreeSnapshot` array returned by `captureSnapshot`.
     */
    public java.util.List<java.lang.Integer> getNodeIndex() {
        return nodeIndex;
    }

    /**
     * Array of indexes specifying computed style strings, filtered according to the `computedStyles` parameter passed to `captureSnapshot`.
     */
    public java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.ArrayOfStrings> getStyles() {
        return styles;
    }

    /**
     * The absolute position bounding box.
     */
    public java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle> getBounds() {
        return bounds;
    }

    /**
     * Contents of the LayoutText, if any.
     */
    public java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.StringIndex> getText() {
        return text;
    }

    /**
     * Stacking context information.
     */
    public org.openqa.selenium.devtools.v141.domsnapshot.model.RareBooleanData getStackingContexts() {
        return stackingContexts;
    }

    /**
     * Global paint order index, which is determined by the stacking order of the nodes. Nodes
     * that are painted together will have the same index. Only provided if includePaintOrder in
     * captureSnapshot was true.
     */
    public java.util.Optional<java.util.List<java.lang.Integer>> getPaintOrders() {
        return paintOrders;
    }

    /**
     * The offset rect of nodes. Only available when includeDOMRects is set to true
     */
    public java.util.Optional<java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle>> getOffsetRects() {
        return offsetRects;
    }

    /**
     * The scroll rect of nodes. Only available when includeDOMRects is set to true
     */
    public java.util.Optional<java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle>> getScrollRects() {
        return scrollRects;
    }

    /**
     * The client rect of nodes. Only available when includeDOMRects is set to true
     */
    public java.util.Optional<java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle>> getClientRects() {
        return clientRects;
    }

    /**
     * The list of background colors that are blended with colors of overlapping elements.
     */
    @Beta()
    public java.util.Optional<java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.StringIndex>> getBlendedBackgroundColors() {
        return blendedBackgroundColors;
    }

    /**
     * The list of computed text opacities.
     */
    @Beta()
    public java.util.Optional<java.util.List<java.lang.Number>> getTextColorOpacities() {
        return textColorOpacities;
    }

    private static LayoutTreeSnapshot fromJson(JsonInput input) {
        java.util.List<java.lang.Integer> nodeIndex = null;
        java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.ArrayOfStrings> styles = null;
        java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle> bounds = null;
        java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.StringIndex> text = null;
        org.openqa.selenium.devtools.v141.domsnapshot.model.RareBooleanData stackingContexts = null;
        java.util.Optional<java.util.List<java.lang.Integer>> paintOrders = java.util.Optional.empty();
        java.util.Optional<java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle>> offsetRects = java.util.Optional.empty();
        java.util.Optional<java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle>> scrollRects = java.util.Optional.empty();
        java.util.Optional<java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle>> clientRects = java.util.Optional.empty();
        java.util.Optional<java.util.List<org.openqa.selenium.devtools.v141.domsnapshot.model.StringIndex>> blendedBackgroundColors = java.util.Optional.empty();
        java.util.Optional<java.util.List<java.lang.Number>> textColorOpacities = java.util.Optional.empty();
        input.beginObject();
        while (input.hasNext()) {
            switch(input.nextName()) {
                case "nodeIndex":
                    nodeIndex = input.readArray(java.lang.Integer.class);
                    break;
                case "styles":
                    styles = input.readArray(org.openqa.selenium.devtools.v141.domsnapshot.model.ArrayOfStrings.class);
                    break;
                case "bounds":
                    bounds = input.readArray(org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle.class);
                    break;
                case "text":
                    text = input.readArray(org.openqa.selenium.devtools.v141.domsnapshot.model.StringIndex.class);
                    break;
                case "stackingContexts":
                    stackingContexts = input.read(org.openqa.selenium.devtools.v141.domsnapshot.model.RareBooleanData.class);
                    break;
                case "paintOrders":
                    paintOrders = java.util.Optional.ofNullable(input.readArray(java.lang.Integer.class));
                    break;
                case "offsetRects":
                    offsetRects = java.util.Optional.ofNullable(input.readArray(org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle.class));
                    break;
                case "scrollRects":
                    scrollRects = java.util.Optional.ofNullable(input.readArray(org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle.class));
                    break;
                case "clientRects":
                    clientRects = java.util.Optional.ofNullable(input.readArray(org.openqa.selenium.devtools.v141.domsnapshot.model.Rectangle.class));
                    break;
                case "blendedBackgroundColors":
                    blendedBackgroundColors = java.util.Optional.ofNullable(input.readArray(org.openqa.selenium.devtools.v141.domsnapshot.model.StringIndex.class));
                    break;
                case "textColorOpacities":
                    textColorOpacities = java.util.Optional.ofNullable(input.readArray(java.lang.Number.class));
                    break;
                default:
                    input.skipValue();
                    break;
            }
        }
        input.endObject();
        return new LayoutTreeSnapshot(nodeIndex, styles, bounds, text, stackingContexts, paintOrders, offsetRects, scrollRects, clientRects, blendedBackgroundColors, textColorOpacities);
    }
}
