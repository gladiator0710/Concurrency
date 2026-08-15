package org.example.concurrency;

public class JobProcessor {
    private JobStats jobStats;

    public JobProcessor(JobStats jobStats) {
        this.jobStats = jobStats;
    }
    public void process(Job job) {

        System.out.println(
                "Processing " + job.getId()
                        + " on thread: "
                        + Thread.currentThread().getName()
        );

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        jobStats.increment();
        System.out.println(
                "Processing " + job.getId()
                        + " on thread: "
                        + Thread.currentThread().getName()
        );
    }
}