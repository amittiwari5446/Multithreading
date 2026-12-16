package org.example.synchronizationProblems.raceConditionConcept;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class RaceConditionReentrantLockDemo {
    static int count=0;
    static final Lock lock=new ReentrantLock();

    static void incrementSafe(int n){
        for(int i=0;i<n;i++){
            lock.lock();
            try {
                count++;
            }finally{
                lock.unlock();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException{
        int N=10000;
        Thread t1=new Thread(()->incrementSafe(N));
        Thread t2=new Thread(()->incrementSafe(N));

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("actual count: "+(2*N));
        System.out.println("calculated count: "+(count));
    }
}
