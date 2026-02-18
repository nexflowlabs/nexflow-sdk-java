/**
 * Plugin contract for Nexflow custom steps.
 *
 * <ul>
 *   <li>{@link com.nexflow.sdk.plugin.PluginMetadata} describes a plugin: name, version, engine/SDK version bounds, and step descriptors.</li>
 *   <li>{@link com.nexflow.sdk.plugin.StepDescriptor} binds a step name to its implementation class name so the engine can load it.</li>
 * </ul>
 * Version strings should follow semantic versioning (e.g. 1.0.0). Use {@link com.nexflow.sdk.version.Version} for comparison when needed.
 */
package com.nexflow.sdk.plugin;
