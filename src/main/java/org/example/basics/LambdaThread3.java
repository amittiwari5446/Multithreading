package org.example.basics;

public class LambdaThread3 {
    public static void main(String[] args){
        Thread evenThread=new Thread(()->{
            for(int i=2;i<=10;i+=2){
                System.out.println(Thread.currentThread().getName()+" - "+i);
            }
        });
        Thread oddThread=new Thread(()->{
            for(int i=1;i<=10;i+=2){
                System.out.println(Thread.currentThread().getName()+" - "+i);
            }
        });

        oddThread.start();
        evenThread.start();
    }
}
