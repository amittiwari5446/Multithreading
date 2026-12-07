package org.example.basics;

import java.util.concurrent.Semaphore;

//prints odd even sequentially using Semaphore
public class OddEvenSemaphore {
    private static final int max=10;
    private static int num=1;
    public static void main(String[] args){
        Semaphore oddSem=new Semaphore(1);
        Semaphore evenSem=new Semaphore(0);

        Thread oddThread=new Thread(()->{
            try {
                while (true){
                    oddSem.acquire();
                    if(num>max){
                        evenSem.release();
                        return;
                    }
                    System.out.println("oddThread: " + num++);
                    evenSem.release();
                }
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        });

        Thread evenThread=new Thread(()->{
           try {
               while (true){
                   evenSem.acquire();
                   if(num>max){
                       oddSem.release();
                       return;
                   }
                   System.out.println("evenThread: " + num++);
                   oddSem.release();
               }
           }catch (InterruptedException e){
               Thread.currentThread().interrupt();
           }
        });

        oddThread.start();
        evenThread.start();
    }
}
