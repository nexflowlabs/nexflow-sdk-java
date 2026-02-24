package contract;

import com.nexflow.sdk.core.StepExecutionContext;
import com.nexflow.sdk.core.StepResult;
import com.nexflow.sdk.core.WorkflowStep;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Contract tests for WorkflowStep: default getType(), execute receives context and returns StepResult.
 */
@DisplayName("WorkflowStep contract")
class WorkflowStepContractTest {

    @Test
    @DisplayName("default getType() returns class simple name when not overridden")
    void defaultGetTypeReturnsSimpleName() {
        WorkflowStep step = new StubStep();
        assertEquals("StubStep", step.getType());
    }

    private static final class StubStep implements WorkflowStep {
        @Override
        public StepResult execute(StepExecutionContext context) {
            return StepResult.success(Map.of());
        }
    }

    @Test
    @DisplayName("typed implementation returns overridden getType()")
    void typedStepReturnsOverriddenType() {
        WorkflowStep step = new WorkflowStep() {
            @Override
            public String getType() { return "custom_step"; }
            @Override
            public StepResult execute(StepExecutionContext context) { return StepResult.success(Map.of()); }
        };
        assertEquals("custom_step", step.getType());
    }

    @Test
    @DisplayName("execute receives context with executionId and inputs")
    void executeReceivesContext() {
        WorkflowStep step = ctx -> {
            assertEquals("exec-1", ctx.getExecutionId());
            assertEquals(1, ctx.getInputs().get("x"));
            return StepResult.success(Map.of("seen", true));
        };
        StepExecutionContext context = new StepExecutionContext(
                "exec-1", "wf", "t1", 0,
                Map.of("x", 1),
                Map.of()
        );
        StepResult result = step.execute(context);
        assertEquals(StepResult.Status.SUCCESS, result.getStatus());
        assertTrue((Boolean) result.getOutputs().get("seen"));
    }

    @Test
    @DisplayName("execute can return SUCCESS, FAILURE, RETRY, BRANCH, WAIT")
    void executeCanReturnAllStatuses() {
        for (StepResult.Status status : StepResult.Status.values()) {
            StepResult toReturn = switch (status) {
                case SUCCESS -> StepResult.success(Map.of());
                case FAILURE -> StepResult.failure();
                case RETRY -> StepResult.retry();
                case BRANCH -> StepResult.branch("b");
                case WAIT -> StepResult.waitForEvent("token", null);
            };
            WorkflowStep step = ctx -> toReturn;
            StepResult result = step.execute(new StepExecutionContext("e", "w", "t", 0, Map.of(), Map.of()));
            assertEquals(status, result.getStatus());
        }
    }
}
