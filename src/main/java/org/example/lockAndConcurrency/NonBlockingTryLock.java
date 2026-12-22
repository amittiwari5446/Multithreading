package org.example.lockAndConcurrency;

import java.util.concurrent.locks.ReentrantLock;

public class NonBlockingTryLock {
    private static final ReentrantLock lock=new ReentrantLock();

    public static void main(String[] args) throws InterruptedException{
        // Thread 1 acquires the lock and holds it for 2 seconds
        Thread holder=new Thread(()->{
            lock.lock();
            try {
                System.out.println("Holder: acquired lock, holding for 2s");
                Thread.sleep(2000);
            }catch(InterruptedException e){
                Thread.currentThread().interrupt();
            }finally {
                lock.unlock();
                System.out.println("Holder: released lock");
            }
        },"Holder");

        holder.start();
        Thread.sleep(200); // give holder time to grab the lock

        // Thread 2 tries to acquire without blocking
        Thread contender=new Thread(()->{
           if(lock.tryLock()){
               try {
                   System.out.println("Contender: acquired lock");
               }finally {
                   lock.unlock();
               }
           }else{
               System.out.println("Contender: lock busy — doing something else");
           }
        },"Contender");

        contender.start();

        holder.join();
        contender.join();
    }
}
