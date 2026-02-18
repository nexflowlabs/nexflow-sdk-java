# StepResult Contract

Custom steps return a `StepResult` to tell the engine what happened.

## Status values

| Status   | Meaning |
|----------|--------|
| SUCCESS  | Step completed; `outputs` are merged into execution context. |
| FAILURE  | Step failed; engine follows `onFailure` or marks workflow failed. |
| RETRY    | Step asks engine to retry (subject to step retry policy). |
| BRANCH   | Dynamic branch; `branchName` is the next step name. |

## Factory methods

- `StepResult.success(Map<String, Object> outputs)` – success with outputs (map is copied; immutable result)
- `StepResult.failure()` – failure
- `StepResult.failure(String errorMessage)` – failure with optional message
- `StepResult.retry()` – request retry
- `StepResult.branch(String branchName)` – go to named step (branchName cannot be null or blank)

## Contract

- **SUCCESS**: `outputs` can be null (stored as empty map). Keys become context keys for later steps. Returned map is immutable.
- **FAILURE**: Optional `errorMessage` via `StepResult.failure(String)`; readable with `getErrorMessage()`.
- **BRANCH**: `branchName` must be non-null and non-blank (validated in factory). Must be a valid step name in the workflow.
- **RETRY**: Engine will retry according to the step’s retry definition (if any); otherwise engine policy applies.
