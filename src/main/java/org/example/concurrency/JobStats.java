package org.example.concurrency;

public class JobStats {

    private int processedJobs = 0;

    public void increment() {
        processedJobs++;
    }

    public int getProcessedJobs() {
        return processedJobs;
    }
}