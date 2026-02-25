package org.example;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteCounter {

    private int count = 0;

    private final ReadWriteLock readWriteLock = new ReentrantReadWriteLock();

    private final Lock readLock = readWriteLock.readLock();
    private final Lock writeLock = readWriteLock.writeLock();

    public void increment(){
        writeLock.lock();
        try {
            Thread.sleep(100);
            count++;
        } catch (Exception e){
            Thread.currentThread().interrupt();
        } finally {
            writeLock.unlock();
        }
    }

    public int getCount(){
        readLock.lock();
        try {
            return count;
        }finally {
            readLock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {

        ReadWriteCounter readWriteCounter = new ReadWriteCounter();

        Runnable readTask = new Runnable() {
            @Override
            public void run() {
                for(int i = 0 ; i < 10 ; i++){
                    System.out.println(Thread.currentThread().getName() + " read: " + readWriteCounter.getCount());
                }
            }
        };

        Runnable writeTask = new Runnable() {
            @Override
            public void run() {
                for(int i = 0 ; i < 10 ; i++){
                    readWriteCounter.increment();
                    System.out.println(Thread.currentThread().getName() + " incremented count");
                }
            }
        };

        Thread writerThread = new Thread(writeTask, "Writer Thread");
        Thread readerThread1 = new Thread(readTask, "Reader Thread 1");
        Thread readerThread2 = new Thread(readTask, "Reader Thread 2");
        Thread readerThread3 = new Thread(readTask, "Reader Thread 3");
        writerThread.start();
        readerThread1.start();
        readerThread2.start();
        readerThread3.start();


        writerThread.join();
        readerThread1.join();
        readerThread2.join();
        readerThread3.join();

        System.out.println("FInal count " + readWriteCounter.getCount());



    }
}
