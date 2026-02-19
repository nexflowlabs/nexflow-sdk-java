package contract;

import com.nexflow.sdk.retry.RetryDefinition;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Contract tests for RetryDefinition: validation and getters.
 */
@DisplayName("RetryDefinition contract")
class RetryDefinitionContractTest {

    @Nested
    @DisplayName("validation")
    class Validation {

        @Test
        @DisplayName("maxAttempts negative throws IllegalArgumentException")
        void maxAttemptsNegativeThrows() {
            assertThrows(IllegalArgumentException.class, () -> new RetryDefinition(-1, 0));
        }

        @Test
        @DisplayName("backoffMillis negative throws IllegalArgumentException")
        void backoffMillisNegativeThrows() {
            assertThrows(IllegalArgumentException.class, () -> new RetryDefinition(3, -1));
        }

        @Test
        @DisplayName("zero maxAttempts and zero backoffMillis are allowed")
        void zeroAllowed() {
            RetryDefinition r = new RetryDefinition(0, 0);
            assertEquals(0, r.getMaxAttempts());
            assertEquals(0, r.getBackoffMillis());
        }
    }

    @Nested
    @DisplayName("getters")
    class Getters {

        @Test
        @DisplayName("getMaxAttempts and getBackoffMillis return constructor values")
        void gettersReturnValues() {
            RetryDefinition r = new RetryDefinition(5, 1000);
            assertEquals(5, r.getMaxAttempts());
            assertEquals(1000, r.getBackoffMillis());
        }
    }
}
