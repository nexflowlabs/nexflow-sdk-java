package com.nexflow.sdk.dsl;

import com.nexflow.sdk.retry.RetryDefinition;

import java.util.Map;

/**
 * Pure model for the Workflow DSL v1.
 * Used by SDK for building/validating workflows; engine deserializes the same JSON shape.
 */
public class WorkflowDefinitionModel {

    public static final String DSL_VERSION = "1";

    private String name;
    private int version;
    private String description;
    private String start;
    private Map<String, StepDefinitionModel> steps;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getVersion() { return version; }
    public void setVersion(int version) { this.version = version; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStart() { return start; }
    public void setStart(String start) { this.start = start; }
    public Map<String, StepDefinitionModel> getSteps() { return steps; }
    public void setSteps(Map<String, StepDefinitionModel> steps) { this.steps = steps; }

    /**
     * Step definition model for DSL v1 (task, decision, wait, end, aiDecision).
     */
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

        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
        public String getTask() { return task; }
        public void setTask(String task) { this.task = task; }
        public RetryDefinition getRetry() { return retry; }
        public void setRetry(RetryDefinition retry) { this.retry = retry; }
        public String getOnSuccess() { return onSuccess; }
        public void setOnSuccess(String onSuccess) { this.onSuccess = onSuccess; }
        public String getOnFailure() { return onFailure; }
        public void setOnFailure(String onFailure) { this.onFailure = onFailure; }
        public String getExpression() { return expression; }
        public void setExpression(String expression) { this.expression = expression; }
        public String getOnTrue() { return onTrue; }
        public void setOnTrue(String onTrue) { this.onTrue = onTrue; }
        public String getOnFalse() { return onFalse; }
        public void setOnFalse(String onFalse) { this.onFalse = onFalse; }
        public String getDuration() { return duration; }
        public void setDuration(String duration) { this.duration = duration; }
        public String getEvent() { return event; }
        public void setEvent(String event) { this.event = event; }
        public String getNext() { return next; }
        public void setNext(String next) { this.next = next; }
        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
        public String getPromptKey() { return promptKey; }
        public void setPromptKey(String promptKey) { this.promptKey = promptKey; }
        public Double getConfidenceThreshold() { return confidenceThreshold; }
        public void setConfidenceThreshold(Double confidenceThreshold) { this.confidenceThreshold = confidenceThreshold; }
        public String getOnHighConfidence() { return onHighConfidence; }
        public void setOnHighConfidence(String onHighConfidence) { this.onHighConfidence = onHighConfidence; }
        public String getOnLowConfidence() { return onLowConfidence; }
        public void setOnLowConfidence(String onLowConfidence) { this.onLowConfidence = onLowConfidence; }
    }
}
