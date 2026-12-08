package org.example.basics;

import java.util.concurrent.Semaphore;

//program to print numbers from 1 to 10 in an order using multiple threads
public class OrderedNumberSemaphore {
    public static void main(String[] args){
        int threadCount = 3;
        int num=10;

        Semaphore[] sem=new Semaphore[threadCount];
        for(int i=0;i<threadCount;i++) sem[i]=new Semaphore(0);
        sem[0].release(); //sem[0] start first

        Thread[] threads=new Thread[threadCount];

        for(int t=0;t<threadCount;t++){
            final int id=t;
            threads[t]=new Thread(()->{
                try {
                    for(int n=id+1;n<=num;n+=threadCount){
                        sem[id].acquire();
                        System.out.println("T "+id+" -> "+n);
                        sem[(id+1)%threadCount].release();
                    }
                    sem[(id+1)%threadCount].release();
                }catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                }
            });
        }

        for(Thread th:threads){
            th.start();
        }
    }
}
