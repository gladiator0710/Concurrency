package com.example.concurrency;

import org.example.concurrency.Job;
import org.example.concurrency.JobProcessor;
import org.example.concurrency.JobService;
import org.example.concurrency.JobStats;

public class Main {

    public static void main(String[] args) throws InterruptedException {


        JobStats stats = new JobStats();
        JobProcessor processor = new JobProcessor(stats);
        JobService service =
                new JobService(processor);

        Thread[] threads = new Thread[1000];

        for (int i = 0; i < 1000; i++) {

            Job job =
                    new Job("ORDER_" + i);

            threads[i] = service.submit(job);
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println(
                "Expected: 1000"
        );

        System.out.println(
                "Actual: " + stats.getProcessedJobs()
        );
    }
}