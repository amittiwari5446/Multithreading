package org.example.BlockingQueue;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class BlockingQueueDemo {
    //Thread-safe queue
    private static final BlockingQueue<String> queue=new LinkedBlockingQueue<>(10);

    public static void main(String[] args){

        //producer - receive request or events
        Thread producer = new Thread(()-> {
            for (int i = 1; i <= 20; i++) {
                String event="Event - "+i;

                try {
                    //waits if queue is full
                    queue.put(event);
                    System.out.println("Added: "+event);
                }catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                }
            }
        });

        //consumer - processes event
        Thread consumer = new Thread(()-> {
            while (true) {
                try{
                    //wait if queue is empty
                    String event=queue.take();
                    System.out.println("Processing: "+event);

                    //simulate processing time
                    Thread.sleep(1000);
                }catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        });

        producer.start();
        consumer.start();
    }
}
