package org.luna;

import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.Value;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class GraalvmTest {
    @Test
    void test_eval_basic() {
        try (Context context = Context.create()) {
            Value evalResult = context.eval("js", """
                    var result = 0;
                    for (let i = 0; i < 100; i++) {
                        result += i;
                    }
                    result;""");
            int result = evalResult.asInt();
            assertEquals(4950, result);
        }
    }

    @Test
    void test_eval_log() {
        try (Context context = Context.create()) {
            assertDoesNotThrow(() -> context.eval("js", """
                    var result = 0;
                    for (let i = 1; i <= 100; i++) {
                        result += i;
                    }
                    console.log("1 + 2 + .. + 100 = " + result);"""));
        }
    }

    @Test
    void test_eval_single_function() {
        try (Context context = Context.create()) {
            Value jsFunction = context.eval("js", """
                    (function main(data) {
                        if (data === true) {
                            return 100;
                        }
                        return -1;
                    })""");
            int result = jsFunction.execute(true).asInt();
            assertEquals(100, result);
            result = jsFunction.execute(false).asInt();
            assertEquals(-1, result);
        }
    }

    @Test
    void test_eval_selected_function() {
        try (Context context = Context.create()) {
            context.eval("js", """
                    function test() {
                        console.log('do nothing');
                    }
                    function main(data) {
                        if (data === true) {
                            return 100;
                        }
                        return -1;
                    }""");
            Value selectedFunction = context.getBindings("js").getMember("main");
            int result = selectedFunction.execute(true).asInt();
            assertEquals(100, result);
        }
    }
}
