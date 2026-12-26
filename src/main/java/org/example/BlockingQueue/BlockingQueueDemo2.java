package org.example.BlockingQueue;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class BlockingQueueDemo2 {
    private static final BlockingQueue<String> bq=new LinkedBlockingQueue<>(10);
    private static final String POISON="__POISON__"; //poison pill method

    public static void main(String[] args){
        int n=5;

        Thread[] producers=new Thread[n];
        Thread[] consumers=new Thread[n];

        for(int i=0;i<n;i++){
            int x=i*20;
            producers[i]=new Thread(()->{
                for(int j=x;j<x+20;j++){
                    try {
                        String event="Task-"+j+", (By Producer-"+x/20+")";
                        bq.put(event);
                        System.out.println(event);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            });
        }

        for(int i=0;i<n;i++) {
            int x=i;
            consumers[i]=new Thread(()->{
                while(true){
                    try {
                        String event=bq.take();
                        if (POISON.equals(event)) {
                            break;                       // clean exit
                        }
                        System.out.println("Processing - "+event+" (By Consumer - "+x+")");
                        Thread.sleep(500);
                    }catch(InterruptedException e){
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            });
        }

        for(Thread th:producers) th.start();
        for(Thread th:consumers) th.start();

        try {
            for (Thread th : producers) th.join(); //waits for producer to finish its execution

            //adding 5 poison pill for 5 consumer threads
            for (int i = 0; i < n; i++) {
                bq.put(POISON);
            }

            // Wait for consumers to drain and exit
            for (Thread th : consumers) th.join();
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }

        System.out.println("All task done..............");
    }
}
