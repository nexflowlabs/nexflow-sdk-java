package com.nexflow.sdk.dsl;

/**
 * DSL version enforcement for workflow definitions.
 */
public final class DslVersion {

    public static final String V1 = "1";

    private DslVersion() {}

    public static void requireV1(String version) {
        if (version == null || !V1.equals(version.trim())) {
            throw new IllegalArgumentException("Unsupported DSL version: " + version + ". Supported: " + V1);
        }
    }
}
