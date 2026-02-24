# StepResult Contract

Custom steps return a `StepResult` to tell the engine what happened.

## Status values

| Status   | Meaning |
|----------|--------|
| SUCCESS  | Step completed; `outputs` are merged into execution context for later steps. The engine does **not** merge the reserved key `outcome` into the next step’s context (it stays in that step’s output only). |
| FAILURE  | Step failed; engine marks workflow failed (or follows configured failure path). |
| RETRY    | Step asks engine to retry. The engine only retries when the step’s **config** includes a `retry` object (`maxAttempts`, `backoffSeconds`); otherwise the workflow fails. |
| BRANCH   | Dynamic branch; `branchName` is the branch key. Engine looks up the next step from the step’s branches (e.g. `branches_json` in DB). |
| WAIT     | Pause until resume. Client resumes via `POST /api/v1/workflows/resume/{waitToken}` (optional body with `outcome` for branching). |

## Factory methods

- `StepResult.success(Map<String, Object> outputs)` – success with outputs (map is copied; immutable result)
- `StepResult.failure()` – failure
- `StepResult.failure(String errorMessage)` – failure with optional message
- `StepResult.retry()` – request retry (subject to step retry config)
- `StepResult.branch(String branchName)` – go to branch by name
- `StepResult.branch(String branchName, Map<String, Object> outputs)` – branch with outputs (e.g. `outcome` for resolution)
- `StepResult.waitForEvent(String waitToken, Map<String, Object> metadata)` – pause; resume via engine’s resume API with `waitToken`

## Contract

- **SUCCESS**: `outputs` can be null (stored as empty map). Keys become context keys for later steps, except the reserved `outcome` key which is not merged into the next step’s context. Returned map is immutable.
- **FAILURE**: Optional `errorMessage` via `StepResult.failure(String)`; readable with `getErrorMessage()`.
- **BRANCH**: `branchName` must be non-null and non-blank (validated in factory). Must match a branch key in the step’s definition (e.g. `branches_json`).
- **RETRY**: Engine retries according to the step’s retry config (e.g. `retry.maxAttempts`, `retry.backoffSeconds` in step config); when exhausted, workflow is marked FAILED.
- **WAIT**: Engine persists a wait keyed by `waitToken`. Resuming is done via the engine API: `POST /api/v1/workflows/resume/{waitToken}`.
