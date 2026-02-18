package com.nexflow.sdk.core;

import java.util.Collections;
import java.util.Map;

/**
 * Immutable context passed to a step at execution time.
 * Includes execution identity, workflow name, tenant, retry count, inputs, and DSL step config.
 */
public final class StepExecutionContext {

    private final String executionId;
    private final String workflowName;
    private final String tenantId;
    private final int retryCount;
    private final Map<String, Object> inputs;
    private final Map<String, Object> stepConfig;

    public StepExecutionContext(
            String executionId,
            String workflowName,
            String tenantId,
            int retryCount,
            Map<String, Object> inputs,
            Map<String, Object> stepConfig
    ) {
        this.executionId = executionId;
        this.workflowName = workflowName;
        this.tenantId = tenantId;
        this.retryCount = retryCount;
        this.inputs = inputs == null ? Map.of() : Map.copyOf(inputs);
        this.stepConfig = stepConfig == null ? Map.of() : Map.copyOf(stepConfig);
    }

    public String getExecutionId() { return executionId; }
    public String getWorkflowName() { return workflowName; }
    public String getTenantId() { return tenantId; }
    public int getRetryCount() { return retryCount; }
    /** Immutable copy of inputs. */
    public Map<String, Object> getInputs() { return Collections.unmodifiableMap(inputs); }
    /** Immutable copy of step DSL config for this step. */
    public Map<String, Object> getStepConfig() { return Collections.unmodifiableMap(stepConfig); }
}
