# Nexflow SDK Java Examples

## custom-step-template

Minimal Maven module that implements one custom step (`HelloStep`) and exposes `PluginMetadata` with a `StepDescriptor` for `hello_step` → `HelloStep` class.

### Build

From the SDK repo root:

```bash
mvn clean install
cd examples/custom-step-template && mvn clean package
```

### Using with the engine

1. **Register the step** with the Nexflow Engine so the step type `hello_step` resolves to `HelloStep` (e.g. via plugin loading or bean registration, depending on engine setup).

2. **Define a workflow** in the engine’s database (`workflow_definition` and `workflow_step_definition`). Use `step_type = 'hello_step'` for the step that should run this implementation, and set `config_json` as needed (e.g. `{}`). See the engine’s [db/queries/v1](https://github.com/nexflow/nexflow-engine/tree/main/db/queries/v1) for schema and sample workflow format.

3. **Start the workflow:**  
   `POST /api/v1/workflows/{workflowName}/start`  
   with header `Idempotency-Key: <unique-key>` and optional JSON body (e.g. `{"name": "Alice"}`).  
   Response: `executionId` and `status: STARTED`; steps run asynchronously.

4. **Resume (if the workflow uses a WAIT step):**  
   `POST /api/v1/workflows/resume/{waitToken}`  
   with optional body (e.g. `{"outcome": "approved"}`). Returns `202 Accepted`; resume runs asynchronously.

The engine loads workflows from the database (WorkflowProvider); it does not load from JSON files. Retry is configured per step in the step’s `config_json` with `retry.maxAttempts` and `retry.backoffSeconds`. See the engine docs for [API](https://github.com/nexflow/nexflow-engine/blob/main/docs/API.md), [DSL v1 Registry-Driven](https://github.com/nexflow/nexflow-engine/blob/main/docs/DSL-v1-Registry-Driven.md), and [Built-in steps](https://github.com/nexflow/nexflow-engine/blob/main/docs/Built-in-Steps.md).
