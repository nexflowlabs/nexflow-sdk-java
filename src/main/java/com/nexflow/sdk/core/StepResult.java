package com.nexflow.sdk.core;

import lombok.Getter;

import java.util.Collections;
import java.util.Map;

/**
 * Immutable result of a step execution. Create only via static factory methods.
 */
@Getter
public final class StepResult {

    public enum Status { SUCCESS, FAILURE, RETRY, BRANCH, WAIT }

    private final Status status;
    private final Map<String, Object> outputs;
    private final String branchName;
    private final String errorMessage;
    private final String waitToken;

    private StepResult(Status status, Map<String, Object> outputs, String branchName, String errorMessage, String waitToken) {
        this.status = status;
        this.outputs = outputs == null ? Map.of() : Map.copyOf(outputs);
        this.branchName = branchName;
        this.errorMessage = errorMessage;
        this.waitToken = waitToken;
    }

    public static StepResult success(Map<String, Object> outputs) {
        return new StepResult(Status.SUCCESS, outputs, null, null, null);
    }

    public static StepResult failure() {
        return new StepResult(Status.FAILURE, null, null, null, null);
    }

    public static StepResult failure(String errorMessage) {
        return new StepResult(Status.FAILURE, null, null, errorMessage, null);
    }

    public static StepResult retry() {
        return new StepResult(Status.RETRY, null, null, null, null);
    }

    public static StepResult branch(String branchName) {
        if (branchName == null || branchName.isBlank()) {
            throw new IllegalArgumentException("branchName cannot be null or blank");
        }
        return new StepResult(Status.BRANCH, null, branchName, null, null);
    }

    /** Branch with outputs (must include "outcome" key for engine branch resolution). */
    public static StepResult branch(String branchName, Map<String, Object> outputs) {
        if (branchName == null || branchName.isBlank()) {
            throw new IllegalArgumentException("branchName cannot be null or blank");
        }
        return new StepResult(Status.BRANCH, outputs, branchName, null, null);
    }

    /**
     * Pause the workflow until an external event resumes it.
     * The engine persists a wait record keyed by waitToken. Resume via
     * {@code POST /api/v1/workflows/resume/{waitToken}} (optional body with outcome for branching).
     *
     * @param waitToken unique token for this wait (used by the resume API)
     * @param metadata  optional data to merge into execution context when pausing (can be null)
     */
    public static StepResult waitForEvent(String waitToken, Map<String, Object> metadata) {
        if (waitToken == null || waitToken.isBlank()) {
            throw new IllegalArgumentException("waitToken cannot be null or blank");
        }
        return new StepResult(Status.WAIT, metadata, null, null, waitToken);
    }

    /** Immutable view of outputs. */
    public Map<String, Object> getOutputs() {
        return Collections.unmodifiableMap(outputs);
    }
}
