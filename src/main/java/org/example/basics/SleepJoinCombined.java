package org.example.basics;

public class SleepJoinCombined {
    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("T1 working " + i);
                sleep(500);                 // T1 pauses itself
            }
            System.out.println("T1 done");
        }, "T1");

        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 2; i++) {
                System.out.println("T2 working " + i);
                sleep(800);                 // T2 pauses itself
            }
            System.out.println("T2 done");
        }, "T2");

        long start = System.currentTimeMillis();

        t1.start();
        t2.start();

        t1.join();                          // main waits for T1
        t2.join();                          // main waits for T2

        long elapsed = System.currentTimeMillis() - start;
        System.out.println("Both finished in ~" + elapsed + " ms");
    }

    static void sleep(long ms) {
        try { Thread.sleep(ms); }
        catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}