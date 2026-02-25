package org.example;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockExample {
    private final Lock lock = new ReentrantLock();

    public void outerMethod() throws InterruptedException {
        lock.lock();
//        lock.lockInterruptibly();
        try{
            System.out.println("Outer Method");
            innerMethod();
        }finally {
            lock.unlock();
        }


    }

    public void innerMethod() throws InterruptedException {
        lock.lock();
        try{
            System.out.println("Inner Method");
            Thread.sleep(1000);
        } finally {
            lock.unlock();
//            lock.unlock(); // throws java.lang.IllegalMonitorStateException
        }


    }

    public static void main(String[] args) throws InterruptedException {
        ReentrantLockExample ree = new ReentrantLockExample();
        ree.outerMethod();
    }
}
