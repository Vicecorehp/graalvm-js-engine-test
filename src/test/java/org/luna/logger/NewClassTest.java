package org.luna.logger;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class NewClassTest {
    @Test
    void test_add() {
        NewClass aClass = new NewClass();
        String expect = "4950";
        String result = aClass.add(100);
        assertEquals(expect, result);
        result = aClass.add(40);
        assertNull(result);
    }

}