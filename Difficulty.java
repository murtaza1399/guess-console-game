package mypack;

public enum Difficulty {

    EASY(1, 10, 5),
    MEDIUM(1, 50, 7),
    HARD(1, 100, 10);

    private final int min;
    private final int max;
    private final int maxAttempts;

    Difficulty(int min, int max, int maxAttempts) {
        this.min = min;
        this.max = max;
        this.maxAttempts = maxAttempts;
    }

    public int getMin() {
        return min;
    }

    public int getMax() {
        return max;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }
}