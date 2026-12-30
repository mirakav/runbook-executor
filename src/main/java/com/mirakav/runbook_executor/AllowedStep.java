package com.mirakav.runbook_executor;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public enum AllowedStep {

    DISK_SPACE("disk_space", List.of("df", "-h"), 5),
    MEMORY_USAGE("memory_usage", List.of("free", "-m"), 5),
    UPTIME("uptime", List.of("uptime"), 5);

    private final String stepName;
    private final List<String> command;
    private final int timeoutSeconds;

    AllowedStep(String stepName, List<String> command, int timeoutSeconds) {
        this.stepName = stepName;
        this.command = command;
        this.timeoutSeconds = timeoutSeconds;
    }

    public String getStepName() { return stepName; }
    public List<String> getCommand() { return command; }
    public int getTimeoutSeconds() { return timeoutSeconds; }

    // Finds a step by its name. Anything not in this list returns empty.
    public static Optional<AllowedStep> fromName(String name) {
        return Arrays.stream(values())
                .filter(step -> step.stepName.equals(name))
                .findFirst();
    }
}
