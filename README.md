# Nexflow SDK Java

Developer toolkit for building **custom steps** and **workflow definitions** that run on the [Nexflow Engine](https://github.com/nexflow/nexflow-engine).

## What’s in the SDK

- **WorkflowStep** – Interface for custom step implementations
- **StepExecutionContext** / **StepResult** – Context and result contract
- **WorkflowBuilder** – Fluent DSL builder for workflows
- **WorkflowDefinitionModel** – Pure model for DSL v1
- **PluginMetadata** – Plugin contract (engine/SDK version compatibility, step descriptors)
- **StepDescriptor** – Binds step name to implementation class name for plugin loading
- **Version** – Semantic version (major.minor.patch) for compatibility checks
- **RetryDefinition** – Data-only retry configuration (execution is engine’s responsibility); validated
- **WorkflowTestHarness** – Test helper for steps

## Docs

- [DSL v1](docs/DSL-v1.md) – Workflow DSL spec and [JSON schema](docs/workflow-dsl-v1-schema.json)
- [Writing a custom step](docs/Writing-Custom-Step.md)
- [StepResult contract](docs/StepResult-Contract.md)

## Example

See **examples/custom-step-template/** for a minimal plugin with one custom step and `PluginMetadata`.

```bash
# Build SDK first, then example
mvn clean install
cd examples/custom-step-template && mvn clean package
```

## License

Apache License 2.0
