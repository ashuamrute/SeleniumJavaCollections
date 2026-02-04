package org.openqa.selenium.devtools.v141.systeminfo.model;

import org.openqa.selenium.Beta;
import org.openqa.selenium.json.JsonInput;

/**
 * Provides information about the GPU(s) on the system.
 */
public class GPUInfo {

    private final java.util.List<org.openqa.selenium.devtools.v141.systeminfo.model.GPUDevice> devices;

    private final java.util.Optional<java.util.Map<String, Object>> auxAttributes;

    private final java.util.Optional<java.util.Map<String, Object>> featureStatus;

    private final java.util.List<java.lang.String> driverBugWorkarounds;

    private final java.util.List<org.openqa.selenium.devtools.v141.systeminfo.model.VideoDecodeAcceleratorCapability> videoDecoding;

    private final java.util.List<org.openqa.selenium.devtools.v141.systeminfo.model.VideoEncodeAcceleratorCapability> videoEncoding;

    private final java.util.List<org.openqa.selenium.devtools.v141.systeminfo.model.ImageDecodeAcceleratorCapability> imageDecoding;

    public GPUInfo(java.util.List<org.openqa.selenium.devtools.v141.systeminfo.model.GPUDevice> devices, java.util.Optional<java.util.Map<String, Object>> auxAttributes, java.util.Optional<java.util.Map<String, Object>> featureStatus, java.util.List<java.lang.String> driverBugWorkarounds, java.util.List<org.openqa.selenium.devtools.v141.systeminfo.model.VideoDecodeAcceleratorCapability> videoDecoding, java.util.List<org.openqa.selenium.devtools.v141.systeminfo.model.VideoEncodeAcceleratorCapability> videoEncoding, java.util.List<org.openqa.selenium.devtools.v141.systeminfo.model.ImageDecodeAcceleratorCapability> imageDecoding) {
        this.devices = java.util.Objects.requireNonNull(devices, "devices is required");
        this.auxAttributes = auxAttributes;
        this.featureStatus = featureStatus;
        this.driverBugWorkarounds = java.util.Objects.requireNonNull(driverBugWorkarounds, "driverBugWorkarounds is required");
        this.videoDecoding = java.util.Objects.requireNonNull(videoDecoding, "videoDecoding is required");
        this.videoEncoding = java.util.Objects.requireNonNull(videoEncoding, "videoEncoding is required");
        this.imageDecoding = java.util.Objects.requireNonNull(imageDecoding, "imageDecoding is required");
    }

    /**
     * The graphics devices on the system. Element 0 is the primary GPU.
     */
    public java.util.List<org.openqa.selenium.devtools.v141.systeminfo.model.GPUDevice> getDevices() {
        return devices;
    }

    /**
     * An optional dictionary of additional GPU related attributes.
     */
    public java.util.Optional<java.util.Map<String, Object>> getAuxAttributes() {
        return auxAttributes;
    }

    /**
     * An optional dictionary of graphics features and their status.
     */
    public java.util.Optional<java.util.Map<String, Object>> getFeatureStatus() {
        return featureStatus;
    }

    /**
     * An optional array of GPU driver bug workarounds.
     */
    public java.util.List<java.lang.String> getDriverBugWorkarounds() {
        return driverBugWorkarounds;
    }

    /**
     * Supported accelerated video decoding capabilities.
     */
    public java.util.List<org.openqa.selenium.devtools.v141.systeminfo.model.VideoDecodeAcceleratorCapability> getVideoDecoding() {
        return videoDecoding;
    }

    /**
     * Supported accelerated video encoding capabilities.
     */
    public java.util.List<org.openqa.selenium.devtools.v141.systeminfo.model.VideoEncodeAcceleratorCapability> getVideoEncoding() {
        return videoEncoding;
    }

    /**
     * Supported accelerated image decoding capabilities.
     */
    public java.util.List<org.openqa.selenium.devtools.v141.systeminfo.model.ImageDecodeAcceleratorCapability> getImageDecoding() {
        return imageDecoding;
    }

    private static GPUInfo fromJson(JsonInput input) {
        java.util.List<org.openqa.selenium.devtools.v141.systeminfo.model.GPUDevice> devices = null;
        java.util.Optional<java.util.Map<String, Object>> auxAttributes = java.util.Optional.empty();
        java.util.Optional<java.util.Map<String, Object>> featureStatus = java.util.Optional.empty();
        java.util.List<java.lang.String> driverBugWorkarounds = null;
        java.util.List<org.openqa.selenium.devtools.v141.systeminfo.model.VideoDecodeAcceleratorCapability> videoDecoding = null;
        java.util.List<org.openqa.selenium.devtools.v141.systeminfo.model.VideoEncodeAcceleratorCapability> videoEncoding = null;
        java.util.List<org.openqa.selenium.devtools.v141.systeminfo.model.ImageDecodeAcceleratorCapability> imageDecoding = null;
        input.beginObject();
        while (input.hasNext()) {
            switch(input.nextName()) {
                case "devices":
                    devices = input.readArray(org.openqa.selenium.devtools.v141.systeminfo.model.GPUDevice.class);
                    break;
                case "auxAttributes":
                    auxAttributes = java.util.Optional.ofNullable((java.util.Map<String, Object>) input.read(java.util.Map.class));
                    break;
                case "featureStatus":
                    featureStatus = java.util.Optional.ofNullable((java.util.Map<String, Object>) input.read(java.util.Map.class));
                    break;
                case "driverBugWorkarounds":
                    driverBugWorkarounds = input.readArray(java.lang.String.class);
                    break;
                case "videoDecoding":
                    videoDecoding = input.readArray(org.openqa.selenium.devtools.v141.systeminfo.model.VideoDecodeAcceleratorCapability.class);
                    break;
                case "videoEncoding":
                    videoEncoding = input.readArray(org.openqa.selenium.devtools.v141.systeminfo.model.VideoEncodeAcceleratorCapability.class);
                    break;
                case "imageDecoding":
                    imageDecoding = input.readArray(org.openqa.selenium.devtools.v141.systeminfo.model.ImageDecodeAcceleratorCapability.class);
                    break;
                default:
                    input.skipValue();
                    break;
            }
        }
        input.endObject();
        return new GPUInfo(devices, auxAttributes, featureStatus, driverBugWorkarounds, videoDecoding, videoEncoding, imageDecoding);
    }
}
