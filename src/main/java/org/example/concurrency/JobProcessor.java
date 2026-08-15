package org.example.concurrency;

public class JobProcessor {

    public void process(Job job) {

        System.out.println(
                "Processing job: " + job.getId()
        );

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println(
                "Completed job: " + job.getId()
        );
    }
}