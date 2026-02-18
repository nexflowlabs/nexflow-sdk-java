package com.nexflow.sdk.plugin;

import java.util.regex.Pattern;

/**
 * Binds a step name to its implementation class for plugin loading.
 */
public final class StepDescriptor {

    private static final Pattern NAME_PATTERN = Pattern.compile("^[a-zA-Z][a-zA-Z0-9_]*$");

    private final String name;
    private final String className;

    public StepDescriptor(String name, String className) {
        validateName(name);
        if (className == null || className.isBlank()) {
            throw new IllegalArgumentException("className cannot be null or blank");
        }
        this.name = name;
        this.className = className;
    }

    private static void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Step name cannot be null or blank");
        }
        if (!NAME_PATTERN.matcher(name).matches()) {
            throw new IllegalArgumentException("Invalid step name: " + name + ". Use [a-zA-Z][a-zA-Z0-9_]*");
        }
    }

    public String getName() { return name; }
    public String getClassName() { return className; }
}
