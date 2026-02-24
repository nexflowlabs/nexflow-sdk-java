package com.nexflow.sdk.dsl;

import com.nexflow.sdk.retry.RetryDefinition;
import lombok.Data;

import java.util.Map;

/**
 * Pure model for the Workflow DSL v1 (legacy/alternate object-based shape).
 * Used by the SDK for building and validating workflow definitions. The engine loads workflows
 * from the database (workflow_definition, workflow_step_definition with config_json, branches_json)
 * and uses the registry-driven execution model; this model is for tooling and validation.
 */
@Data
public class WorkflowDefinitionModel {

    public static final String DSL_VERSION = "1";

    private String name;
    private int version;
    private String description;
    private String start;
    private Map<String, StepDefinitionModel> steps;

    /**
     * Step definition model for DSL v1 (task, decision, wait, end, aiDecision).
     */
    @Data
    public static class StepDefinitionModel {
        private String type; // task, decision, wait, end, aiDecision
        private String task;
        private RetryDefinition retry;
        private String onSuccess;
        private String onFailure;
        private String expression;
        private String onTrue;
        private String onFalse;
        private String duration;
        private String event;
        private String next;
        private String status;
        // aiDecision
        private String promptKey;
        private Double confidenceThreshold;
        private String onHighConfidence;
        private String onLowConfidence;
    }
}
