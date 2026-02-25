package org.example;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;

public class CyclicBarrierExample {

    public static void main(String[] args) {
        int numberOfSytems = 4;
        CyclicBarrier cyclicBarrier = new CyclicBarrier(numberOfSytems, () -> {
            System.out.println("Completed initialization of the required servers");
        });

        Thread webServerThread = new Thread(new SubSystem("Web Server", 3000,cyclicBarrier));
        Thread cacheServerThread = new Thread(new SubSystem("Cache Server", 6000,cyclicBarrier));
        Thread databaseServerThread = new Thread(new SubSystem("DB Server", 2000,cyclicBarrier));
        Thread messageServerThread = new Thread(new SubSystem("Message Server", 4000,cyclicBarrier));
        webServerThread.start();
        cacheServerThread.start();
        databaseServerThread.start();
        messageServerThread.start();
        System.out.println("Main completed");

    }
}

class SubSystem implements Runnable {

    private String name;

    private int initializationTime;

    private CyclicBarrier cyclicBarrier;

    SubSystem(String name, int initializationTime, CyclicBarrier cyclicBarrier){
        this.name = name;
        this.initializationTime = initializationTime;
        this.cyclicBarrier = cyclicBarrier;
    }


    @Override
    public void run() {
        System.out.println(this.name + " initialization started ");
        try {
            Thread.sleep(initializationTime);
            System.out.println(this.name + " initialization completed ");
            cyclicBarrier.await();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (BrokenBarrierException e) {
            throw new RuntimeException(e);
        }

    }
}