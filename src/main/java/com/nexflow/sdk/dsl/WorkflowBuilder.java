package com.nexflow.sdk.dsl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Fluent builder for workflow DSL structure. {@link #build()} returns an unmodifiable map (with a copy of steps).
 */
public final class WorkflowBuilder {

    private final Map<String, Object> workflow = new LinkedHashMap<>();
    private final List<Map<String, Object>> steps = new ArrayList<>();

    private WorkflowBuilder() {}

    public static WorkflowBuilder start(String name) {
        WorkflowBuilder builder = new WorkflowBuilder();
        builder.workflow.put("name", name);
        return builder;
    }

    public WorkflowBuilder trigger(String event) {
        workflow.put("trigger", event);
        return this;
    }

    public WorkflowBuilder step(String name) {
        Map<String, Object> step = new LinkedHashMap<>();
        step.put("name", name);
        steps.add(step);
        return this;
    }

    public WorkflowBuilder waitStep(long seconds) {
        Map<String, Object> step = new LinkedHashMap<>();
        step.put("wait", seconds);
        steps.add(step);
        return this;
    }

    /** Returns an unmodifiable map; steps list is a copy so the result does not expose internal mutability. */
    public Map<String, Object> build() {
        Map<String, Object> out = new LinkedHashMap<>(workflow);
        out.put("steps", new ArrayList<>(steps));
        return Collections.unmodifiableMap(out);
    }
}
