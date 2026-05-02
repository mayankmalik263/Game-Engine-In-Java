package util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class TimeTest {
    @Test
    void deltaTimeShouldBeNonNegative() throws InterruptedException {
        Time.beginFrame();
        Thread.sleep(5);
        Time.beginFrame();
        Assertions.assertTrue(Time.deltaTime() >= 0.0f);
    }
}

