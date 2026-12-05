package org.example.basics;

//to print numbers from 1 to 10 but their order is not guaranteed
public class ConcurrentNumbers {
    public static void main(String[] args){
        int threadCount=3;
        int num=10;

        Thread[] threads=new Thread[threadCount];

        for(int i=0;i<threadCount;i++){
            final int id=i;
            threads[id]=new Thread(()->{
                // Each thread prints numbers in its own stride:
                // thread 0 → 1, 4, 7, 10 ; thread 1 → 2, 5, 8 ; thread 2 → 3, 6, 9
                try {
                    for(int n=id+1;n<=num;n+=threadCount){
                        System.out.println("T"+id+" -> "+n);
                        Thread.sleep(2000);
                    }
                }catch(InterruptedException e){
                    Thread.currentThread().interrupt();
                }
            });
        }

        for(Thread th: threads) th.start();
        try {
            for (Thread th: threads) th.join();
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }


        System.out.println("All done");
    }

}
