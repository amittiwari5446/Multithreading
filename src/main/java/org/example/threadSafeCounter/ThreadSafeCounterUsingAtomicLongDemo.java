package org.example.threadSafeCounter;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicLong;

public class ThreadSafeCounterUsingAtomicLongDemo {

    private final AtomicLong value = new AtomicLong(0);

    public void increment() { value.incrementAndGet(); }
    public void decrement() { value.decrementAndGet(); }
    public long getValue()  { return value.get(); }

    public static void main(String[] args) {

        final ThreadSafeCounterUsingAtomicLongDemo counter =
                new ThreadSafeCounterUsingAtomicLongDemo();

        int workers = 8;
        int ops = 10_000;

        CountDownLatch done = new CountDownLatch(workers);

        for (int i = 0; i < workers; i++) {
            new Thread(() -> {
                for (int j = 0; j < ops; j++) counter.increment();
                for (int j = 0; j < ops; j++) counter.decrement();
                done.countDown();
            }).start();
        }

        try {
            done.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("-------------All threads finished-------------");
        System.out.println("Expected count: 0");
        System.out.println("Actual count:   " + counter.getValue());
    }
}
