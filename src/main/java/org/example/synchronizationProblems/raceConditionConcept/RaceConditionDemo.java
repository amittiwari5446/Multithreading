package org.example.synchronizationProblems.raceConditionConcept;

public class RaceConditionDemo {
    static int count=0;
    static int counter=10000;

    public static void main(String[] args) throws InterruptedException{

        Runnable task = () -> {
            for (int i = 0; i < counter; i++) count++;
        };

        Thread A = new Thread(task);
        Thread B = new Thread(task);

        A.start();
        B.start();

        A.join();
        B.join();

        System.out.println("Actual count: "+count);
        System.out.println("Expected count: "+(2*counter));

        //actual count changes on every execution. this non determinism is called race condition.
    }
}
//In Java, a data race exists whenever two threads access the same non-final field and at least one writes, without synchronization.
// Compound operations like ++, --, +=, and check-then-act (if (x != null) x.foo()) are all prime suspects.
// Prefer AtomicInteger/LongAdder for counters and synchronized/ReentrantLock for compound logic.
