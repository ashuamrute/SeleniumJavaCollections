package org.openqa.selenium.devtools.v142.page;

import org.openqa.selenium.Beta;
import org.openqa.selenium.devtools.Command;
import org.openqa.selenium.devtools.Event;
import org.openqa.selenium.devtools.ConverterFunctions;
import java.util.Map;
import java.util.LinkedHashMap;
import org.openqa.selenium.json.JsonInput;

/**
 * Actions and events related to the inspected page belong to the page domain.
 */
public class Page {

    /**
     * Deprecated, please use addScriptToEvaluateOnNewDocument instead.
     */
    @Beta()
    @Deprecated()
    public static Command<org.openqa.selenium.devtools.v142.page.model.ScriptIdentifier> addScriptToEvaluateOnLoad(java.lang.String scriptSource) {
        java.util.Objects.requireNonNull(scriptSource, "scriptSource is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("scriptSource", scriptSource);
        return new Command<>("Page.addScriptToEvaluateOnLoad", Map.copyOf(params), ConverterFunctions.map("identifier", org.openqa.selenium.devtools.v142.page.model.ScriptIdentifier.class));
    }

    /**
     * Evaluates given script in every frame upon creation (before loading frame's scripts).
     */
    public static Command<org.openqa.selenium.devtools.v142.page.model.ScriptIdentifier> addScriptToEvaluateOnNewDocument(java.lang.String source, java.util.Optional<java.lang.String> worldName, java.util.Optional<java.lang.Boolean> includeCommandLineAPI, java.util.Optional<java.lang.Boolean> runImmediately) {
        java.util.Objects.requireNonNull(source, "source is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("source", source);
        worldName.ifPresent(p -> params.put("worldName", p));
        includeCommandLineAPI.ifPresent(p -> params.put("includeCommandLineAPI", p));
        runImmediately.ifPresent(p -> params.put("runImmediately", p));
        return new Command<>("Page.addScriptToEvaluateOnNewDocument", Map.copyOf(params), ConverterFunctions.map("identifier", org.openqa.selenium.devtools.v142.page.model.ScriptIdentifier.class));
    }

    /**
     * Brings page to front (activates tab).
     */
    public static Command<Void> bringToFront() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.bringToFront", Map.copyOf(params));
    }

    public enum CaptureScreenshotFormat {

        JPEG("jpeg"), PNG("png"), WEBP("webp");

        private String value;

        CaptureScreenshotFormat(String value) {
            this.value = value;
        }

        public static CaptureScreenshotFormat fromString(String s) {
            return java.util.Arrays.stream(CaptureScreenshotFormat.values()).filter(rs -> rs.value.equalsIgnoreCase(s)).findFirst().orElseThrow(() -> new org.openqa.selenium.devtools.DevToolsException("Given value " + s + " is not found within CaptureScreenshotFormat "));
        }

        public String toString() {
            return value;
        }

        public String toJson() {
            return value;
        }

        private static CaptureScreenshotFormat fromJson(JsonInput input) {
            return fromString(input.nextString());
        }
    }

    /**
     * Capture page screenshot.
     */
    public static Command<java.lang.String> captureScreenshot(java.util.Optional<CaptureScreenshotFormat> format, java.util.Optional<java.lang.Integer> quality, java.util.Optional<org.openqa.selenium.devtools.v142.page.model.Viewport> clip, java.util.Optional<java.lang.Boolean> fromSurface, java.util.Optional<java.lang.Boolean> captureBeyondViewport, java.util.Optional<java.lang.Boolean> optimizeForSpeed) {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        format.ifPresent(p -> params.put("format", p));
        quality.ifPresent(p -> params.put("quality", p));
        clip.ifPresent(p -> params.put("clip", p));
        fromSurface.ifPresent(p -> params.put("fromSurface", p));
        captureBeyondViewport.ifPresent(p -> params.put("captureBeyondViewport", p));
        optimizeForSpeed.ifPresent(p -> params.put("optimizeForSpeed", p));
        return new Command<>("Page.captureScreenshot", Map.copyOf(params), ConverterFunctions.map("data", java.lang.String.class));
    }

    public enum CaptureSnapshotFormat {

        MHTML("mhtml");

        private String value;

        CaptureSnapshotFormat(String value) {
            this.value = value;
        }

        public static CaptureSnapshotFormat fromString(String s) {
            return java.util.Arrays.stream(CaptureSnapshotFormat.values()).filter(rs -> rs.value.equalsIgnoreCase(s)).findFirst().orElseThrow(() -> new org.openqa.selenium.devtools.DevToolsException("Given value " + s + " is not found within CaptureSnapshotFormat "));
        }

        public String toString() {
            return value;
        }

        public String toJson() {
            return value;
        }

        private static CaptureSnapshotFormat fromJson(JsonInput input) {
            return fromString(input.nextString());
        }
    }

    /**
     * Returns a snapshot of the page as a string. For MHTML format, the serialization includes
     * iframes, shadow DOM, external resources, and element-inline styles.
     */
    @Beta()
    public static Command<java.lang.String> captureSnapshot(java.util.Optional<CaptureSnapshotFormat> format) {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        format.ifPresent(p -> params.put("format", p));
        return new Command<>("Page.captureSnapshot", Map.copyOf(params), ConverterFunctions.map("data", java.lang.String.class));
    }

    /**
     * Clears the overridden device metrics.
     */
    @Beta()
    @Deprecated()
    public static Command<Void> clearDeviceMetricsOverride() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.clearDeviceMetricsOverride", Map.copyOf(params));
    }

    /**
     * Clears the overridden Device Orientation.
     */
    @Beta()
    @Deprecated()
    public static Command<Void> clearDeviceOrientationOverride() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.clearDeviceOrientationOverride", Map.copyOf(params));
    }

    /**
     * Clears the overridden Geolocation Position and Error.
     */
    @Deprecated()
    public static Command<Void> clearGeolocationOverride() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.clearGeolocationOverride", Map.copyOf(params));
    }

    /**
     * Creates an isolated world for the given frame.
     */
    public static Command<org.openqa.selenium.devtools.v142.runtime.model.ExecutionContextId> createIsolatedWorld(org.openqa.selenium.devtools.v142.page.model.FrameId frameId, java.util.Optional<java.lang.String> worldName, java.util.Optional<java.lang.Boolean> grantUniveralAccess) {
        java.util.Objects.requireNonNull(frameId, "frameId is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("frameId", frameId);
        worldName.ifPresent(p -> params.put("worldName", p));
        grantUniveralAccess.ifPresent(p -> params.put("grantUniveralAccess", p));
        return new Command<>("Page.createIsolatedWorld", Map.copyOf(params), ConverterFunctions.map("executionContextId", org.openqa.selenium.devtools.v142.runtime.model.ExecutionContextId.class));
    }

    /**
     * Deletes browser cookie with given name, domain and path.
     */
    @Beta()
    @Deprecated()
    public static Command<Void> deleteCookie(java.lang.String cookieName, java.lang.String url) {
        java.util.Objects.requireNonNull(cookieName, "cookieName is required");
        java.util.Objects.requireNonNull(url, "url is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("cookieName", cookieName);
        params.put("url", url);
        return new Command<>("Page.deleteCookie", Map.copyOf(params));
    }

    /**
     * Disables page domain notifications.
     */
    public static Command<Void> disable() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.disable", Map.copyOf(params));
    }

    /**
     * Enables page domain notifications.
     */
    public static Command<Void> enable(java.util.Optional<java.lang.Boolean> enableFileChooserOpenedEvent) {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        enableFileChooserOpenedEvent.ifPresent(p -> params.put("enableFileChooserOpenedEvent", p));
        return new Command<>("Page.enable", Map.copyOf(params));
    }

    public static class GetAppManifestResponse {

        private final java.lang.String url;

        private final java.util.List<org.openqa.selenium.devtools.v142.page.model.AppManifestError> errors;

        private final java.util.Optional<java.lang.String> data;

        private final java.util.Optional<org.openqa.selenium.devtools.v142.page.model.AppManifestParsedProperties> parsed;

        private final org.openqa.selenium.devtools.v142.page.model.WebAppManifest manifest;

        public GetAppManifestResponse(java.lang.String url, java.util.List<org.openqa.selenium.devtools.v142.page.model.AppManifestError> errors, java.util.Optional<java.lang.String> data, java.util.Optional<org.openqa.selenium.devtools.v142.page.model.AppManifestParsedProperties> parsed, org.openqa.selenium.devtools.v142.page.model.WebAppManifest manifest) {
            this.url = java.util.Objects.requireNonNull(url, "url is required");
            this.errors = java.util.Objects.requireNonNull(errors, "errors is required");
            this.data = data;
            this.parsed = parsed;
            this.manifest = java.util.Objects.requireNonNull(manifest, "manifest is required");
        }

        /**
         * Manifest location.
         */
        public java.lang.String getUrl() {
            return url;
        }

        public java.util.List<org.openqa.selenium.devtools.v142.page.model.AppManifestError> getErrors() {
            return errors;
        }

        /**
         * Manifest content.
         */
        public java.util.Optional<java.lang.String> getData() {
            return data;
        }

        /**
         * Parsed manifest properties. Deprecated, use manifest instead.
         */
        public java.util.Optional<org.openqa.selenium.devtools.v142.page.model.AppManifestParsedProperties> getParsed() {
            return parsed;
        }

        public org.openqa.selenium.devtools.v142.page.model.WebAppManifest getManifest() {
            return manifest;
        }

        private static GetAppManifestResponse fromJson(JsonInput input) {
            java.lang.String url = null;
            java.util.List<org.openqa.selenium.devtools.v142.page.model.AppManifestError> errors = null;
            java.util.Optional<java.lang.String> data = java.util.Optional.empty();
            java.util.Optional<org.openqa.selenium.devtools.v142.page.model.AppManifestParsedProperties> parsed = java.util.Optional.empty();
            org.openqa.selenium.devtools.v142.page.model.WebAppManifest manifest = null;
            input.beginObject();
            while (input.hasNext()) {
                switch(input.nextName()) {
                    case "url":
                        url = input.nextString();
                        break;
                    case "errors":
                        errors = input.readArray(org.openqa.selenium.devtools.v142.page.model.AppManifestError.class);
                        break;
                    case "data":
                        data = java.util.Optional.ofNullable(input.nextString());
                        break;
                    case "parsed":
                        parsed = java.util.Optional.ofNullable(input.read(org.openqa.selenium.devtools.v142.page.model.AppManifestParsedProperties.class));
                        break;
                    case "manifest":
                        manifest = input.read(org.openqa.selenium.devtools.v142.page.model.WebAppManifest.class);
                        break;
                    default:
                        input.skipValue();
                        break;
                }
            }
            input.endObject();
            return new GetAppManifestResponse(url, errors, data, parsed, manifest);
        }
    }

    /**
     * Gets the processed manifest for this current document.
     *   This API always waits for the manifest to be loaded.
     *   If manifestId is provided, and it does not match the manifest of the
     *     current document, this API errors out.
     *   If there is not a loaded page, this API errors out immediately.
     */
    public static Command<org.openqa.selenium.devtools.v142.page.Page.GetAppManifestResponse> getAppManifest(java.util.Optional<java.lang.String> manifestId) {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        manifestId.ifPresent(p -> params.put("manifestId", p));
        return new Command<>("Page.getAppManifest", Map.copyOf(params), input -> input.read(org.openqa.selenium.devtools.v142.page.Page.GetAppManifestResponse.class));
    }

    @Beta()
    public static Command<java.util.List<org.openqa.selenium.devtools.v142.page.model.InstallabilityError>> getInstallabilityErrors() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.getInstallabilityErrors", Map.copyOf(params), ConverterFunctions.map("installabilityErrors", input -> input.readArray(org.openqa.selenium.devtools.v142.page.model.InstallabilityError.class)));
    }

    /**
     * Deprecated because it's not guaranteed that the returned icon is in fact the one used for PWA installation.
     */
    @Beta()
    @Deprecated()
    public static Command<java.lang.String> getManifestIcons() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.getManifestIcons", Map.copyOf(params), ConverterFunctions.map("primaryIcon", java.lang.String.class));
    }

    public static class GetAppIdResponse {

        private final java.util.Optional<java.lang.String> appId;

        private final java.util.Optional<java.lang.String> recommendedId;

        public GetAppIdResponse(java.util.Optional<java.lang.String> appId, java.util.Optional<java.lang.String> recommendedId) {
            this.appId = appId;
            this.recommendedId = recommendedId;
        }

        /**
         * App id, either from manifest's id attribute or computed from start_url
         */
        public java.util.Optional<java.lang.String> getAppId() {
            return appId;
        }

        /**
         * Recommendation for manifest's id attribute to match current id computed from start_url
         */
        public java.util.Optional<java.lang.String> getRecommendedId() {
            return recommendedId;
        }

        private static GetAppIdResponse fromJson(JsonInput input) {
            java.util.Optional<java.lang.String> appId = java.util.Optional.empty();
            java.util.Optional<java.lang.String> recommendedId = java.util.Optional.empty();
            input.beginObject();
            while (input.hasNext()) {
                switch(input.nextName()) {
                    case "appId":
                        appId = java.util.Optional.ofNullable(input.nextString());
                        break;
                    case "recommendedId":
                        recommendedId = java.util.Optional.ofNullable(input.nextString());
                        break;
                    default:
                        input.skipValue();
                        break;
                }
            }
            input.endObject();
            return new GetAppIdResponse(appId, recommendedId);
        }
    }

    /**
     * Returns the unique (PWA) app id.
     * Only returns values if the feature flag 'WebAppEnableManifestId' is enabled
     */
    @Beta()
    public static Command<org.openqa.selenium.devtools.v142.page.Page.GetAppIdResponse> getAppId() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.getAppId", Map.copyOf(params), input -> input.read(org.openqa.selenium.devtools.v142.page.Page.GetAppIdResponse.class));
    }

    @Beta()
    public static Command<org.openqa.selenium.devtools.v142.page.model.AdScriptAncestry> getAdScriptAncestry(org.openqa.selenium.devtools.v142.page.model.FrameId frameId) {
        java.util.Objects.requireNonNull(frameId, "frameId is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("frameId", frameId);
        return new Command<>("Page.getAdScriptAncestry", Map.copyOf(params), ConverterFunctions.map("adScriptAncestry", org.openqa.selenium.devtools.v142.page.model.AdScriptAncestry.class));
    }

    /**
     * Returns present frame tree structure.
     */
    public static Command<org.openqa.selenium.devtools.v142.page.model.FrameTree> getFrameTree() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.getFrameTree", Map.copyOf(params), ConverterFunctions.map("frameTree", org.openqa.selenium.devtools.v142.page.model.FrameTree.class));
    }

    public static class GetLayoutMetricsResponse {

        private final org.openqa.selenium.devtools.v142.page.model.LayoutViewport layoutViewport;

        private final org.openqa.selenium.devtools.v142.page.model.VisualViewport visualViewport;

        private final org.openqa.selenium.devtools.v142.dom.model.Rect contentSize;

        private final org.openqa.selenium.devtools.v142.page.model.LayoutViewport cssLayoutViewport;

        private final org.openqa.selenium.devtools.v142.page.model.VisualViewport cssVisualViewport;

        private final org.openqa.selenium.devtools.v142.dom.model.Rect cssContentSize;

        public GetLayoutMetricsResponse(org.openqa.selenium.devtools.v142.page.model.LayoutViewport layoutViewport, org.openqa.selenium.devtools.v142.page.model.VisualViewport visualViewport, org.openqa.selenium.devtools.v142.dom.model.Rect contentSize, org.openqa.selenium.devtools.v142.page.model.LayoutViewport cssLayoutViewport, org.openqa.selenium.devtools.v142.page.model.VisualViewport cssVisualViewport, org.openqa.selenium.devtools.v142.dom.model.Rect cssContentSize) {
            this.layoutViewport = java.util.Objects.requireNonNull(layoutViewport, "layoutViewport is required");
            this.visualViewport = java.util.Objects.requireNonNull(visualViewport, "visualViewport is required");
            this.contentSize = java.util.Objects.requireNonNull(contentSize, "contentSize is required");
            this.cssLayoutViewport = java.util.Objects.requireNonNull(cssLayoutViewport, "cssLayoutViewport is required");
            this.cssVisualViewport = java.util.Objects.requireNonNull(cssVisualViewport, "cssVisualViewport is required");
            this.cssContentSize = java.util.Objects.requireNonNull(cssContentSize, "cssContentSize is required");
        }

        /**
         * Deprecated metrics relating to the layout viewport. Is in device pixels. Use `cssLayoutViewport` instead.
         */
        public org.openqa.selenium.devtools.v142.page.model.LayoutViewport getLayoutViewport() {
            return layoutViewport;
        }

        /**
         * Deprecated metrics relating to the visual viewport. Is in device pixels. Use `cssVisualViewport` instead.
         */
        public org.openqa.selenium.devtools.v142.page.model.VisualViewport getVisualViewport() {
            return visualViewport;
        }

        /**
         * Deprecated size of scrollable area. Is in DP. Use `cssContentSize` instead.
         */
        public org.openqa.selenium.devtools.v142.dom.model.Rect getContentSize() {
            return contentSize;
        }

        /**
         * Metrics relating to the layout viewport in CSS pixels.
         */
        public org.openqa.selenium.devtools.v142.page.model.LayoutViewport getCssLayoutViewport() {
            return cssLayoutViewport;
        }

        /**
         * Metrics relating to the visual viewport in CSS pixels.
         */
        public org.openqa.selenium.devtools.v142.page.model.VisualViewport getCssVisualViewport() {
            return cssVisualViewport;
        }

        /**
         * Size of scrollable area in CSS pixels.
         */
        public org.openqa.selenium.devtools.v142.dom.model.Rect getCssContentSize() {
            return cssContentSize;
        }

        private static GetLayoutMetricsResponse fromJson(JsonInput input) {
            org.openqa.selenium.devtools.v142.page.model.LayoutViewport layoutViewport = null;
            org.openqa.selenium.devtools.v142.page.model.VisualViewport visualViewport = null;
            org.openqa.selenium.devtools.v142.dom.model.Rect contentSize = null;
            org.openqa.selenium.devtools.v142.page.model.LayoutViewport cssLayoutViewport = null;
            org.openqa.selenium.devtools.v142.page.model.VisualViewport cssVisualViewport = null;
            org.openqa.selenium.devtools.v142.dom.model.Rect cssContentSize = null;
            input.beginObject();
            while (input.hasNext()) {
                switch(input.nextName()) {
                    case "layoutViewport":
                        layoutViewport = input.read(org.openqa.selenium.devtools.v142.page.model.LayoutViewport.class);
                        break;
                    case "visualViewport":
                        visualViewport = input.read(org.openqa.selenium.devtools.v142.page.model.VisualViewport.class);
                        break;
                    case "contentSize":
                        contentSize = input.read(org.openqa.selenium.devtools.v142.dom.model.Rect.class);
                        break;
                    case "cssLayoutViewport":
                        cssLayoutViewport = input.read(org.openqa.selenium.devtools.v142.page.model.LayoutViewport.class);
                        break;
                    case "cssVisualViewport":
                        cssVisualViewport = input.read(org.openqa.selenium.devtools.v142.page.model.VisualViewport.class);
                        break;
                    case "cssContentSize":
                        cssContentSize = input.read(org.openqa.selenium.devtools.v142.dom.model.Rect.class);
                        break;
                    default:
                        input.skipValue();
                        break;
                }
            }
            input.endObject();
            return new GetLayoutMetricsResponse(layoutViewport, visualViewport, contentSize, cssLayoutViewport, cssVisualViewport, cssContentSize);
        }
    }

    /**
     * Returns metrics relating to the layouting of the page, such as viewport bounds/scale.
     */
    public static Command<org.openqa.selenium.devtools.v142.page.Page.GetLayoutMetricsResponse> getLayoutMetrics() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.getLayoutMetrics", Map.copyOf(params), input -> input.read(org.openqa.selenium.devtools.v142.page.Page.GetLayoutMetricsResponse.class));
    }

    public static class GetNavigationHistoryResponse {

        private final java.lang.Integer currentIndex;

        private final java.util.List<org.openqa.selenium.devtools.v142.page.model.NavigationEntry> entries;

        public GetNavigationHistoryResponse(java.lang.Integer currentIndex, java.util.List<org.openqa.selenium.devtools.v142.page.model.NavigationEntry> entries) {
            this.currentIndex = java.util.Objects.requireNonNull(currentIndex, "currentIndex is required");
            this.entries = java.util.Objects.requireNonNull(entries, "entries is required");
        }

        /**
         * Index of the current navigation history entry.
         */
        public java.lang.Integer getCurrentIndex() {
            return currentIndex;
        }

        /**
         * Array of navigation history entries.
         */
        public java.util.List<org.openqa.selenium.devtools.v142.page.model.NavigationEntry> getEntries() {
            return entries;
        }

        private static GetNavigationHistoryResponse fromJson(JsonInput input) {
            java.lang.Integer currentIndex = 0;
            java.util.List<org.openqa.selenium.devtools.v142.page.model.NavigationEntry> entries = null;
            input.beginObject();
            while (input.hasNext()) {
                switch(input.nextName()) {
                    case "currentIndex":
                        currentIndex = input.nextNumber().intValue();
                        break;
                    case "entries":
                        entries = input.readArray(org.openqa.selenium.devtools.v142.page.model.NavigationEntry.class);
                        break;
                    default:
                        input.skipValue();
                        break;
                }
            }
            input.endObject();
            return new GetNavigationHistoryResponse(currentIndex, entries);
        }
    }

    /**
     * Returns navigation history for the current page.
     */
    public static Command<org.openqa.selenium.devtools.v142.page.Page.GetNavigationHistoryResponse> getNavigationHistory() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.getNavigationHistory", Map.copyOf(params), input -> input.read(org.openqa.selenium.devtools.v142.page.Page.GetNavigationHistoryResponse.class));
    }

    /**
     * Resets navigation history for the current page.
     */
    public static Command<Void> resetNavigationHistory() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.resetNavigationHistory", Map.copyOf(params));
    }

    public static class GetResourceContentResponse {

        private final java.lang.String content;

        private final java.lang.Boolean base64Encoded;

        public GetResourceContentResponse(java.lang.String content, java.lang.Boolean base64Encoded) {
            this.content = java.util.Objects.requireNonNull(content, "content is required");
            this.base64Encoded = java.util.Objects.requireNonNull(base64Encoded, "base64Encoded is required");
        }

        /**
         * Resource content.
         */
        public java.lang.String getContent() {
            return content;
        }

        /**
         * True, if content was served as base64.
         */
        public java.lang.Boolean getBase64Encoded() {
            return base64Encoded;
        }

        private static GetResourceContentResponse fromJson(JsonInput input) {
            java.lang.String content = null;
            java.lang.Boolean base64Encoded = false;
            input.beginObject();
            while (input.hasNext()) {
                switch(input.nextName()) {
                    case "content":
                        content = input.nextString();
                        break;
                    case "base64Encoded":
                        base64Encoded = input.nextBoolean();
                        break;
                    default:
                        input.skipValue();
                        break;
                }
            }
            input.endObject();
            return new GetResourceContentResponse(content, base64Encoded);
        }
    }

    /**
     * Returns content of the given resource.
     */
    @Beta()
    public static Command<org.openqa.selenium.devtools.v142.page.Page.GetResourceContentResponse> getResourceContent(org.openqa.selenium.devtools.v142.page.model.FrameId frameId, java.lang.String url) {
        java.util.Objects.requireNonNull(frameId, "frameId is required");
        java.util.Objects.requireNonNull(url, "url is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("frameId", frameId);
        params.put("url", url);
        return new Command<>("Page.getResourceContent", Map.copyOf(params), input -> input.read(org.openqa.selenium.devtools.v142.page.Page.GetResourceContentResponse.class));
    }

    /**
     * Returns present frame / resource tree structure.
     */
    @Beta()
    public static Command<org.openqa.selenium.devtools.v142.page.model.FrameResourceTree> getResourceTree() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.getResourceTree", Map.copyOf(params), ConverterFunctions.map("frameTree", org.openqa.selenium.devtools.v142.page.model.FrameResourceTree.class));
    }

    /**
     * Accepts or dismisses a JavaScript initiated dialog (alert, confirm, prompt, or onbeforeunload).
     */
    public static Command<Void> handleJavaScriptDialog(java.lang.Boolean accept, java.util.Optional<java.lang.String> promptText) {
        java.util.Objects.requireNonNull(accept, "accept is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("accept", accept);
        promptText.ifPresent(p -> params.put("promptText", p));
        return new Command<>("Page.handleJavaScriptDialog", Map.copyOf(params));
    }

    public static class NavigateResponse {

        private final org.openqa.selenium.devtools.v142.page.model.FrameId frameId;

        private final java.util.Optional<org.openqa.selenium.devtools.v142.network.model.LoaderId> loaderId;

        private final java.util.Optional<java.lang.String> errorText;

        private final java.util.Optional<java.lang.Boolean> isDownload;

        public NavigateResponse(org.openqa.selenium.devtools.v142.page.model.FrameId frameId, java.util.Optional<org.openqa.selenium.devtools.v142.network.model.LoaderId> loaderId, java.util.Optional<java.lang.String> errorText, java.util.Optional<java.lang.Boolean> isDownload) {
            this.frameId = java.util.Objects.requireNonNull(frameId, "frameId is required");
            this.loaderId = loaderId;
            this.errorText = errorText;
            this.isDownload = isDownload;
        }

        /**
         * Frame id that has navigated (or failed to navigate)
         */
        public org.openqa.selenium.devtools.v142.page.model.FrameId getFrameId() {
            return frameId;
        }

        /**
         * Loader identifier. This is omitted in case of same-document navigation,
         * as the previously committed loaderId would not change.
         */
        public java.util.Optional<org.openqa.selenium.devtools.v142.network.model.LoaderId> getLoaderId() {
            return loaderId;
        }

        /**
         * User friendly error message, present if and only if navigation has failed.
         */
        public java.util.Optional<java.lang.String> getErrorText() {
            return errorText;
        }

        /**
         * Whether the navigation resulted in a download.
         */
        public java.util.Optional<java.lang.Boolean> getIsDownload() {
            return isDownload;
        }

        private static NavigateResponse fromJson(JsonInput input) {
            org.openqa.selenium.devtools.v142.page.model.FrameId frameId = null;
            java.util.Optional<org.openqa.selenium.devtools.v142.network.model.LoaderId> loaderId = java.util.Optional.empty();
            java.util.Optional<java.lang.String> errorText = java.util.Optional.empty();
            java.util.Optional<java.lang.Boolean> isDownload = java.util.Optional.empty();
            input.beginObject();
            while (input.hasNext()) {
                switch(input.nextName()) {
                    case "frameId":
                        frameId = input.read(org.openqa.selenium.devtools.v142.page.model.FrameId.class);
                        break;
                    case "loaderId":
                        loaderId = java.util.Optional.ofNullable(input.read(org.openqa.selenium.devtools.v142.network.model.LoaderId.class));
                        break;
                    case "errorText":
                        errorText = java.util.Optional.ofNullable(input.nextString());
                        break;
                    case "isDownload":
                        isDownload = java.util.Optional.ofNullable(input.nextBoolean());
                        break;
                    default:
                        input.skipValue();
                        break;
                }
            }
            input.endObject();
            return new NavigateResponse(frameId, loaderId, errorText, isDownload);
        }
    }

    /**
     * Navigates current page to the given URL.
     */
    public static Command<org.openqa.selenium.devtools.v142.page.Page.NavigateResponse> navigate(java.lang.String url, java.util.Optional<java.lang.String> referrer, java.util.Optional<org.openqa.selenium.devtools.v142.page.model.TransitionType> transitionType, java.util.Optional<org.openqa.selenium.devtools.v142.page.model.FrameId> frameId, java.util.Optional<org.openqa.selenium.devtools.v142.page.model.ReferrerPolicy> referrerPolicy) {
        java.util.Objects.requireNonNull(url, "url is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("url", url);
        referrer.ifPresent(p -> params.put("referrer", p));
        transitionType.ifPresent(p -> params.put("transitionType", p));
        frameId.ifPresent(p -> params.put("frameId", p));
        referrerPolicy.ifPresent(p -> params.put("referrerPolicy", p));
        return new Command<>("Page.navigate", Map.copyOf(params), input -> input.read(org.openqa.selenium.devtools.v142.page.Page.NavigateResponse.class));
    }

    /**
     * Navigates current page to the given history entry.
     */
    public static Command<Void> navigateToHistoryEntry(java.lang.Integer entryId) {
        java.util.Objects.requireNonNull(entryId, "entryId is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("entryId", entryId);
        return new Command<>("Page.navigateToHistoryEntry", Map.copyOf(params));
    }

    public static class PrintToPDFResponse {

        private final java.lang.String data;

        private final java.util.Optional<org.openqa.selenium.devtools.v142.io.model.StreamHandle> stream;

        public PrintToPDFResponse(java.lang.String data, java.util.Optional<org.openqa.selenium.devtools.v142.io.model.StreamHandle> stream) {
            this.data = java.util.Objects.requireNonNull(data, "data is required");
            this.stream = stream;
        }

        /**
         * Base64-encoded pdf data. Empty if |returnAsStream| is specified.
         */
        public java.lang.String getData() {
            return data;
        }

        /**
         * A handle of the stream that holds resulting PDF data.
         */
        public java.util.Optional<org.openqa.selenium.devtools.v142.io.model.StreamHandle> getStream() {
            return stream;
        }

        private static PrintToPDFResponse fromJson(JsonInput input) {
            java.lang.String data = null;
            java.util.Optional<org.openqa.selenium.devtools.v142.io.model.StreamHandle> stream = java.util.Optional.empty();
            input.beginObject();
            while (input.hasNext()) {
                switch(input.nextName()) {
                    case "data":
                        data = input.nextString();
                        break;
                    case "stream":
                        stream = java.util.Optional.ofNullable(input.read(org.openqa.selenium.devtools.v142.io.model.StreamHandle.class));
                        break;
                    default:
                        input.skipValue();
                        break;
                }
            }
            input.endObject();
            return new PrintToPDFResponse(data, stream);
        }
    }

    public enum PrintToPDFTransferMode {

        RETURNASBASE64("ReturnAsBase64"), RETURNASSTREAM("ReturnAsStream");

        private String value;

        PrintToPDFTransferMode(String value) {
            this.value = value;
        }

        public static PrintToPDFTransferMode fromString(String s) {
            return java.util.Arrays.stream(PrintToPDFTransferMode.values()).filter(rs -> rs.value.equalsIgnoreCase(s)).findFirst().orElseThrow(() -> new org.openqa.selenium.devtools.DevToolsException("Given value " + s + " is not found within PrintToPDFTransferMode "));
        }

        public String toString() {
            return value;
        }

        public String toJson() {
            return value;
        }

        private static PrintToPDFTransferMode fromJson(JsonInput input) {
            return fromString(input.nextString());
        }
    }

    /**
     * Print page as PDF.
     */
    public static Command<org.openqa.selenium.devtools.v142.page.Page.PrintToPDFResponse> printToPDF(java.util.Optional<java.lang.Boolean> landscape, java.util.Optional<java.lang.Boolean> displayHeaderFooter, java.util.Optional<java.lang.Boolean> printBackground, java.util.Optional<java.lang.Number> scale, java.util.Optional<java.lang.Number> paperWidth, java.util.Optional<java.lang.Number> paperHeight, java.util.Optional<java.lang.Number> marginTop, java.util.Optional<java.lang.Number> marginBottom, java.util.Optional<java.lang.Number> marginLeft, java.util.Optional<java.lang.Number> marginRight, java.util.Optional<java.lang.String> pageRanges, java.util.Optional<java.lang.String> headerTemplate, java.util.Optional<java.lang.String> footerTemplate, java.util.Optional<java.lang.Boolean> preferCSSPageSize, java.util.Optional<PrintToPDFTransferMode> transferMode, java.util.Optional<java.lang.Boolean> generateTaggedPDF, java.util.Optional<java.lang.Boolean> generateDocumentOutline) {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        landscape.ifPresent(p -> params.put("landscape", p));
        displayHeaderFooter.ifPresent(p -> params.put("displayHeaderFooter", p));
        printBackground.ifPresent(p -> params.put("printBackground", p));
        scale.ifPresent(p -> params.put("scale", p));
        paperWidth.ifPresent(p -> params.put("paperWidth", p));
        paperHeight.ifPresent(p -> params.put("paperHeight", p));
        marginTop.ifPresent(p -> params.put("marginTop", p));
        marginBottom.ifPresent(p -> params.put("marginBottom", p));
        marginLeft.ifPresent(p -> params.put("marginLeft", p));
        marginRight.ifPresent(p -> params.put("marginRight", p));
        pageRanges.ifPresent(p -> params.put("pageRanges", p));
        headerTemplate.ifPresent(p -> params.put("headerTemplate", p));
        footerTemplate.ifPresent(p -> params.put("footerTemplate", p));
        preferCSSPageSize.ifPresent(p -> params.put("preferCSSPageSize", p));
        transferMode.ifPresent(p -> params.put("transferMode", p));
        generateTaggedPDF.ifPresent(p -> params.put("generateTaggedPDF", p));
        generateDocumentOutline.ifPresent(p -> params.put("generateDocumentOutline", p));
        return new Command<>("Page.printToPDF", Map.copyOf(params), input -> input.read(org.openqa.selenium.devtools.v142.page.Page.PrintToPDFResponse.class));
    }

    /**
     * Reloads given page optionally ignoring the cache.
     */
    public static Command<Void> reload(java.util.Optional<java.lang.Boolean> ignoreCache, java.util.Optional<java.lang.String> scriptToEvaluateOnLoad, java.util.Optional<org.openqa.selenium.devtools.v142.network.model.LoaderId> loaderId) {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        ignoreCache.ifPresent(p -> params.put("ignoreCache", p));
        scriptToEvaluateOnLoad.ifPresent(p -> params.put("scriptToEvaluateOnLoad", p));
        loaderId.ifPresent(p -> params.put("loaderId", p));
        return new Command<>("Page.reload", Map.copyOf(params));
    }

    /**
     * Deprecated, please use removeScriptToEvaluateOnNewDocument instead.
     */
    @Beta()
    @Deprecated()
    public static Command<Void> removeScriptToEvaluateOnLoad(org.openqa.selenium.devtools.v142.page.model.ScriptIdentifier identifier) {
        java.util.Objects.requireNonNull(identifier, "identifier is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("identifier", identifier);
        return new Command<>("Page.removeScriptToEvaluateOnLoad", Map.copyOf(params));
    }

    /**
     * Removes given script from the list.
     */
    public static Command<Void> removeScriptToEvaluateOnNewDocument(org.openqa.selenium.devtools.v142.page.model.ScriptIdentifier identifier) {
        java.util.Objects.requireNonNull(identifier, "identifier is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("identifier", identifier);
        return new Command<>("Page.removeScriptToEvaluateOnNewDocument", Map.copyOf(params));
    }

    /**
     * Acknowledges that a screencast frame has been received by the frontend.
     */
    @Beta()
    public static Command<Void> screencastFrameAck(java.lang.Integer sessionId) {
        java.util.Objects.requireNonNull(sessionId, "sessionId is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("sessionId", sessionId);
        return new Command<>("Page.screencastFrameAck", Map.copyOf(params));
    }

    /**
     * Searches for given string in resource content.
     */
    @Beta()
    public static Command<java.util.List<org.openqa.selenium.devtools.v142.debugger.model.SearchMatch>> searchInResource(org.openqa.selenium.devtools.v142.page.model.FrameId frameId, java.lang.String url, java.lang.String query, java.util.Optional<java.lang.Boolean> caseSensitive, java.util.Optional<java.lang.Boolean> isRegex) {
        java.util.Objects.requireNonNull(frameId, "frameId is required");
        java.util.Objects.requireNonNull(url, "url is required");
        java.util.Objects.requireNonNull(query, "query is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("frameId", frameId);
        params.put("url", url);
        params.put("query", query);
        caseSensitive.ifPresent(p -> params.put("caseSensitive", p));
        isRegex.ifPresent(p -> params.put("isRegex", p));
        return new Command<>("Page.searchInResource", Map.copyOf(params), ConverterFunctions.map("result", input -> input.readArray(org.openqa.selenium.devtools.v142.debugger.model.SearchMatch.class)));
    }

    /**
     * Enable Chrome's experimental ad filter on all sites.
     */
    @Beta()
    public static Command<Void> setAdBlockingEnabled(java.lang.Boolean enabled) {
        java.util.Objects.requireNonNull(enabled, "enabled is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("enabled", enabled);
        return new Command<>("Page.setAdBlockingEnabled", Map.copyOf(params));
    }

    /**
     * Enable page Content Security Policy by-passing.
     */
    public static Command<Void> setBypassCSP(java.lang.Boolean enabled) {
        java.util.Objects.requireNonNull(enabled, "enabled is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("enabled", enabled);
        return new Command<>("Page.setBypassCSP", Map.copyOf(params));
    }

    /**
     * Get Permissions Policy state on given frame.
     */
    @Beta()
    public static Command<java.util.List<org.openqa.selenium.devtools.v142.page.model.PermissionsPolicyFeatureState>> getPermissionsPolicyState(org.openqa.selenium.devtools.v142.page.model.FrameId frameId) {
        java.util.Objects.requireNonNull(frameId, "frameId is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("frameId", frameId);
        return new Command<>("Page.getPermissionsPolicyState", Map.copyOf(params), ConverterFunctions.map("states", input -> input.readArray(org.openqa.selenium.devtools.v142.page.model.PermissionsPolicyFeatureState.class)));
    }

    /**
     * Get Origin Trials on given frame.
     */
    @Beta()
    public static Command<java.util.List<org.openqa.selenium.devtools.v142.page.model.OriginTrial>> getOriginTrials(org.openqa.selenium.devtools.v142.page.model.FrameId frameId) {
        java.util.Objects.requireNonNull(frameId, "frameId is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("frameId", frameId);
        return new Command<>("Page.getOriginTrials", Map.copyOf(params), ConverterFunctions.map("originTrials", input -> input.readArray(org.openqa.selenium.devtools.v142.page.model.OriginTrial.class)));
    }

    /**
     * Overrides the values of device screen dimensions (window.screen.width, window.screen.height,
     * window.innerWidth, window.innerHeight, and "device-width"/"device-height"-related CSS media
     * query results).
     */
    @Beta()
    @Deprecated()
    public static Command<Void> setDeviceMetricsOverride(java.lang.Integer width, java.lang.Integer height, java.lang.Number deviceScaleFactor, java.lang.Boolean mobile, java.util.Optional<java.lang.Number> scale, java.util.Optional<java.lang.Integer> screenWidth, java.util.Optional<java.lang.Integer> screenHeight, java.util.Optional<java.lang.Integer> positionX, java.util.Optional<java.lang.Integer> positionY, java.util.Optional<java.lang.Boolean> dontSetVisibleSize, java.util.Optional<org.openqa.selenium.devtools.v142.emulation.model.ScreenOrientation> screenOrientation, java.util.Optional<org.openqa.selenium.devtools.v142.page.model.Viewport> viewport) {
        java.util.Objects.requireNonNull(width, "width is required");
        java.util.Objects.requireNonNull(height, "height is required");
        java.util.Objects.requireNonNull(deviceScaleFactor, "deviceScaleFactor is required");
        java.util.Objects.requireNonNull(mobile, "mobile is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("width", width);
        params.put("height", height);
        params.put("deviceScaleFactor", deviceScaleFactor);
        params.put("mobile", mobile);
        scale.ifPresent(p -> params.put("scale", p));
        screenWidth.ifPresent(p -> params.put("screenWidth", p));
        screenHeight.ifPresent(p -> params.put("screenHeight", p));
        positionX.ifPresent(p -> params.put("positionX", p));
        positionY.ifPresent(p -> params.put("positionY", p));
        dontSetVisibleSize.ifPresent(p -> params.put("dontSetVisibleSize", p));
        screenOrientation.ifPresent(p -> params.put("screenOrientation", p));
        viewport.ifPresent(p -> params.put("viewport", p));
        return new Command<>("Page.setDeviceMetricsOverride", Map.copyOf(params));
    }

    /**
     * Overrides the Device Orientation.
     */
    @Beta()
    @Deprecated()
    public static Command<Void> setDeviceOrientationOverride(java.lang.Number alpha, java.lang.Number beta, java.lang.Number gamma) {
        java.util.Objects.requireNonNull(alpha, "alpha is required");
        java.util.Objects.requireNonNull(beta, "beta is required");
        java.util.Objects.requireNonNull(gamma, "gamma is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("alpha", alpha);
        params.put("beta", beta);
        params.put("gamma", gamma);
        return new Command<>("Page.setDeviceOrientationOverride", Map.copyOf(params));
    }

    /**
     * Set generic font families.
     */
    @Beta()
    public static Command<Void> setFontFamilies(org.openqa.selenium.devtools.v142.page.model.FontFamilies fontFamilies, java.util.Optional<java.util.List<org.openqa.selenium.devtools.v142.page.model.ScriptFontFamilies>> forScripts) {
        java.util.Objects.requireNonNull(fontFamilies, "fontFamilies is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("fontFamilies", fontFamilies);
        forScripts.ifPresent(p -> params.put("forScripts", p));
        return new Command<>("Page.setFontFamilies", Map.copyOf(params));
    }

    /**
     * Set default font sizes.
     */
    @Beta()
    public static Command<Void> setFontSizes(org.openqa.selenium.devtools.v142.page.model.FontSizes fontSizes) {
        java.util.Objects.requireNonNull(fontSizes, "fontSizes is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("fontSizes", fontSizes);
        return new Command<>("Page.setFontSizes", Map.copyOf(params));
    }

    /**
     * Sets given markup as the document's HTML.
     */
    public static Command<Void> setDocumentContent(org.openqa.selenium.devtools.v142.page.model.FrameId frameId, java.lang.String html) {
        java.util.Objects.requireNonNull(frameId, "frameId is required");
        java.util.Objects.requireNonNull(html, "html is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("frameId", frameId);
        params.put("html", html);
        return new Command<>("Page.setDocumentContent", Map.copyOf(params));
    }

    public enum SetDownloadBehaviorBehavior {

        DENY("deny"), ALLOW("allow"), DEFAULT("default");

        private String value;

        SetDownloadBehaviorBehavior(String value) {
            this.value = value;
        }

        public static SetDownloadBehaviorBehavior fromString(String s) {
            return java.util.Arrays.stream(SetDownloadBehaviorBehavior.values()).filter(rs -> rs.value.equalsIgnoreCase(s)).findFirst().orElseThrow(() -> new org.openqa.selenium.devtools.DevToolsException("Given value " + s + " is not found within SetDownloadBehaviorBehavior "));
        }

        public String toString() {
            return value;
        }

        public String toJson() {
            return value;
        }

        private static SetDownloadBehaviorBehavior fromJson(JsonInput input) {
            return fromString(input.nextString());
        }
    }

    /**
     * Set the behavior when downloading a file.
     */
    @Beta()
    @Deprecated()
    public static Command<Void> setDownloadBehavior(SetDownloadBehaviorBehavior behavior, java.util.Optional<java.lang.String> downloadPath) {
        java.util.Objects.requireNonNull(behavior, "behavior is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("behavior", behavior);
        downloadPath.ifPresent(p -> params.put("downloadPath", p));
        return new Command<>("Page.setDownloadBehavior", Map.copyOf(params));
    }

    /**
     * Overrides the Geolocation Position or Error. Omitting any of the parameters emulates position
     * unavailable.
     */
    @Deprecated()
    public static Command<Void> setGeolocationOverride(java.util.Optional<java.lang.Number> latitude, java.util.Optional<java.lang.Number> longitude, java.util.Optional<java.lang.Number> accuracy) {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        latitude.ifPresent(p -> params.put("latitude", p));
        longitude.ifPresent(p -> params.put("longitude", p));
        accuracy.ifPresent(p -> params.put("accuracy", p));
        return new Command<>("Page.setGeolocationOverride", Map.copyOf(params));
    }

    /**
     * Controls whether page will emit lifecycle events.
     */
    public static Command<Void> setLifecycleEventsEnabled(java.lang.Boolean enabled) {
        java.util.Objects.requireNonNull(enabled, "enabled is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("enabled", enabled);
        return new Command<>("Page.setLifecycleEventsEnabled", Map.copyOf(params));
    }

    public enum SetTouchEmulationEnabledConfiguration {

        MOBILE("mobile"), DESKTOP("desktop");

        private String value;

        SetTouchEmulationEnabledConfiguration(String value) {
            this.value = value;
        }

        public static SetTouchEmulationEnabledConfiguration fromString(String s) {
            return java.util.Arrays.stream(SetTouchEmulationEnabledConfiguration.values()).filter(rs -> rs.value.equalsIgnoreCase(s)).findFirst().orElseThrow(() -> new org.openqa.selenium.devtools.DevToolsException("Given value " + s + " is not found within SetTouchEmulationEnabledConfiguration "));
        }

        public String toString() {
            return value;
        }

        public String toJson() {
            return value;
        }

        private static SetTouchEmulationEnabledConfiguration fromJson(JsonInput input) {
            return fromString(input.nextString());
        }
    }

    /**
     * Toggles mouse event-based touch event emulation.
     */
    @Beta()
    @Deprecated()
    public static Command<Void> setTouchEmulationEnabled(java.lang.Boolean enabled, java.util.Optional<SetTouchEmulationEnabledConfiguration> configuration) {
        java.util.Objects.requireNonNull(enabled, "enabled is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("enabled", enabled);
        configuration.ifPresent(p -> params.put("configuration", p));
        return new Command<>("Page.setTouchEmulationEnabled", Map.copyOf(params));
    }

    public enum StartScreencastFormat {

        JPEG("jpeg"), PNG("png");

        private String value;

        StartScreencastFormat(String value) {
            this.value = value;
        }

        public static StartScreencastFormat fromString(String s) {
            return java.util.Arrays.stream(StartScreencastFormat.values()).filter(rs -> rs.value.equalsIgnoreCase(s)).findFirst().orElseThrow(() -> new org.openqa.selenium.devtools.DevToolsException("Given value " + s + " is not found within StartScreencastFormat "));
        }

        public String toString() {
            return value;
        }

        public String toJson() {
            return value;
        }

        private static StartScreencastFormat fromJson(JsonInput input) {
            return fromString(input.nextString());
        }
    }

    /**
     * Starts sending each frame using the `screencastFrame` event.
     */
    @Beta()
    public static Command<Void> startScreencast(java.util.Optional<StartScreencastFormat> format, java.util.Optional<java.lang.Integer> quality, java.util.Optional<java.lang.Integer> maxWidth, java.util.Optional<java.lang.Integer> maxHeight, java.util.Optional<java.lang.Integer> everyNthFrame) {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        format.ifPresent(p -> params.put("format", p));
        quality.ifPresent(p -> params.put("quality", p));
        maxWidth.ifPresent(p -> params.put("maxWidth", p));
        maxHeight.ifPresent(p -> params.put("maxHeight", p));
        everyNthFrame.ifPresent(p -> params.put("everyNthFrame", p));
        return new Command<>("Page.startScreencast", Map.copyOf(params));
    }

    /**
     * Force the page stop all navigations and pending resource fetches.
     */
    public static Command<Void> stopLoading() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.stopLoading", Map.copyOf(params));
    }

    /**
     * Crashes renderer on the IO thread, generates minidumps.
     */
    @Beta()
    public static Command<Void> crash() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.crash", Map.copyOf(params));
    }

    /**
     * Tries to close page, running its beforeunload hooks, if any.
     */
    public static Command<Void> close() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.close", Map.copyOf(params));
    }

    public enum SetWebLifecycleStateState {

        FROZEN("frozen"), ACTIVE("active");

        private String value;

        SetWebLifecycleStateState(String value) {
            this.value = value;
        }

        public static SetWebLifecycleStateState fromString(String s) {
            return java.util.Arrays.stream(SetWebLifecycleStateState.values()).filter(rs -> rs.value.equalsIgnoreCase(s)).findFirst().orElseThrow(() -> new org.openqa.selenium.devtools.DevToolsException("Given value " + s + " is not found within SetWebLifecycleStateState "));
        }

        public String toString() {
            return value;
        }

        public String toJson() {
            return value;
        }

        private static SetWebLifecycleStateState fromJson(JsonInput input) {
            return fromString(input.nextString());
        }
    }

    /**
     * Tries to update the web lifecycle state of the page.
     * It will transition the page to the given state according to:
     * https://github.com/WICG/web-lifecycle/
     */
    @Beta()
    public static Command<Void> setWebLifecycleState(SetWebLifecycleStateState state) {
        java.util.Objects.requireNonNull(state, "state is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("state", state);
        return new Command<>("Page.setWebLifecycleState", Map.copyOf(params));
    }

    /**
     * Stops sending each frame in the `screencastFrame`.
     */
    @Beta()
    public static Command<Void> stopScreencast() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.stopScreencast", Map.copyOf(params));
    }

    /**
     * Requests backend to produce compilation cache for the specified scripts.
     * `scripts` are appended to the list of scripts for which the cache
     * would be produced. The list may be reset during page navigation.
     * When script with a matching URL is encountered, the cache is optionally
     * produced upon backend discretion, based on internal heuristics.
     * See also: `Page.compilationCacheProduced`.
     */
    @Beta()
    public static Command<Void> produceCompilationCache(java.util.List<org.openqa.selenium.devtools.v142.page.model.CompilationCacheParams> scripts) {
        java.util.Objects.requireNonNull(scripts, "scripts is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("scripts", scripts);
        return new Command<>("Page.produceCompilationCache", Map.copyOf(params));
    }

    /**
     * Seeds compilation cache for given url. Compilation cache does not survive
     * cross-process navigation.
     */
    @Beta()
    public static Command<Void> addCompilationCache(java.lang.String url, java.lang.String data) {
        java.util.Objects.requireNonNull(url, "url is required");
        java.util.Objects.requireNonNull(data, "data is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("url", url);
        params.put("data", data);
        return new Command<>("Page.addCompilationCache", Map.copyOf(params));
    }

    /**
     * Clears seeded compilation cache.
     */
    @Beta()
    public static Command<Void> clearCompilationCache() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.clearCompilationCache", Map.copyOf(params));
    }

    public enum SetSPCTransactionModeMode {

        NONE("none"), AUTOACCEPT("autoAccept"), AUTOCHOOSETOAUTHANOTHERWAY("autoChooseToAuthAnotherWay"), AUTOREJECT("autoReject"), AUTOOPTOUT("autoOptOut");

        private String value;

        SetSPCTransactionModeMode(String value) {
            this.value = value;
        }

        public static SetSPCTransactionModeMode fromString(String s) {
            return java.util.Arrays.stream(SetSPCTransactionModeMode.values()).filter(rs -> rs.value.equalsIgnoreCase(s)).findFirst().orElseThrow(() -> new org.openqa.selenium.devtools.DevToolsException("Given value " + s + " is not found within SetSPCTransactionModeMode "));
        }

        public String toString() {
            return value;
        }

        public String toJson() {
            return value;
        }

        private static SetSPCTransactionModeMode fromJson(JsonInput input) {
            return fromString(input.nextString());
        }
    }

    /**
     * Sets the Secure Payment Confirmation transaction mode.
     * https://w3c.github.io/secure-payment-confirmation/#sctn-automation-set-spc-transaction-mode
     */
    @Beta()
    public static Command<Void> setSPCTransactionMode(SetSPCTransactionModeMode mode) {
        java.util.Objects.requireNonNull(mode, "mode is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("mode", mode);
        return new Command<>("Page.setSPCTransactionMode", Map.copyOf(params));
    }

    public enum SetRPHRegistrationModeMode {

        NONE("none"), AUTOACCEPT("autoAccept"), AUTOREJECT("autoReject");

        private String value;

        SetRPHRegistrationModeMode(String value) {
            this.value = value;
        }

        public static SetRPHRegistrationModeMode fromString(String s) {
            return java.util.Arrays.stream(SetRPHRegistrationModeMode.values()).filter(rs -> rs.value.equalsIgnoreCase(s)).findFirst().orElseThrow(() -> new org.openqa.selenium.devtools.DevToolsException("Given value " + s + " is not found within SetRPHRegistrationModeMode "));
        }

        public String toString() {
            return value;
        }

        public String toJson() {
            return value;
        }

        private static SetRPHRegistrationModeMode fromJson(JsonInput input) {
            return fromString(input.nextString());
        }
    }

    /**
     * Extensions for Custom Handlers API:
     * https://html.spec.whatwg.org/multipage/system-state.html#rph-automation
     */
    @Beta()
    public static Command<Void> setRPHRegistrationMode(SetRPHRegistrationModeMode mode) {
        java.util.Objects.requireNonNull(mode, "mode is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("mode", mode);
        return new Command<>("Page.setRPHRegistrationMode", Map.copyOf(params));
    }

    /**
     * Generates a report for testing.
     */
    @Beta()
    public static Command<Void> generateTestReport(java.lang.String message, java.util.Optional<java.lang.String> group) {
        java.util.Objects.requireNonNull(message, "message is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("message", message);
        group.ifPresent(p -> params.put("group", p));
        return new Command<>("Page.generateTestReport", Map.copyOf(params));
    }

    /**
     * Pauses page execution. Can be resumed using generic Runtime.runIfWaitingForDebugger.
     */
    @Beta()
    public static Command<Void> waitForDebugger() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Page.waitForDebugger", Map.copyOf(params));
    }

    /**
     * Intercept file chooser requests and transfer control to protocol clients.
     * When file chooser interception is enabled, native file chooser dialog is not shown.
     * Instead, a protocol event `Page.fileChooserOpened` is emitted.
     */
    public static Command<Void> setInterceptFileChooserDialog(java.lang.Boolean enabled, java.util.Optional<java.lang.Boolean> cancel) {
        java.util.Objects.requireNonNull(enabled, "enabled is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("enabled", enabled);
        cancel.ifPresent(p -> params.put("cancel", p));
        return new Command<>("Page.setInterceptFileChooserDialog", Map.copyOf(params));
    }

    /**
     * Enable/disable prerendering manually.
     *
     * This command is a short-term solution for https://crbug.com/1440085.
     * See https://docs.google.com/document/d/12HVmFxYj5Jc-eJr5OmWsa2bqTJsbgGLKI6ZIyx0_wpA
     * for more details.
     *
     * TODO(https://crbug.com/1440085): Remove this once Puppeteer supports tab targets.
     */
    @Beta()
    public static Command<Void> setPrerenderingAllowed(java.lang.Boolean isAllowed) {
        java.util.Objects.requireNonNull(isAllowed, "isAllowed is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("isAllowed", isAllowed);
        return new Command<>("Page.setPrerenderingAllowed", Map.copyOf(params));
    }

    public static Event<org.openqa.selenium.devtools.v142.network.model.MonotonicTime> domContentEventFired() {
        return new Event<>("Page.domContentEventFired", ConverterFunctions.map("timestamp", org.openqa.selenium.devtools.v142.network.model.MonotonicTime.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.FileChooserOpened> fileChooserOpened() {
        return new Event<>("Page.fileChooserOpened", input -> input.read(org.openqa.selenium.devtools.v142.page.model.FileChooserOpened.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.FrameAttached> frameAttached() {
        return new Event<>("Page.frameAttached", input -> input.read(org.openqa.selenium.devtools.v142.page.model.FrameAttached.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.FrameId> frameClearedScheduledNavigation() {
        return new Event<>("Page.frameClearedScheduledNavigation", ConverterFunctions.map("frameId", org.openqa.selenium.devtools.v142.page.model.FrameId.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.FrameDetached> frameDetached() {
        return new Event<>("Page.frameDetached", input -> input.read(org.openqa.selenium.devtools.v142.page.model.FrameDetached.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.FrameId> frameSubtreeWillBeDetached() {
        return new Event<>("Page.frameSubtreeWillBeDetached", ConverterFunctions.map("frameId", org.openqa.selenium.devtools.v142.page.model.FrameId.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.FrameNavigated> frameNavigated() {
        return new Event<>("Page.frameNavigated", input -> input.read(org.openqa.selenium.devtools.v142.page.model.FrameNavigated.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.Frame> documentOpened() {
        return new Event<>("Page.documentOpened", ConverterFunctions.map("frame", org.openqa.selenium.devtools.v142.page.model.Frame.class));
    }

    public static Event<Void> frameResized() {
        return new Event<>("Page.frameResized", ConverterFunctions.empty());
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.FrameStartedNavigating> frameStartedNavigating() {
        return new Event<>("Page.frameStartedNavigating", input -> input.read(org.openqa.selenium.devtools.v142.page.model.FrameStartedNavigating.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.FrameRequestedNavigation> frameRequestedNavigation() {
        return new Event<>("Page.frameRequestedNavigation", input -> input.read(org.openqa.selenium.devtools.v142.page.model.FrameRequestedNavigation.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.FrameScheduledNavigation> frameScheduledNavigation() {
        return new Event<>("Page.frameScheduledNavigation", input -> input.read(org.openqa.selenium.devtools.v142.page.model.FrameScheduledNavigation.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.FrameId> frameStartedLoading() {
        return new Event<>("Page.frameStartedLoading", ConverterFunctions.map("frameId", org.openqa.selenium.devtools.v142.page.model.FrameId.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.FrameId> frameStoppedLoading() {
        return new Event<>("Page.frameStoppedLoading", ConverterFunctions.map("frameId", org.openqa.selenium.devtools.v142.page.model.FrameId.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.DownloadWillBegin> downloadWillBegin() {
        return new Event<>("Page.downloadWillBegin", input -> input.read(org.openqa.selenium.devtools.v142.page.model.DownloadWillBegin.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.DownloadProgress> downloadProgress() {
        return new Event<>("Page.downloadProgress", input -> input.read(org.openqa.selenium.devtools.v142.page.model.DownloadProgress.class));
    }

    public static Event<Void> interstitialHidden() {
        return new Event<>("Page.interstitialHidden", ConverterFunctions.empty());
    }

    public static Event<Void> interstitialShown() {
        return new Event<>("Page.interstitialShown", ConverterFunctions.empty());
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.JavascriptDialogClosed> javascriptDialogClosed() {
        return new Event<>("Page.javascriptDialogClosed", input -> input.read(org.openqa.selenium.devtools.v142.page.model.JavascriptDialogClosed.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.JavascriptDialogOpening> javascriptDialogOpening() {
        return new Event<>("Page.javascriptDialogOpening", input -> input.read(org.openqa.selenium.devtools.v142.page.model.JavascriptDialogOpening.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.LifecycleEvent> lifecycleEvent() {
        return new Event<>("Page.lifecycleEvent", input -> input.read(org.openqa.selenium.devtools.v142.page.model.LifecycleEvent.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.BackForwardCacheNotUsed> backForwardCacheNotUsed() {
        return new Event<>("Page.backForwardCacheNotUsed", input -> input.read(org.openqa.selenium.devtools.v142.page.model.BackForwardCacheNotUsed.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.network.model.MonotonicTime> loadEventFired() {
        return new Event<>("Page.loadEventFired", ConverterFunctions.map("timestamp", org.openqa.selenium.devtools.v142.network.model.MonotonicTime.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.NavigatedWithinDocument> navigatedWithinDocument() {
        return new Event<>("Page.navigatedWithinDocument", input -> input.read(org.openqa.selenium.devtools.v142.page.model.NavigatedWithinDocument.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.ScreencastFrame> screencastFrame() {
        return new Event<>("Page.screencastFrame", input -> input.read(org.openqa.selenium.devtools.v142.page.model.ScreencastFrame.class));
    }

    public static Event<java.lang.Boolean> screencastVisibilityChanged() {
        return new Event<>("Page.screencastVisibilityChanged", ConverterFunctions.map("visible", java.lang.Boolean.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.WindowOpen> windowOpen() {
        return new Event<>("Page.windowOpen", input -> input.read(org.openqa.selenium.devtools.v142.page.model.WindowOpen.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.page.model.CompilationCacheProduced> compilationCacheProduced() {
        return new Event<>("Page.compilationCacheProduced", input -> input.read(org.openqa.selenium.devtools.v142.page.model.CompilationCacheProduced.class));
    }
}
