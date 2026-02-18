package com.nexflow.sdk.plugin;

import java.util.Collections;
import java.util.List;

/**
 * Contract for a Nexflow plugin (custom steps).
 * Engine uses this to validate compatibility and to resolve step implementations by class name.
 */
public final class PluginMetadata {

    private final String name;
    private final String version;
    private final String description;
    private final String engineVersionMin;
    private final String engineVersionMax;
    private final String sdkVersionMin;
    private final List<StepDescriptor> steps;

    public PluginMetadata(String name, String version, String description) {
        this(name, version, description, null, null, null, null);
    }

    public PluginMetadata(String name, String version, String description,
                          String engineVersionMin, String engineVersionMax,
                          String sdkVersionMin, List<StepDescriptor> steps) {
        this.name = name;
        this.version = version;
        this.description = description;
        this.engineVersionMin = engineVersionMin;
        this.engineVersionMax = engineVersionMax;
        this.sdkVersionMin = sdkVersionMin;
        this.steps = steps != null ? List.copyOf(steps) : Collections.emptyList();
    }

    public String getName() { return name; }
    public String getVersion() { return version; }
    public String getDescription() { return description; }
    /** Minimum engine version (inclusive), e.g. "1.0.0". Semantic versioning recommended. */
    public String getEngineVersionMin() { return engineVersionMin; }
    /** Maximum engine version (inclusive), e.g. "2.0.0". */
    public String getEngineVersionMax() { return engineVersionMax; }
    /** Minimum SDK version (inclusive) this plugin was built with. */
    public String getSdkVersionMin() { return sdkVersionMin; }
    /** Step descriptors (name + class name) this plugin provides. Immutable. */
    public List<StepDescriptor> getSteps() { return Collections.unmodifiableList(steps); }
}
