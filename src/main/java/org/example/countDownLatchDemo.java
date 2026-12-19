package org.example;

import java.util.concurrent.CountDownLatch;

public class countDownLatchDemo {
    public static void main(String[] args){
        CountDownLatch latch=new CountDownLatch(3);

        System.out.println("Manager is waiting for employees...");

        for(int i=0;i<3;i++){
            int empId=i;
            new Thread(()->{
                try {
                    System.out.println("Employee - "+empId+" started working");
                    Thread.sleep(5000);
                    System.out.println("Employee - "+empId+" finished working");
                }catch(InterruptedException e){
                    Thread.currentThread().interrupt();
                }finally {
                    latch.countDown();
                }
            }).start();
        }

        try {
            latch.await();
            System.out.println("Manager: employee finished working");
            System.out.println("Manager started team meeting");
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }

    }

}
//- Multiple threads running simultaneously.
//- countDown() when each employee finishes.
//- await() making the manager wait.
//- Main thread resuming only when all employees finish.


//1. Employee 1 finishes
//   countDown() → 3 becomes 2

//2. Employee 2 finishes
//   countDown() → 2 becomes 1

//3. Employee 3 finishes
//   countDown() → 1 becomes 0

//4. Manager resumes
//   await() returns and the meeting starts.