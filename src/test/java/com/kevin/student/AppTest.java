package com.kevin.student;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    @Test
    void testPass() {
        assertEquals("PASS", App.checkResult(75));
    }

    @Test
    void testFail() {
        assertEquals("FAIL", App.checkResult(20));
    }

    @Test
    void testBoundaryPass() {
        assertEquals("PASS", App.checkResult(40));
    }

    @Test
    void testBoundaryFail() {
        assertEquals("FAIL", App.checkResult(39));
    }
}