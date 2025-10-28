package org.luna;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StringTest {
    @Test
    void test_format() {
        String formatted = String.format("let %s = %d", "number", 114514);
        assertEquals("let number = 114514", formatted);
    }
}
