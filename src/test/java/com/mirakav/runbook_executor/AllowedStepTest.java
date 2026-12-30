package com.mirakav.runbook_executor;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AllowedStepTest {

    @Test
    void knownStepIsFound() {
        assertEquals(AllowedStep.DISK_SPACE, AllowedStep.fromName("disk_space").get());
    }

    @Test
    void unknownStepIsRefused() {
        assertTrue(AllowedStep.fromName("rm -rf /").isEmpty());
    }
}
