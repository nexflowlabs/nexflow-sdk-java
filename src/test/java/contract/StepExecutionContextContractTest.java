package contract;

import com.nexflow.sdk.core.StepExecutionContext;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Contract tests for StepExecutionContext: immutability, defensive copy of inputs and stepConfig.
 */
@DisplayName("StepExecutionContext contract")
class StepExecutionContextContractTest {

    @Nested
    @DisplayName("construction and getters")
    class Construction {

        @Test
        @DisplayName("null inputs become empty map")
        void nullInputsBecomeEmpty() {
            StepExecutionContext ctx = new StepExecutionContext("e1", "wf", "t1", 0, null, Map.of());
            assertNotNull(ctx.getInputs());
            assertTrue(ctx.getInputs().isEmpty());
        }

        @Test
        @DisplayName("null stepConfig becomes empty map")
        void nullStepConfigBecomesEmpty() {
            StepExecutionContext ctx = new StepExecutionContext("e1", "wf", "t1", 0, Map.of(), null);
            assertNotNull(ctx.getStepConfig());
            assertTrue(ctx.getStepConfig().isEmpty());
        }

        @Test
        @DisplayName("identity and retry count are preserved")
        void identityPreserved() {
            StepExecutionContext ctx = new StepExecutionContext("ex-1", "workflowA", "tenant-2", 3, Map.of(), Map.of());
            assertEquals("ex-1", ctx.getExecutionId());
            assertEquals("workflowA", ctx.getWorkflowName());
            assertEquals("tenant-2", ctx.getTenantId());
            assertEquals(3, ctx.getRetryCount());
        }
    }

    @Nested
    @DisplayName("immutability")
    class Immutability {

        @Test
        @DisplayName("getInputs() returns unmodifiable map")
        void getInputsIsUnmodifiable() {
            StepExecutionContext ctx = new StepExecutionContext("e1", "wf", "t1", 0, Map.of("a", 1), Map.of());
            Map<String, Object> inputs = ctx.getInputs();
            assertThrows(UnsupportedOperationException.class, () -> inputs.put("b", 2));
        }

        @Test
        @DisplayName("getStepConfig() returns unmodifiable map")
        void getStepConfigIsUnmodifiable() {
            StepExecutionContext ctx = new StepExecutionContext("e1", "wf", "t1", 0, Map.of(), Map.of("k", "v"));
            Map<String, Object> config = ctx.getStepConfig();
            assertThrows(UnsupportedOperationException.class, () -> config.put("x", "y"));
        }

        @Test
        @DisplayName("mutating passed-in inputs map after construction does not change context inputs")
        void inputsDefensiveCopy() {
            Map<String, Object> mutable = new HashMap<>(Map.of("a", 1));
            StepExecutionContext ctx = new StepExecutionContext("e1", "wf", "t1", 0, mutable, Map.of());
            mutable.put("a", 999);
            assertEquals(1, ctx.getInputs().get("a"));
        }

        @Test
        @DisplayName("mutating passed-in stepConfig map after construction does not change context stepConfig")
        void stepConfigDefensiveCopy() {
            Map<String, Object> mutable = new HashMap<>(Map.of("k", "v"));
            StepExecutionContext ctx = new StepExecutionContext("e1", "wf", "t1", 0, Map.of(), mutable);
            mutable.put("k", "overwrite");
            assertEquals("v", ctx.getStepConfig().get("k"));
        }
    }
}
