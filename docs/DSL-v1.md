# Workflow DSL v1

This document describes the formal Nexflow Workflow DSL version 1. The **engine** loads workflows from the **database** (PostgreSQL) and uses a **registry-driven** execution model; see the engine docs (e.g. DSL-v1-Registry-Driven) for storage and runtime. This SDK document covers the **legacy/alternate** object-based shape used for building and validating definitions in tooling.

## Schema

- **JSON Schema**: [workflow-dsl-v1-schema.json](workflow-dsl-v1-schema.json)
- **Version constant**: `WorkflowDefinitionModel.DSL_VERSION` / `DslVersion.V1` = `"1"`

## Root (object-based DSL)

| Field       | Type     | Required | Description        |
|------------|----------|----------|--------------------|
| name       | string   | yes      | Workflow name      |
| version    | integer  | yes      | Workflow version   |
| start      | string   | yes      | Name of first step |
| steps      | object   | yes      | Map of step name → step definition |
| description| string   | no       | Optional description |

## Step types

- `task` – Execute a named task (worker); then `onSuccess` or `onFailure`.
- `decision` – Branch on `expression`; `onTrue` / `onFalse`.
- `wait` – Pause for `duration` (ISO-8601) or `event`; then `next`.
- `end` – Terminate workflow; optional `status`.
- `aiDecision` – Call AI service; branch on confidence; `onHighConfidence` / `onLowConfidence`.
- `script` – In-process script (e.g. JavaScript via Rhino); `code`, optional `timeoutMs`; call `success()`, `failure()`, or `branch()`.

## Step fields (by type)

### task
- `task` (string): task name
- `retry` (object, optional): `maxAttempts`, `backoffSeconds`
- `onSuccess` (string): next step name
- `onFailure` (string, optional): failure step name

### decision
- `expression` (string): condition
- `onTrue` (string): next step if true
- `onFalse` (string): next step if false

### wait
- `duration` (string, optional): e.g. `PT5M`
- `event` (string, optional): event name for event-based wait
- `next` (string): step after wait

### end
- `status` (string, optional): e.g. `COMPLETED`

### aiDecision
- `promptKey` (string): key for AI prompt/context
- `confidenceThreshold` (number, 0–1): minimum confidence for "high"
- `onHighConfidence` (string): next step
- `onLowConfidence` (string): next step

### script
- `code` (string): script source (e.g. JavaScript)
- `timeoutMs` (integer, optional): timeout in milliseconds

## Retry (engine)

Retry is configured **per step** in the step’s config (e.g. in the engine’s `config_json`): `retry.maxAttempts`, `retry.backoffSeconds`. The engine applies retries; steps can return `StepResult.retry()`. See the engine docs for details.

## Engine model

The engine stores workflows in `workflow_definition` and `workflow_step_definition` (`step_id`, `step_name`, `step_type`, `config_json`, `branches_json`). Steps are resolved by `step_type` (registry key) via the StepRegistry. Use the engine’s DSL-v1-Registry-Driven and API docs for start/resume endpoints.

## Version enforcement

Use `DslVersion.requireV1(version)` when validating a workflow to ensure only DSL v1 is accepted.
