package org.example.synchronizationProblems.raceConditionConcept;

public class RaceConditionSynchronisedDemo {
    static int count=0;
    static int counter=10000;
    static final Object lock=new Object();

    public static void main(String[] args) throws InterruptedException{

        Runnable task = () -> {
            for (int i = 0; i < counter; i++){
                synchronized (lock){
                    count++;
                }
            }
        };

        Thread A = new Thread(task);
        Thread B = new Thread(task);

        A.start();
        B.start();

        A.join();
        B.join();

        System.out.println("Actual count: "+count);
        System.out.println("Expected count: "+(2*counter));

    }
}
//it is slowest and uses monitor lock mechanism.
