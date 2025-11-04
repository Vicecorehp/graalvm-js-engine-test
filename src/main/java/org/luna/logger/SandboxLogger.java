package org.luna.logger;

public class SandboxLogger {
    public void info(String format, Object... args) {
        System.out.printf("[INFO]" + format, args);
    }

    public void error(String format, Object... args) {
        System.out.printf("[ERROR]" + format, args);
    }
}
