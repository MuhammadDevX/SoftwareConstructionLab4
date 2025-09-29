
/* Copyright (c) 2007-2016 MIT 6.005 course staff, all rights reserved.
 * Redistribution of original or derived work requires permission of course staff.
 */
package rules;

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * JUnit tests for RulesOf6005.
 */
public class RulesOf6005Test {
    
    /**
     * Tests the mayUseCodeInAssignment method.
     */
    @Test
    public void testMayUseCodeInAssignment() {
        assertFalse("Expected false: un-cited publicly-available code",
                RulesOf6005.mayUseCodeInAssignment(false, true, false, false, false));
        assertTrue("Expected true: self-written required code",
                RulesOf6005.mayUseCodeInAssignment(true, false, true, true, true));
    }

    /**
     * Code written by yourself should always be allowed, regardless of other flags.
     */
    @Test
    public void testSelfWrittenAlwaysAllowed() {
        assertTrue("Expected true: self-written code should always be allowed",
                RulesOf6005.mayUseCodeInAssignment(true, true, true, false, false));
    }

    /**
     * Publicly available code with citation should be allowed.
     */
    @Test
    public void testPublicCodeWithCitation() {
        assertTrue("Expected true: publicly available code with citation",
                RulesOf6005.mayUseCodeInAssignment(false, true, false, true, false));
    }

    /**
     * Not written by you, not public, but implementation required should be allowed.
     */
    @Test
    public void testImplementationRequiredAllows() {
        assertTrue("Expected true: implementation required",
                RulesOf6005.mayUseCodeInAssignment(false, false, false, false, true));
    }
}
