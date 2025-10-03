package metrics;

public class PerformanceTracker {
    public long comparisons = 0;
    public long assignments = 0;
    public long arrayAccesses = 0;
    public long timeNs = 0;

    public void reset() {
        comparisons = 0;
        assignments = 0;
        arrayAccesses = 0;
        timeNs = 0;
    }

    public void setTimeNs(long ns) {
        this.timeNs = ns;
    }

    @Override
    public String toString() {
        return String.format("timeNs=%d, comparisons=%d, assignments=%d, arrayAccesses=%d",
                timeNs, comparisons, assignments, arrayAccesses);
    }
}
