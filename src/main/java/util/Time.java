package util;

public final class Time {
    private static float deltaTime = Settings.FIXED_TIME_STEP;
    private static long lastTime = System.nanoTime();

    private Time() {
    }

    public static void beginFrame() {
        long now = System.nanoTime();
        deltaTime = (now - lastTime) / 1_000_000_000.0f;
        lastTime = now;
    }

    public static float deltaTime() {
        return deltaTime;
    }
}

