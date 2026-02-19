/**
 * Core execution contract for Nexflow steps.
 *
 * <h2>Execution contract</h2>
 * <ul>
 *   <li>{@link com.nexflow.sdk.core.StepExecutionContext} is immutable and provides execution id,
 *       workflow name, tenant, retry count, inputs, and step DSL config.</li>
 *   <li>{@link com.nexflow.sdk.core.StepResult} is created only via static factories
 *       ({@link com.nexflow.sdk.core.StepResult#success(java.util.Map) success},
 *       {@link com.nexflow.sdk.core.StepResult#failure() failure},
 *       {@link com.nexflow.sdk.core.StepResult#retry() retry},
 *       {@link com.nexflow.sdk.core.StepResult#branch(String) branch}).</li>
 *   <li>{@link com.nexflow.sdk.core.WorkflowStep#getName() getName()} identifies the step for registry lookup; override for a stable DSL name.</li>
 *   <li>Steps are deterministic with respect to the context they receive; the engine controls retries and persistence.</li>
 * </ul>
 *
 * <h2>What this package does not include</h2>
 * <ul>
 *   <li>Retry execution logic (handled by the engine).</li>
 *   <li>Persistence or workflow state (engine responsibility).</li>
 *   <li>Plugin loading (engine responsibility).</li>
 * </ul>
 */
package com.nexflow.sdk.core;
