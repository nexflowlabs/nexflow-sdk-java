# Writing a Custom Step

Custom steps are implemented as plugins using the Nexflow SDK. Each step implements `WorkflowStep` and is described by `PluginMetadata`.

## 1. Implement WorkflowStep

```java
import com.nexflow.sdk.core.*;

public class MyCustomStep implements WorkflowStep {

    @Override
    public StepResult execute(StepExecutionContext context) {
        Map<String, Object> inputs = context.getInputs();
        // ... your logic ...
        return StepResult.success(Map.of("result", value));
    }
}
```

## 2. Define PluginMetadata with StepDescriptor

Use the constructor that includes engine/SDK compatibility and step descriptors (name + class name):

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

Step names must match the `task` (or step) names used in your workflow DSL. The engine uses `className` to load the implementation.

## 3. Retry definition (data only)

Steps do not implement retry logic. Declare retry in the workflow DSL; the engine applies it. Use `RetryDefinition` in the SDK only as a data shape when building definitions.

## 4. Example project

See `examples/custom-step-template/` in this repository for a minimal Maven module that implements one custom step and exposes `PluginMetadata`.
