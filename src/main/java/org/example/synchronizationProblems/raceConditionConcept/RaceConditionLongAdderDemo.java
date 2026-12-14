package org.example.synchronizationProblems.raceConditionConcept;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.LongAdder;

public class RaceConditionLongAdderDemo {
    static int counter=10000;
    static final LongAdder count=new LongAdder();

    public static void main(String[] args) throws InterruptedException{

        Runnable task = () -> {
            for (int i = 0; i < counter; i++){
                count.increment();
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
//its fastest and uses stripped cells mechanism.
// LongAdder reduces contention by spreading writes across internal cells. It typically outperforms AtomicInteger when many threads hammer the same counter.