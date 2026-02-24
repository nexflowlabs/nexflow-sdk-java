package com.nexflow.examples.template;

import com.nexflow.sdk.plugin.PluginMetadata;
import com.nexflow.sdk.plugin.StepDescriptor;

import java.util.List;

/**
 * Plugin metadata for the custom-step-template example.
 * Engine uses this for compatibility checks and step registration (step name → class binding).
 * The step name ({@code hello_step}) must match {@code step_type} in the engine's workflow
 * definition (e.g. workflow_step_definition.step_type) when the workflow uses this step.
 */
public final class ExamplePluginMetadata {

    public static final String STEP_NAME = "hello_step";
    public static final String STEP_CLASS = "com.nexflow.examples.template.HelloStep";

    public static PluginMetadata get() {
        return new PluginMetadata(
                "custom-step-template",
                "1.0.0",
                "Example plugin with a single hello step",
                "1.0.0",   // engineVersionMin
                "2.0.0",   // engineVersionMax
                "1.0.0",   // sdkVersionMin
                List.of(new StepDescriptor(STEP_NAME, STEP_CLASS))
        );
    }

    private ExamplePluginMetadata() {}
}
