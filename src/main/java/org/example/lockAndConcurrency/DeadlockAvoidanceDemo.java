package org.example.lockAndConcurrency;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class DeadlockAvoidanceDemo {

    private static final ReentrantLock lockA = new ReentrantLock();
    private static final ReentrantLock lockB = new ReentrantLock();

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> doWork("T1", lockA, lockB), "T1");
        Thread t2 = new Thread(() -> doWork("T2", lockB, lockA), "T2");

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Both threads finished — no deadlock!");
    }

    private static void doWork(String name, ReentrantLock first, ReentrantLock second) {
        while (true) {
            boolean gotFirst = false;
            boolean gotSecond = false;
            try {
                gotFirst = first.tryLock(100, TimeUnit.MILLISECONDS);
                if (!gotFirst) continue;          // couldn't get first — retry

                gotSecond = second.tryLock(100, TimeUnit.MILLISECONDS);
                if (!gotSecond) continue;         // couldn't get second — release & retry

                // Both locks acquired — do the work
                System.out.println(name + ": acquired both locks, doing work");
                Thread.sleep(300);
                System.out.println(name + ": work done");
                return;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            } finally {
                // Release in reverse order; only unlock what we actually hold
                if (gotSecond) second.unlock();
                if (gotFirst)  first.unlock();
            }
        }
    }


}
