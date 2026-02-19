package com.nexflow.sdk.core;

/**
 * Contract for a single workflow step. Implement this to provide custom steps.
 */
@FunctionalInterface
public interface WorkflowStep {

    StepResult execute(StepExecutionContext context);

    /**
     * Type used in the workflow DSL and for registry lookup (e.g. "wait", "condition", "helloTask").
     * Override to declare a stable type; default is the class simple name.
     */
    default String getType() {
        return getClass().getSimpleName();
    }
}
