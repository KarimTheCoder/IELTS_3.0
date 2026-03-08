package com.fortitude.shamsulkarim.ieltsfordory;

public class DatabasePerformanceTest {

    public static void main(String[] args) {
        System.out.println("Starting Benchmark...");
        // Simulating the N+1 query issue.
        int N = 1000;

        long startWithoutTransaction = System.currentTimeMillis();
        for (int i = 0; i < N; i++) {
            // simulate individual database updates with implied transactions
            simulateDbOperation(1);
        }
        long endWithoutTransaction = System.currentTimeMillis();
        long timeWithoutTransaction = endWithoutTransaction - startWithoutTransaction;

        long startWithTransaction = System.currentTimeMillis();
        // simulate transaction begin overhead
        simulateDbOperation(1);
        for (int i = 0; i < N; i++) {
            simulateDbOperation(0); // practically zero overhead when inside transaction for local mock
        }
        // simulate transaction end overhead
        simulateDbOperation(1);
        long endWithTransaction = System.currentTimeMillis();
        long timeWithTransaction = endWithTransaction - startWithTransaction;

        System.out.println("Time without transaction (simulated " + N + " auto-commits): " + timeWithoutTransaction + "ms");
        System.out.println("Time with transaction (simulated 1 explicit transaction with " + N + " ops): " + timeWithTransaction + "ms");
    }

    private static void simulateDbOperation(int msDelay) {
        try {
            Thread.sleep(msDelay);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
