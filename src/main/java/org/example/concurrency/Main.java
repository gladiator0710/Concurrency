package com.example.concurrency;

import org.example.concurrency.Job;
import org.example.concurrency.JobProcessor;
import org.example.concurrency.JobService;

public class Main {

    public static void main(String[] args) {

        JobProcessor processor = new JobProcessor();

        JobService service =
                new JobService(processor);

        Job job1 = new Job("ORDER_101");
        Job job2 = new Job("ORDER_102");
        Job job3 = new Job("ORDER_103");

        Thread t1 = service.submit(job1);
        Thread t2 = service.submit(job2);
        Thread t3 = service.submit(job3);

        System.out.println("All jobs submitted.");
    }
}