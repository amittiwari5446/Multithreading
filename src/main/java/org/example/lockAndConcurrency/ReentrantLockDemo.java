package org.example.lockAndConcurrency;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Condition;

public class ReentrantLockDemo {
    private final int max;
    private int count=1;

    public ReentrantLockDemo(int max) {
        this.max = max;
    }

    private final ReentrantLock lock=new ReentrantLock();
    private final Condition oddCondition=lock.newCondition();
    private final Condition evenCondition=lock.newCondition();

    public void printOdd(){
        lock.lock();
        try {
            while(count<=max){
                while (count%2==0){
                    oddCondition.await();
                }

                if(count>max) break;

                System.out.println(Thread.currentThread().getName()+" - "+count);

                count++;
                evenCondition.signalAll(); //alternate signalling
            }
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }finally {
            lock.unlock();
        }
    }

    public void printEven(){
        lock.lock();
        try {
            while (count<=max){
                while(count%2!=0){
                    evenCondition.await();
                }

                if(count>max) break;

                System.out.println(Thread.currentThread().getName()+" - "+count);
                count++;
                oddCondition.signalAll();   //alternate signalling
            }
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }finally{
            lock.unlock();
        }
    }


    public static void main(String[] args){
        ReentrantLockDemo demo=new ReentrantLockDemo(10);
        Thread t1=new Thread(()->{
            demo.printOdd();
        },"oddThread");

        Thread t2=new Thread(()->{
            demo.printEven();
        },"evenThread");

        t1.start();
        t2.start();
    }

}
