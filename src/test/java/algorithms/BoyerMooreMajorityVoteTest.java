package algorithms;

import metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

public class BoyerMooreMajorityVoteTest {
    @Test
    public void testEmptyArray() {
        int[] a = {};
        Optional<Integer> r = BoyerMooreMajorityVote.findMajority(a, new PerformanceTracker());
        assertFalse(r.isPresent());
    }

    @Test
    public void testSingleElement() {
        int[] a = {5};
        Optional<Integer> r = BoyerMooreMajorityVote.findMajority(a, new PerformanceTracker());
        assertTrue(r.isPresent());
        assertEquals(5, r.get());
    }

    @Test
    public void testHasMajority() {
        int[] a = {2, 2, 1, 2, 3, 2, 2};
        Optional<Integer> r = BoyerMooreMajorityVote.findMajority(a, new PerformanceTracker());
        assertTrue(r.isPresent());
        assertEquals(2, r.get());
    }

    @Test
    public void testNoMajority() {
        int[] a = {1, 2, 3, 4, 4, 3, 2, 1};
        Optional<Integer> r = BoyerMooreMajorityVote.findMajority(a, new PerformanceTracker());
        assertFalse(r.isPresent());
    }

    @Test
    public void testAllSame() {
        int[] a = new int[100];
        for (int i = 0; i < a.length; i++) a[i] = 7;
        Optional<Integer> r = BoyerMooreMajorityVote.findMajority(a, new PerformanceTracker());
        assertTrue(r.isPresent());
        assertEquals(7, r.get());
    }
}