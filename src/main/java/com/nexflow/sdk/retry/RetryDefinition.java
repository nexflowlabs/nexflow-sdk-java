package com.nexflow.sdk.retry;

/**
 * Data-only definition for step retry behavior.
 * Retry execution logic is implemented by the engine, not the SDK.
 */
public final class RetryDefinition {

    private final int maxAttempts;
    private final long backoffMillis;

    public RetryDefinition(int maxAttempts, long backoffMillis) {
        if (maxAttempts < 0) {
            throw new IllegalArgumentException("maxAttempts cannot be negative");
        }
        if (backoffMillis < 0) {
            throw new IllegalArgumentException("backoffMillis cannot be negative");
        }
        this.maxAttempts = maxAttempts;
        this.backoffMillis = backoffMillis;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public long getBackoffMillis() {
        return backoffMillis;
    }
}
