# Workflow DSL v1

This document describes the formal Nexflow Workflow DSL version 1 used by both the SDK (for building/validating) and the Engine (for execution).

## Schema

- **JSON Schema**: [workflow-dsl-v1-schema.json](workflow-dsl-v1-schema.json)
- **Version constant**: `WorkflowDefinitionModel.DSL_VERSION` / `DslVersion.V1` = `"1"`

## Root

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
- `confidenceThreshold` (number, 0–1): minimum confidence for “high”
- `onHighConfidence` (string): next step
- `onLowConfidence` (string): next step

## Version enforcement

Use `DslVersion.requireV1(version)` when validating a workflow to ensure only DSL v1 is accepted.
