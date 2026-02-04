package org.openqa.selenium.devtools.v141.css.model;

import org.openqa.selenium.Beta;
import org.openqa.selenium.json.JsonInput;

/**
 * CSS stylesheet metainformation.
 */
public class CSSStyleSheetHeader {

    private final org.openqa.selenium.devtools.v141.css.model.StyleSheetId styleSheetId;

    private final org.openqa.selenium.devtools.v141.page.model.FrameId frameId;

    private final java.lang.String sourceURL;

    private final java.util.Optional<java.lang.String> sourceMapURL;

    private final org.openqa.selenium.devtools.v141.css.model.StyleSheetOrigin origin;

    private final java.lang.String title;

    private final java.util.Optional<org.openqa.selenium.devtools.v141.dom.model.BackendNodeId> ownerNode;

    private final java.lang.Boolean disabled;

    private final java.util.Optional<java.lang.Boolean> hasSourceURL;

    private final java.lang.Boolean isInline;

    private final java.lang.Boolean isMutable;

    private final java.lang.Boolean isConstructed;

    private final java.lang.Number startLine;

    private final java.lang.Number startColumn;

    private final java.lang.Number length;

    private final java.lang.Number endLine;

    private final java.lang.Number endColumn;

    private final java.util.Optional<java.lang.Boolean> loadingFailed;

    public CSSStyleSheetHeader(org.openqa.selenium.devtools.v141.css.model.StyleSheetId styleSheetId, org.openqa.selenium.devtools.v141.page.model.FrameId frameId, java.lang.String sourceURL, java.util.Optional<java.lang.String> sourceMapURL, org.openqa.selenium.devtools.v141.css.model.StyleSheetOrigin origin, java.lang.String title, java.util.Optional<org.openqa.selenium.devtools.v141.dom.model.BackendNodeId> ownerNode, java.lang.Boolean disabled, java.util.Optional<java.lang.Boolean> hasSourceURL, java.lang.Boolean isInline, java.lang.Boolean isMutable, java.lang.Boolean isConstructed, java.lang.Number startLine, java.lang.Number startColumn, java.lang.Number length, java.lang.Number endLine, java.lang.Number endColumn, java.util.Optional<java.lang.Boolean> loadingFailed) {
        this.styleSheetId = java.util.Objects.requireNonNull(styleSheetId, "styleSheetId is required");
        this.frameId = java.util.Objects.requireNonNull(frameId, "frameId is required");
        this.sourceURL = java.util.Objects.requireNonNull(sourceURL, "sourceURL is required");
        this.sourceMapURL = sourceMapURL;
        this.origin = java.util.Objects.requireNonNull(origin, "origin is required");
        this.title = java.util.Objects.requireNonNull(title, "title is required");
        this.ownerNode = ownerNode;
        this.disabled = java.util.Objects.requireNonNull(disabled, "disabled is required");
        this.hasSourceURL = hasSourceURL;
        this.isInline = java.util.Objects.requireNonNull(isInline, "isInline is required");
        this.isMutable = java.util.Objects.requireNonNull(isMutable, "isMutable is required");
        this.isConstructed = java.util.Objects.requireNonNull(isConstructed, "isConstructed is required");
        this.startLine = java.util.Objects.requireNonNull(startLine, "startLine is required");
        this.startColumn = java.util.Objects.requireNonNull(startColumn, "startColumn is required");
        this.length = java.util.Objects.requireNonNull(length, "length is required");
        this.endLine = java.util.Objects.requireNonNull(endLine, "endLine is required");
        this.endColumn = java.util.Objects.requireNonNull(endColumn, "endColumn is required");
        this.loadingFailed = loadingFailed;
    }

    /**
     * The stylesheet identifier.
     */
    public org.openqa.selenium.devtools.v141.css.model.StyleSheetId getStyleSheetId() {
        return styleSheetId;
    }

    /**
     * Owner frame identifier.
     */
    public org.openqa.selenium.devtools.v141.page.model.FrameId getFrameId() {
        return frameId;
    }

    /**
     * Stylesheet resource URL. Empty if this is a constructed stylesheet created using
     * new CSSStyleSheet() (but non-empty if this is a constructed stylesheet imported
     * as a CSS module script).
     */
    public java.lang.String getSourceURL() {
        return sourceURL;
    }

    /**
     * URL of source map associated with the stylesheet (if any).
     */
    public java.util.Optional<java.lang.String> getSourceMapURL() {
        return sourceMapURL;
    }

    /**
     * Stylesheet origin.
     */
    public org.openqa.selenium.devtools.v141.css.model.StyleSheetOrigin getOrigin() {
        return origin;
    }

    /**
     * Stylesheet title.
     */
    public java.lang.String getTitle() {
        return title;
    }

    /**
     * The backend id for the owner node of the stylesheet.
     */
    public java.util.Optional<org.openqa.selenium.devtools.v141.dom.model.BackendNodeId> getOwnerNode() {
        return ownerNode;
    }

    /**
     * Denotes whether the stylesheet is disabled.
     */
    public java.lang.Boolean getDisabled() {
        return disabled;
    }

    /**
     * Whether the sourceURL field value comes from the sourceURL comment.
     */
    public java.util.Optional<java.lang.Boolean> getHasSourceURL() {
        return hasSourceURL;
    }

    /**
     * Whether this stylesheet is created for STYLE tag by parser. This flag is not set for
     * document.written STYLE tags.
     */
    public java.lang.Boolean getIsInline() {
        return isInline;
    }

    /**
     * Whether this stylesheet is mutable. Inline stylesheets become mutable
     * after they have been modified via CSSOM API.
     * `<link>` element's stylesheets become mutable only if DevTools modifies them.
     * Constructed stylesheets (new CSSStyleSheet()) are mutable immediately after creation.
     */
    public java.lang.Boolean getIsMutable() {
        return isMutable;
    }

    /**
     * True if this stylesheet is created through new CSSStyleSheet() or imported as a
     * CSS module script.
     */
    public java.lang.Boolean getIsConstructed() {
        return isConstructed;
    }

    /**
     * Line offset of the stylesheet within the resource (zero based).
     */
    public java.lang.Number getStartLine() {
        return startLine;
    }

    /**
     * Column offset of the stylesheet within the resource (zero based).
     */
    public java.lang.Number getStartColumn() {
        return startColumn;
    }

    /**
     * Size of the content (in characters).
     */
    public java.lang.Number getLength() {
        return length;
    }

    /**
     * Line offset of the end of the stylesheet within the resource (zero based).
     */
    public java.lang.Number getEndLine() {
        return endLine;
    }

    /**
     * Column offset of the end of the stylesheet within the resource (zero based).
     */
    public java.lang.Number getEndColumn() {
        return endColumn;
    }

    /**
     * If the style sheet was loaded from a network resource, this indicates when the resource failed to load
     */
    @Beta()
    public java.util.Optional<java.lang.Boolean> getLoadingFailed() {
        return loadingFailed;
    }

    private static CSSStyleSheetHeader fromJson(JsonInput input) {
        org.openqa.selenium.devtools.v141.css.model.StyleSheetId styleSheetId = null;
        org.openqa.selenium.devtools.v141.page.model.FrameId frameId = null;
        java.lang.String sourceURL = null;
        java.util.Optional<java.lang.String> sourceMapURL = java.util.Optional.empty();
        org.openqa.selenium.devtools.v141.css.model.StyleSheetOrigin origin = null;
        java.lang.String title = null;
        java.util.Optional<org.openqa.selenium.devtools.v141.dom.model.BackendNodeId> ownerNode = java.util.Optional.empty();
        java.lang.Boolean disabled = false;
        java.util.Optional<java.lang.Boolean> hasSourceURL = java.util.Optional.empty();
        java.lang.Boolean isInline = false;
        java.lang.Boolean isMutable = false;
        java.lang.Boolean isConstructed = false;
        java.lang.Number startLine = 0;
        java.lang.Number startColumn = 0;
        java.lang.Number length = 0;
        java.lang.Number endLine = 0;
        java.lang.Number endColumn = 0;
        java.util.Optional<java.lang.Boolean> loadingFailed = java.util.Optional.empty();
        input.beginObject();
        while (input.hasNext()) {
            switch(input.nextName()) {
                case "styleSheetId":
                    styleSheetId = input.read(org.openqa.selenium.devtools.v141.css.model.StyleSheetId.class);
                    break;
                case "frameId":
                    frameId = input.read(org.openqa.selenium.devtools.v141.page.model.FrameId.class);
                    break;
                case "sourceURL":
                    sourceURL = input.nextString();
                    break;
                case "sourceMapURL":
                    sourceMapURL = java.util.Optional.ofNullable(input.nextString());
                    break;
                case "origin":
                    origin = input.read(org.openqa.selenium.devtools.v141.css.model.StyleSheetOrigin.class);
                    break;
                case "title":
                    title = input.nextString();
                    break;
                case "ownerNode":
                    ownerNode = java.util.Optional.ofNullable(input.read(org.openqa.selenium.devtools.v141.dom.model.BackendNodeId.class));
                    break;
                case "disabled":
                    disabled = input.nextBoolean();
                    break;
                case "hasSourceURL":
                    hasSourceURL = java.util.Optional.ofNullable(input.nextBoolean());
                    break;
                case "isInline":
                    isInline = input.nextBoolean();
                    break;
                case "isMutable":
                    isMutable = input.nextBoolean();
                    break;
                case "isConstructed":
                    isConstructed = input.nextBoolean();
                    break;
                case "startLine":
                    startLine = input.nextNumber();
                    break;
                case "startColumn":
                    startColumn = input.nextNumber();
                    break;
                case "length":
                    length = input.nextNumber();
                    break;
                case "endLine":
                    endLine = input.nextNumber();
                    break;
                case "endColumn":
                    endColumn = input.nextNumber();
                    break;
                case "loadingFailed":
                    loadingFailed = java.util.Optional.ofNullable(input.nextBoolean());
                    break;
                default:
                    input.skipValue();
                    break;
            }
        }
        input.endObject();
        return new CSSStyleSheetHeader(styleSheetId, frameId, sourceURL, sourceMapURL, origin, title, ownerNode, disabled, hasSourceURL, isInline, isMutable, isConstructed, startLine, startColumn, length, endLine, endColumn, loadingFailed);
    }
}
