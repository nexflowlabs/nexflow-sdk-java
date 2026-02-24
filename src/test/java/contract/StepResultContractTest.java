package contract;

import com.nexflow.sdk.core.StepResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Contract tests for StepResult: immutability, factory behavior, branch validation.
 */
@DisplayName("StepResult contract")
class StepResultContractTest {

    @Nested
    @DisplayName("factory methods")
    class FactoryMethods {

        @Test
        @DisplayName("success(null) produces SUCCESS with empty outputs")
        void successNullProducesEmptyOutputs() {
            StepResult r = StepResult.success(null);
            assertEquals(StepResult.Status.SUCCESS, r.getStatus());
            assertNotNull(r.getOutputs());
            assertTrue(r.getOutputs().isEmpty());
        }

        @Test
        @DisplayName("success(map) produces SUCCESS with copied outputs")
        void successWithMapCopiesOutputs() {
            Map<String, Object> mutable = new HashMap<>(Map.of("a", 1));
            StepResult r = StepResult.success(mutable);
            mutable.put("b", 2);
            assertEquals(1, r.getOutputs().size());
            assertEquals(1, r.getOutputs().get("a"));
            assertNull(r.getOutputs().get("b"));
        }

        @Test
        @DisplayName("failure() produces FAILURE with null errorMessage")
        void failureNoMessage() {
            StepResult r = StepResult.failure();
            assertEquals(StepResult.Status.FAILURE, r.getStatus());
            assertNull(r.getErrorMessage());
        }

        @Test
        @DisplayName("failure(message) produces FAILURE with errorMessage")
        void failureWithMessage() {
            StepResult r = StepResult.failure("timeout");
            assertEquals(StepResult.Status.FAILURE, r.getStatus());
            assertEquals("timeout", r.getErrorMessage());
        }

        @Test
        @DisplayName("retry() produces RETRY")
        void retryProducesRetry() {
            StepResult r = StepResult.retry();
            assertEquals(StepResult.Status.RETRY, r.getStatus());
        }

        @Test
        @DisplayName("branch(name) produces BRANCH with branchName")
        void branchProducesBranch() {
            StepResult r = StepResult.branch("HIGH");
            assertEquals(StepResult.Status.BRANCH, r.getStatus());
            assertEquals("HIGH", r.getBranchName());
        }

        @Test
        @DisplayName("branch(null) throws IllegalArgumentException")
        void branchNullThrows() {
            assertThrows(IllegalArgumentException.class, () -> StepResult.branch(null));
        }

        @Test
        @DisplayName("branch(blank) throws IllegalArgumentException")
        void branchBlankThrows() {
            assertThrows(IllegalArgumentException.class, () -> StepResult.branch(""));
            assertThrows(IllegalArgumentException.class, () -> StepResult.branch("   "));
        }
    }

    @Nested
    @DisplayName("immutability")
    class Immutability {

        @Test
        @DisplayName("getOutputs() returns unmodifiable map")
        void getOutputsIsUnmodifiable() {
            StepResult r = StepResult.success(Map.of("k", "v"));
            Map<String, Object> out = r.getOutputs();
            assertThrows(UnsupportedOperationException.class, () -> out.put("x", 1));
            assertThrows(UnsupportedOperationException.class, () -> out.clear());
        }

        @Test
        @DisplayName("mutating original map after success() does not change result outputs")
        void successDefensiveCopy() {
            Map<String, Object> map = new HashMap<>(Map.of("a", 1));
            StepResult r = StepResult.success(map);
            map.put("a", 999);
            assertEquals(1, r.getOutputs().get("a"));
        }
    }
}
