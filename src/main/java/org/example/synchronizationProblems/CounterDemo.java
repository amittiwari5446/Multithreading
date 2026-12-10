package org.example.synchronizationProblems;

import java.util.concurrent.atomic.AtomicInteger;

public class CounterDemo {
    static class SharedCounter{
        private final AtomicInteger value=new AtomicInteger(0);

        void increment(){
            value.incrementAndGet();
        }

        int get(){
            return value.get();
        }
    }

    public static void main(String[] args) throws InterruptedException{
        SharedCounter counter=new SharedCounter();

        int threadCount=10;
        int iteration=1000;

        Thread[] threads=new Thread[threadCount];

        for(int i=0;i<threadCount;i++){
            threads[i]=new Thread(()->{
                for(int j=0;j<iteration;j++){
                    counter.increment();
                }
            });
            threads[i].start();
        }

        for(Thread th:threads) th.join();

        System.out.println("expected count = "+counter.get());
        System.out.println("actual count = "+(threadCount*iteration));
    }
}
