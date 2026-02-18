package com.nexflow.sdk.core;

/**
 * Contract for a single workflow step. Implement this to provide custom steps.
 */
@FunctionalInterface
public interface WorkflowStep {
    StepResult execute(StepExecutionContext context);
}
