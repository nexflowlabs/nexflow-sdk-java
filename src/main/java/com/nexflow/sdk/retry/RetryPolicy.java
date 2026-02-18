package com.nexflow.sdk.retry;

/**
 * @deprecated Use {@link RetryDefinition} instead. Retry is a data definition only;
 * execution is handled by the engine.
 */
@Deprecated(since = "1.1.0", forRemoval = true)
public class RetryPolicy {

    private final int maxAttempts;
    private final long backoffMillis;

    public RetryPolicy(int maxAttempts, long backoffMillis) {
        this.maxAttempts = maxAttempts;
        this.backoffMillis = backoffMillis;
    }

    public int getMaxAttempts() { return maxAttempts; }
    public long getBackoffMillis() { return backoffMillis; }
}
