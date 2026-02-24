# Writing a Custom Step

Custom steps are implemented using the Nexflow SDK. Each step implements `WorkflowStep` and is identified by a **step type name** that the engine uses for registry lookup. When the engine runs a step, it loads the workflow from the **database** (e.g. `workflow_step_definition.step_type` and `config_json`) and resolves your implementation by that type name.

## 1. Implement WorkflowStep

```java
import com.nexflow.sdk.core.*;

public class MyCustomStep implements WorkflowStep {

    @Override
    public StepResult execute(StepExecutionContext context) {
        Map<String, Object> inputs = context.getInputs();
        Map<String, Object> config = context.getStepConfig();
        int attempt = context.getRetryCount();
        // ... your logic ...
        return StepResult.success(Map.of("result", value));
    }

    /** Return the step type name; must match step_type used in the engine (DB / workflow definition). */
    @Override
    public String getType() {
        return "my_step";
    }
}
```

The engine looks up the step by **step_type** from the workflow definition (e.g. `workflow_step_definition.step_type`). Your `getType()` (or the default class simple name) must match the value used when registering or defining the step in the engine.

## 2. Register with the engine

Register your step as a bean (or via plugin metadata) so the engine’s StepRegistry can resolve the step type name to your implementation. The exact mechanism depends on the engine setup (e.g. `StepDescriptor` with class name for plugin loading, or direct bean registration).

Example plugin metadata (for plugin-loaded steps):

```java
import com.nexflow.sdk.plugin.PluginMetadata;
import com.nexflow.sdk.plugin.StepDescriptor;

PluginMetadata metadata = new PluginMetadata(
    "my-plugin",
    "1.0.0",
    "My custom steps",
    "1.0.0",   // engineVersionMin
    "2.0.0",   // engineVersionMax
    "1.0.0",   // sdkVersionMin
    List.of(new StepDescriptor("my_step", "com.example.MyStepClass"))
);
```

The step name in `StepDescriptor` must match the **step_type** you use in the workflow definition (and `getType()` of your step).

## 3. Retry (engine-applied)

Steps do not implement retry logic. Configure retry in the **step config** (e.g. in the engine’s `config_json` for that step): `retry.maxAttempts`, `retry.backoffSeconds`. The engine applies retries when a step returns `StepResult.retry()`. Use `RetryDefinition` in the SDK only as a data shape when building definitions.

## 4. Example project

See `examples/custom-step-template/` in this repository for a minimal Maven module with one custom step and plugin metadata. To run a workflow that uses it, define the workflow in the engine’s database with a step whose `step_type` matches the step’s `getType()` (e.g. `hello_step`), then start the workflow via `POST /api/v1/workflows/{workflowName}/start` and resume if needed via `POST /api/v1/workflows/resume/{waitToken}`.
