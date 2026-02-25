package org.example;

import java.util.stream.IntStream;

public class ThreadMastery extends Thread{

    @Override
    public void run(){
        System.out.println("Running Thread - " + Thread.currentThread().getName());
        try {
            IntStream.range(0,100)
                    .forEach(System.out::println);
            Thread.sleep(2000);
        } catch (InterruptedException e){
            System.out.println("Interrupted exception : " +  e);

        }
    }

    public static void main(String[] args){
        ThreadMastery t1 = new ThreadMastery();
        t1.start();
        ThreadMastery h = new ThreadMastery();
        ThreadMastery m = new ThreadMastery();
        ThreadMastery l = new ThreadMastery();
        Thread daemon = new Thread(() -> {while(true){ System.out.println("Thread is running");
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }});
        daemon.setDaemon(true);
        h.setPriority(MAX_PRIORITY);
        m.setPriority(NORM_PRIORITY);
        l.setPriority(MIN_PRIORITY);
        h.start();
        m.start();
        l.start();
        t1.interrupt();
        daemon.start();


    }
}
