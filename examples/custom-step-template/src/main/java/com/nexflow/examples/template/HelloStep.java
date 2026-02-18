package com.nexflow.examples.template;

import com.nexflow.sdk.core.StepExecutionContext;
import com.nexflow.sdk.core.StepResult;
import com.nexflow.sdk.core.WorkflowStep;

import java.util.Map;

/**
 * Example custom step: echoes a greeting from input "name".
 */
public class HelloStep implements WorkflowStep {

    @Override
    public StepResult execute(StepExecutionContext context) {
        Map<String, Object> inputs = context.getInputs();
        String name = inputs != null && inputs.containsKey("name")
                ? String.valueOf(inputs.get("name"))
                : "World";
        String message = "Hello, " + name + "!";
        return StepResult.success(Map.of("message", message));
    }
}
