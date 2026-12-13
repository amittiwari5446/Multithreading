package org.example.synchronizationProblems.raceConditionConcept;

import java.util.concurrent.atomic.AtomicInteger;

public class RaceConditionAtomicIntegerDemo {
    static int counter=10000;
    static final AtomicInteger count=new AtomicInteger(0);

    public static void main(String[] args) throws InterruptedException{

        Runnable task = () -> {
            for (int i = 0; i < counter; i++){
                count.incrementAndGet(); // atomic: read-modify-write in one step
            }
        };

        Thread A = new Thread(task,"Thread-A");
        Thread B = new Thread(task,"Thread-B");

        A.start();
        B.start();

        A.join();
        B.join();

        System.out.println("Actual count: "+count);
        System.out.println("Expected count: "+(2*counter));

    }
}
//it is fast and uses CAS mechanism
//its lock free and non blocking
