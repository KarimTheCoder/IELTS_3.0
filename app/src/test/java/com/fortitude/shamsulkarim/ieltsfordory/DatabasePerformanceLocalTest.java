package com.fortitude.shamsulkarim.ieltsfordory;

import org.junit.Test;
import java.util.ArrayList;
import java.util.List;

public class DatabasePerformanceLocalTest {

    // A mock version of the database operation to demonstrate the N+1 problem and fix

    static class MockDatabase {
        public long totalTimeSpent = 0;

        public boolean updateFav(String id, String fav) {
            long start = System.nanoTime();
            try {
                // Simulate I/O latency (e.g., 2ms per query)
                Thread.sleep(2);
            } catch (InterruptedException e) {}
            long end = System.nanoTime();
            totalTimeSpent += (end - start);
            return true;
        }

        public boolean updateFavBatch(List<Integer> ids, String fav) {
            long start = System.nanoTime();
            try {
                // Transaction overhead + small overhead per item (e.g., 5ms + 0.1ms per item)
                Thread.sleep(5 + (long)(ids.size() * 0.1));
            } catch (InterruptedException e) {}
            long end = System.nanoTime();
            totalTimeSpent += (end - start);
            return true;
        }
    }

    @Test
    public void testPerformance() {
        System.out.println("Starting Benchmark...");

        // Setup data
        List<Integer> newDataList = new ArrayList<>();
        for(int i = 0; i < 500; i++) {
            newDataList.add(i);
        }

        // Baseline (N+1)
        MockDatabase baselineDb = new MockDatabase();
        long baselineStart = System.currentTimeMillis();
        for(int k = 0; k < newDataList.size(); k++){
            int adva = newDataList.get(k)+1;
            baselineDb.updateFav(""+adva,"True");
        }
        long baselineEnd = System.currentTimeMillis();
        long baselineMs = baselineEnd - baselineStart;
        System.out.println("Baseline (N+1) time: " + baselineMs + " ms");

        // Optimized (Batch)
        MockDatabase optimizedDb = new MockDatabase();
        long optimizedStart = System.currentTimeMillis();
        optimizedDb.updateFavBatch(newDataList, "True");
        long optimizedEnd = System.currentTimeMillis();
        long optimizedMs = optimizedEnd - optimizedStart;
        System.out.println("Optimized time: " + optimizedMs + " ms");

        System.out.println("Improvement: " + (baselineMs - optimizedMs) + " ms (" +
            String.format("%.2f", ((double)(baselineMs - optimizedMs) / baselineMs) * 100) + "%)");
    }
}
