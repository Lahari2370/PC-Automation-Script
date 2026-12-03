package com.Qa.Pcat.Utilities;

import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.EventPublisher;
import io.cucumber.plugin.event.PickleStepTestStep;
import io.cucumber.plugin.event.Status;
import io.cucumber.plugin.event.TestStepFinished;
import io.cucumber.plugin.event.TestStepStarted;

public class StepListener implements ConcurrentEventListener{
	 // Stores step name separately for each thread (parallel safe)
    private static ThreadLocal<String> currentStep = new ThreadLocal<>();

    // Stores step result separately for each thread (parallel safe)
    private static ThreadLocal<Status> currentStepStatus = new ThreadLocal<>();

    /**
     * Returns currently executing step name
     */
    public static String getCurrentStep() {
        return currentStep.get();
    }

    /**
     * Returns current step execution status
     */
    public static Status getCurrentStepStatus() {
        return currentStepStatus.get();
    }

    /**
     * Cucumber event publisher
     * This listens to step start and step finish events
     */
    @Override
    public void setEventPublisher(EventPublisher publisher) {

        // Triggered when a step starts execution
        publisher.registerHandlerFor(TestStepStarted.class, event -> {

            // Only capture actual Gherkin steps (ignore hooks)
            if (event.getTestStep() instanceof PickleStepTestStep) {

                PickleStepTestStep step = (PickleStepTestStep) event.getTestStep();

                // Store step text (Example: "user enters valid credentials")
                currentStep.set(step.getStep().getText());
            }
        });

        // Triggered when a step finishes execution
        publisher.registerHandlerFor(TestStepFinished.class, event -> {

            // Only capture actual Gherkin steps
            if (event.getTestStep() instanceof PickleStepTestStep) {

                // Store step execution result (PASSED / FAILED / SKIPPED)
                currentStepStatus.set(event.getResult().getStatus());
            }
        });
    }
    
}
