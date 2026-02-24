# Nexflow SDK Java

Developer toolkit for building **custom steps** and **workflow definitions** that run on the [Nexflow Engine](https://github.com/nexflow/nexflow-engine).

## What’s in the SDK

- **WorkflowStep** – Interface for custom step implementations (engine resolves steps by step type name from the registry)
- **StepExecutionContext** / **StepResult** – Context and result contract (retry count, step config, success/failure/branch/wait)
- **WorkflowBuilder** – Fluent DSL builder for workflows
- **WorkflowDefinitionModel** – Pure model for DSL v1 (legacy/alternate object-based shape; engine loads from DB)
- **PluginMetadata** / **StepDescriptor** – Plugin contract for engine/SDK version compatibility and step name → class binding
- **Version** – Semantic version (major.minor.patch) for compatibility checks
- **RetryDefinition** – Data-only retry configuration (engine applies retry from step config: `retry.maxAttempts`, `retry.backoffSeconds`)
- **WorkflowTestHarness** – Test helper for steps

## Engine API (reference)

The engine runs workflows stored in the database and exposes:

- **Start:** `POST /api/v1/workflows/{workflowName}/start` with header `Idempotency-Key`. Returns `executionId` and `status: STARTED` immediately; steps run asynchronously (e.g. on virtual threads).
- **Resume:** `POST /api/v1/workflows/resume/{waitToken}` with optional body (e.g. `outcome` for branching). Returns `202 Accepted`; resume runs asynchronously.

Workflows are loaded via the engine’s **WorkflowProvider** (from `workflow_definition` and `workflow_step_definition` with `config_json`, `branches_json`). Custom steps are registered by **step type name**; your step’s `getType()` must match the `step_type` used in the workflow definition.

## Docs

- [DSL v1](docs/DSL-v1.md) – Workflow DSL spec (object-based shape for tooling) and [JSON schema](docs/workflow-dsl-v1-schema.json)
- [Writing a custom step](docs/Writing-Custom-Step.md)
- [StepResult contract](docs/StepResult-Contract.md)

## Example

See **examples/custom-step-template/** for a minimal plugin with one custom step and `PluginMetadata`. The step type name (`hello_step`) must match the engine’s workflow step definition when you define a workflow that uses this step.

```bash
# Build SDK first, then example
mvn clean install
cd examples/custom-step-template && mvn clean package
```

See [examples/README.md](examples/README.md) for how to use the example with the engine (DB workflow definition and start/resume API).

## License

Apache License 2.0
