package algorithms;

import metrics.PerformanceTracker;
import java.util.Optional;

public class BoyerMooreMajorityVote {
    public static Optional<Integer> findMajority(int[] arr, PerformanceTracker tracker) {
        if (tracker == null) tracker = new PerformanceTracker();

        if (arr == null || arr.length == 0) {
            return Optional.empty();
        }

        int candidate = 0;
        int count = 0;
        tracker.assignments += 2;

        // Step 1: Candidate selection
        for (int i = 0; i < arr.length; i++) {
            tracker.arrayAccesses++;
            if (count == 0) {
                candidate = arr[i];
                count = 1;
                tracker.assignments += 2;
            } else {
                tracker.comparisons++;
                if (arr[i] == candidate) {
                    count++;
                    tracker.assignments++;
                } else {
                    count--;
                    tracker.assignments++;
                }
            }
        }

        // Step 2: Verification
        int occurrences = 0;
        for (int i = 0; i < arr.length; i++) {
            tracker.arrayAccesses++;
            tracker.comparisons++;
            if (arr[i] == candidate) occurrences++;
        }

        if (occurrences > arr.length / 2) {
            return Optional.of(candidate);
        } else {
            return Optional.empty();
        }
    }
}