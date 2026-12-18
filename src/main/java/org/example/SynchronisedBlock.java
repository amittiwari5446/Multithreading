package org.example;

public class SynchronisedBlock {
    private int count=0;
    private final Object lock=new Object();

        public void increment(){
            synchronized (lock){
                count++;
            }

            System.out.println("count: "+ count);
        }

}
