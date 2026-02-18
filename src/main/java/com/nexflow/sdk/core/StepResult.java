package com.nexflow.sdk.core;

import java.util.Collections;
import java.util.Map;

/**
 * Immutable result of a step execution. Create only via static factory methods.
 */
public final class StepResult {

    public enum Status { SUCCESS, FAILURE, RETRY, BRANCH }

    private final Status status;
    private final Map<String, Object> outputs;
    private final String branchName;
    private final String errorMessage;

    private StepResult(Status status, Map<String, Object> outputs, String branchName, String errorMessage) {
        this.status = status;
        this.outputs = outputs == null ? Map.of() : Map.copyOf(outputs);
        this.branchName = branchName;
        this.errorMessage = errorMessage;
    }

    public static StepResult success(Map<String, Object> outputs) {
        return new StepResult(Status.SUCCESS, outputs, null, null);
    }

    public static StepResult failure() {
        return new StepResult(Status.FAILURE, null, null, null);
    }

    public static StepResult failure(String errorMessage) {
        return new StepResult(Status.FAILURE, null, null, errorMessage);
    }

    public static StepResult retry() {
        return new StepResult(Status.RETRY, null, null, null);
    }

    public static StepResult branch(String branchName) {
        if (branchName == null || branchName.isBlank()) {
            throw new IllegalArgumentException("branchName cannot be null or blank");
        }
        return new StepResult(Status.BRANCH, null, branchName, null);
    }

    public Status getStatus() { return status; }
    /** Immutable view of outputs. */
    public Map<String, Object> getOutputs() { return Collections.unmodifiableMap(outputs); }
    public String getBranchName() { return branchName; }
    /** Optional error message for FAILURE (may be null). */
    public String getErrorMessage() { return errorMessage; }
}
