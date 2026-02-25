package org.example;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class FairnessLockExample {

    private final Lock unfairLock = new ReentrantLock();
    private final Lock fairLock = new ReentrantLock(true);

    public void accessResource(){
        unfairLock.lock();
        try{
            System.out.println(Thread.currentThread().getName() + " acquired the lock ");
            Thread.sleep(3000);
        } catch (InterruptedException e){
            Thread.currentThread().interrupt();
        } finally {
            System.out.println(Thread.currentThread().getName() + " released the lock " );
            unfairLock.unlock();

        }
    }

    public void accessResourceWithFairLock(){
        fairLock.lock();
        try{
            System.out.println(Thread.currentThread().getName() + " acquired the lock ");
            Thread.sleep(2000);
        } catch (InterruptedException e){
            Thread.currentThread().interrupt();
        } finally {
            System.out.println(Thread.currentThread().getName() + " released the lock " );
            fairLock.unlock();

        }
    }

    public static void main(String[] args) throws InterruptedException {

        FairnessLockExample fairnessLockExample = new FairnessLockExample();

        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                fairnessLockExample.accessResource();
            }
        };

        Thread t1 = new Thread(runnable, "T1");
        Thread t2 = new Thread(runnable, "T2");
        Thread t3 = new Thread(runnable, "T3");
        Thread t4 = new Thread(runnable, "T4");
        t1.start();
        t2.start();
        t3.start();
        t4.start();

        Runnable runnableFair = new Runnable() {
            @Override
            public void run() {
                fairnessLockExample.accessResourceWithFairLock();
            }
        };
        Thread.sleep(10000);
        Thread tf1 = new Thread(runnableFair, "FT1");
        Thread tf2 = new Thread(runnableFair, "FT2");
        Thread tf3 = new Thread(runnableFair, "FT3");
        Thread tf4 = new Thread(runnableFair, "FT4");
        tf1.start();
        tf2.start();
        tf3.start();
        tf4.start();

    }
}
