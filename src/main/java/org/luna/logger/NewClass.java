package org.luna.logger;

public class NewClass {
    public String add(int count) {
        if (count < 50) {
            System.out.println("count is too small");
            return null;
        }
        int result = 0;
        for (int i = 0; i < count; i++) {
            result += i;
        }
        return String.valueOf(result);
    }
}
