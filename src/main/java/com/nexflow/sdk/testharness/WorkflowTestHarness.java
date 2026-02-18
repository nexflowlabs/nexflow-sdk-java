package com.nexflow.sdk.testharness;

import com.nexflow.sdk.core.StepExecutionContext;
import com.nexflow.sdk.core.StepResult;
import com.nexflow.sdk.core.WorkflowStep;

import java.util.Map;

/**
 * Test helper to run a step with a minimal context.
 */
public final class WorkflowTestHarness {

    private WorkflowTestHarness() {}

    public static StepResult runStep(WorkflowStep step) {
        StepExecutionContext ctx = new StepExecutionContext(
                "test-exec",
                "test-workflow",
                "tenant-1",
                0,
                Map.of(),
                Map.of()
        );
        return step.execute(ctx);
    }

    public static StepResult runStep(WorkflowStep step, Map<String, Object> inputs, Map<String, Object> stepConfig) {
        StepExecutionContext ctx = new StepExecutionContext(
                "test-exec",
                "test-workflow",
                "tenant-1",
                0,
                inputs != null ? inputs : Map.of(),
                stepConfig != null ? stepConfig : Map.of()
        );
        return step.execute(ctx);
    }
}
