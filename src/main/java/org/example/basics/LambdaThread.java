package org.example.basics;

//creating thread using lambda expression
public class LambdaThread {
    public static void main(String[] args){
        Thread th1=new Thread(()->{
            System.out.println("Thread created using lambda expression: "+Thread.currentThread().getName());
        });

        th1.start();
    }
}
