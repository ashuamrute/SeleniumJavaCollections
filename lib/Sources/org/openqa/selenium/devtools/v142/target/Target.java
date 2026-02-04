package org.openqa.selenium.devtools.v142.target;

import org.openqa.selenium.Beta;
import org.openqa.selenium.devtools.Command;
import org.openqa.selenium.devtools.Event;
import org.openqa.selenium.devtools.ConverterFunctions;
import java.util.Map;
import java.util.LinkedHashMap;
import org.openqa.selenium.json.JsonInput;

/**
 * Supports additional targets discovery and allows to attach to them.
 */
public class Target {

    /**
     * Activates (focuses) the target.
     */
    public static Command<Void> activateTarget(org.openqa.selenium.devtools.v142.target.model.TargetID targetId) {
        java.util.Objects.requireNonNull(targetId, "targetId is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("targetId", targetId);
        return new Command<>("Target.activateTarget", Map.copyOf(params));
    }

    /**
     * Attaches to the target with given id.
     */
    public static Command<org.openqa.selenium.devtools.v142.target.model.SessionID> attachToTarget(org.openqa.selenium.devtools.v142.target.model.TargetID targetId, java.util.Optional<java.lang.Boolean> flatten) {
        java.util.Objects.requireNonNull(targetId, "targetId is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("targetId", targetId);
        flatten.ifPresent(p -> params.put("flatten", p));
        return new Command<>("Target.attachToTarget", Map.copyOf(params), ConverterFunctions.map("sessionId", org.openqa.selenium.devtools.v142.target.model.SessionID.class));
    }

    /**
     * Attaches to the browser target, only uses flat sessionId mode.
     */
    @Beta()
    public static Command<org.openqa.selenium.devtools.v142.target.model.SessionID> attachToBrowserTarget() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Target.attachToBrowserTarget", Map.copyOf(params), ConverterFunctions.map("sessionId", org.openqa.selenium.devtools.v142.target.model.SessionID.class));
    }

    /**
     * Closes the target. If the target is a page that gets closed too.
     */
    public static Command<java.lang.Boolean> closeTarget(org.openqa.selenium.devtools.v142.target.model.TargetID targetId) {
        java.util.Objects.requireNonNull(targetId, "targetId is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("targetId", targetId);
        return new Command<>("Target.closeTarget", Map.copyOf(params), ConverterFunctions.map("success", java.lang.Boolean.class));
    }

    /**
     * Inject object to the target's main frame that provides a communication
     * channel with browser target.
     *
     * Injected object will be available as `window[bindingName]`.
     *
     * The object has the following API:
     * - `binding.send(json)` - a method to send messages over the remote debugging protocol
     * - `binding.onmessage = json => handleMessage(json)` - a callback that will be called for the protocol notifications and command responses.
     */
    @Beta()
    public static Command<Void> exposeDevToolsProtocol(org.openqa.selenium.devtools.v142.target.model.TargetID targetId, java.util.Optional<java.lang.String> bindingName, java.util.Optional<java.lang.Boolean> inheritPermissions) {
        java.util.Objects.requireNonNull(targetId, "targetId is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("targetId", targetId);
        bindingName.ifPresent(p -> params.put("bindingName", p));
        inheritPermissions.ifPresent(p -> params.put("inheritPermissions", p));
        return new Command<>("Target.exposeDevToolsProtocol", Map.copyOf(params));
    }

    /**
     * Creates a new empty BrowserContext. Similar to an incognito profile but you can have more than
     * one.
     */
    public static Command<org.openqa.selenium.devtools.v142.browser.model.BrowserContextID> createBrowserContext(java.util.Optional<java.lang.Boolean> disposeOnDetach, java.util.Optional<java.lang.String> proxyServer, java.util.Optional<java.lang.String> proxyBypassList, java.util.Optional<java.util.List<java.lang.String>> originsWithUniversalNetworkAccess) {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        disposeOnDetach.ifPresent(p -> params.put("disposeOnDetach", p));
        proxyServer.ifPresent(p -> params.put("proxyServer", p));
        proxyBypassList.ifPresent(p -> params.put("proxyBypassList", p));
        originsWithUniversalNetworkAccess.ifPresent(p -> params.put("originsWithUniversalNetworkAccess", p));
        return new Command<>("Target.createBrowserContext", Map.copyOf(params), ConverterFunctions.map("browserContextId", org.openqa.selenium.devtools.v142.browser.model.BrowserContextID.class));
    }

    /**
     * Returns all browser contexts created with `Target.createBrowserContext` method.
     */
    public static Command<java.util.List<org.openqa.selenium.devtools.v142.browser.model.BrowserContextID>> getBrowserContexts() {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        return new Command<>("Target.getBrowserContexts", Map.copyOf(params), ConverterFunctions.map("browserContextIds", input -> input.readArray(org.openqa.selenium.devtools.v142.browser.model.BrowserContextID.class)));
    }

    /**
     * Creates a new page.
     */
    public static Command<org.openqa.selenium.devtools.v142.target.model.TargetID> createTarget(java.lang.String url, java.util.Optional<java.lang.Integer> left, java.util.Optional<java.lang.Integer> top, java.util.Optional<java.lang.Integer> width, java.util.Optional<java.lang.Integer> height, java.util.Optional<org.openqa.selenium.devtools.v142.target.model.WindowState> windowState, java.util.Optional<org.openqa.selenium.devtools.v142.browser.model.BrowserContextID> browserContextId, java.util.Optional<java.lang.Boolean> enableBeginFrameControl, java.util.Optional<java.lang.Boolean> newWindow, java.util.Optional<java.lang.Boolean> background, java.util.Optional<java.lang.Boolean> forTab, java.util.Optional<java.lang.Boolean> hidden) {
        java.util.Objects.requireNonNull(url, "url is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("url", url);
        left.ifPresent(p -> params.put("left", p));
        top.ifPresent(p -> params.put("top", p));
        width.ifPresent(p -> params.put("width", p));
        height.ifPresent(p -> params.put("height", p));
        windowState.ifPresent(p -> params.put("windowState", p));
        browserContextId.ifPresent(p -> params.put("browserContextId", p));
        enableBeginFrameControl.ifPresent(p -> params.put("enableBeginFrameControl", p));
        newWindow.ifPresent(p -> params.put("newWindow", p));
        background.ifPresent(p -> params.put("background", p));
        forTab.ifPresent(p -> params.put("forTab", p));
        hidden.ifPresent(p -> params.put("hidden", p));
        return new Command<>("Target.createTarget", Map.copyOf(params), ConverterFunctions.map("targetId", org.openqa.selenium.devtools.v142.target.model.TargetID.class));
    }

    /**
     * Detaches session with given id.
     */
    public static Command<Void> detachFromTarget(java.util.Optional<org.openqa.selenium.devtools.v142.target.model.SessionID> sessionId, java.util.Optional<org.openqa.selenium.devtools.v142.target.model.TargetID> targetId) {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        sessionId.ifPresent(p -> params.put("sessionId", p));
        targetId.ifPresent(p -> params.put("targetId", p));
        return new Command<>("Target.detachFromTarget", Map.copyOf(params));
    }

    /**
     * Deletes a BrowserContext. All the belonging pages will be closed without calling their
     * beforeunload hooks.
     */
    public static Command<Void> disposeBrowserContext(org.openqa.selenium.devtools.v142.browser.model.BrowserContextID browserContextId) {
        java.util.Objects.requireNonNull(browserContextId, "browserContextId is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("browserContextId", browserContextId);
        return new Command<>("Target.disposeBrowserContext", Map.copyOf(params));
    }

    /**
     * Returns information about a target.
     */
    @Beta()
    public static Command<org.openqa.selenium.devtools.v142.target.model.TargetInfo> getTargetInfo(java.util.Optional<org.openqa.selenium.devtools.v142.target.model.TargetID> targetId) {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        targetId.ifPresent(p -> params.put("targetId", p));
        return new Command<>("Target.getTargetInfo", Map.copyOf(params), ConverterFunctions.map("targetInfo", org.openqa.selenium.devtools.v142.target.model.TargetInfo.class));
    }

    /**
     * Retrieves a list of available targets.
     */
    public static Command<java.util.List<org.openqa.selenium.devtools.v142.target.model.TargetInfo>> getTargets(java.util.Optional<org.openqa.selenium.devtools.v142.target.model.TargetFilter> filter) {
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        filter.ifPresent(p -> params.put("filter", p));
        return new Command<>("Target.getTargets", Map.copyOf(params), ConverterFunctions.map("targetInfos", input -> input.readArray(org.openqa.selenium.devtools.v142.target.model.TargetInfo.class)));
    }

    /**
     * Sends protocol message over session with given id.
     * Consider using flat mode instead; see commands attachToTarget, setAutoAttach,
     * and crbug.com/991325.
     */
    @Deprecated()
    public static Command<Void> sendMessageToTarget(java.lang.String message, java.util.Optional<org.openqa.selenium.devtools.v142.target.model.SessionID> sessionId, java.util.Optional<org.openqa.selenium.devtools.v142.target.model.TargetID> targetId) {
        java.util.Objects.requireNonNull(message, "message is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("message", message);
        sessionId.ifPresent(p -> params.put("sessionId", p));
        targetId.ifPresent(p -> params.put("targetId", p));
        return new Command<>("Target.sendMessageToTarget", Map.copyOf(params));
    }

    /**
     * Controls whether to automatically attach to new targets which are considered
     * to be directly related to this one (for example, iframes or workers).
     * When turned on, attaches to all existing related targets as well. When turned off,
     * automatically detaches from all currently attached targets.
     * This also clears all targets added by `autoAttachRelated` from the list of targets to watch
     * for creation of related targets.
     * You might want to call this recursively for auto-attached targets to attach
     * to all available targets.
     */
    public static Command<Void> setAutoAttach(java.lang.Boolean autoAttach, java.lang.Boolean waitForDebuggerOnStart, java.util.Optional<java.lang.Boolean> flatten, java.util.Optional<org.openqa.selenium.devtools.v142.target.model.TargetFilter> filter) {
        java.util.Objects.requireNonNull(autoAttach, "autoAttach is required");
        java.util.Objects.requireNonNull(waitForDebuggerOnStart, "waitForDebuggerOnStart is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("autoAttach", autoAttach);
        params.put("waitForDebuggerOnStart", waitForDebuggerOnStart);
        flatten.ifPresent(p -> params.put("flatten", p));
        filter.ifPresent(p -> params.put("filter", p));
        return new Command<>("Target.setAutoAttach", Map.copyOf(params));
    }

    /**
     * Adds the specified target to the list of targets that will be monitored for any related target
     * creation (such as child frames, child workers and new versions of service worker) and reported
     * through `attachedToTarget`. The specified target is also auto-attached.
     * This cancels the effect of any previous `setAutoAttach` and is also cancelled by subsequent
     * `setAutoAttach`. Only available at the Browser target.
     */
    @Beta()
    public static Command<Void> autoAttachRelated(org.openqa.selenium.devtools.v142.target.model.TargetID targetId, java.lang.Boolean waitForDebuggerOnStart, java.util.Optional<org.openqa.selenium.devtools.v142.target.model.TargetFilter> filter) {
        java.util.Objects.requireNonNull(targetId, "targetId is required");
        java.util.Objects.requireNonNull(waitForDebuggerOnStart, "waitForDebuggerOnStart is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("targetId", targetId);
        params.put("waitForDebuggerOnStart", waitForDebuggerOnStart);
        filter.ifPresent(p -> params.put("filter", p));
        return new Command<>("Target.autoAttachRelated", Map.copyOf(params));
    }

    /**
     * Controls whether to discover available targets and notify via
     * `targetCreated/targetInfoChanged/targetDestroyed` events.
     */
    public static Command<Void> setDiscoverTargets(java.lang.Boolean discover, java.util.Optional<org.openqa.selenium.devtools.v142.target.model.TargetFilter> filter) {
        java.util.Objects.requireNonNull(discover, "discover is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("discover", discover);
        filter.ifPresent(p -> params.put("filter", p));
        return new Command<>("Target.setDiscoverTargets", Map.copyOf(params));
    }

    /**
     * Enables target discovery for the specified locations, when `setDiscoverTargets` was set to
     * `true`.
     */
    @Beta()
    public static Command<Void> setRemoteLocations(java.util.List<org.openqa.selenium.devtools.v142.target.model.RemoteLocation> locations) {
        java.util.Objects.requireNonNull(locations, "locations is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("locations", locations);
        return new Command<>("Target.setRemoteLocations", Map.copyOf(params));
    }

    /**
     * Opens a DevTools window for the target.
     */
    @Beta()
    public static Command<org.openqa.selenium.devtools.v142.target.model.TargetID> openDevTools(org.openqa.selenium.devtools.v142.target.model.TargetID targetId) {
        java.util.Objects.requireNonNull(targetId, "targetId is required");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("targetId", targetId);
        return new Command<>("Target.openDevTools", Map.copyOf(params), ConverterFunctions.map("targetId", org.openqa.selenium.devtools.v142.target.model.TargetID.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.target.model.AttachedToTarget> attachedToTarget() {
        return new Event<>("Target.attachedToTarget", input -> input.read(org.openqa.selenium.devtools.v142.target.model.AttachedToTarget.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.target.model.DetachedFromTarget> detachedFromTarget() {
        return new Event<>("Target.detachedFromTarget", input -> input.read(org.openqa.selenium.devtools.v142.target.model.DetachedFromTarget.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.target.model.ReceivedMessageFromTarget> receivedMessageFromTarget() {
        return new Event<>("Target.receivedMessageFromTarget", input -> input.read(org.openqa.selenium.devtools.v142.target.model.ReceivedMessageFromTarget.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.target.model.TargetInfo> targetCreated() {
        return new Event<>("Target.targetCreated", ConverterFunctions.map("targetInfo", org.openqa.selenium.devtools.v142.target.model.TargetInfo.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.target.model.TargetID> targetDestroyed() {
        return new Event<>("Target.targetDestroyed", ConverterFunctions.map("targetId", org.openqa.selenium.devtools.v142.target.model.TargetID.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.target.model.TargetCrashed> targetCrashed() {
        return new Event<>("Target.targetCrashed", input -> input.read(org.openqa.selenium.devtools.v142.target.model.TargetCrashed.class));
    }

    public static Event<org.openqa.selenium.devtools.v142.target.model.TargetInfo> targetInfoChanged() {
        return new Event<>("Target.targetInfoChanged", ConverterFunctions.map("targetInfo", org.openqa.selenium.devtools.v142.target.model.TargetInfo.class));
    }
}
