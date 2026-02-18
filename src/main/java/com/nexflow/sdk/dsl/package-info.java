/**
 * Workflow DSL models and versioning for Nexflow.
 *
 * <ul>
 *   <li>{@link com.nexflow.sdk.dsl.WorkflowDefinitionModel} is the pure model for DSL v1.</li>
 *   <li>{@link com.nexflow.sdk.dsl.DslVersion} enforces supported DSL version.</li>
 * </ul>
 * The engine deserializes the same JSON shape; this package is for building and validating from the SDK side.
 */
package com.nexflow.sdk.dsl;
