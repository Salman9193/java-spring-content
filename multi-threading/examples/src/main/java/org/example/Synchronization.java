package org.example;

import java.time.Instant;

interface ICounter {
    void increment();
    int getCount();
}
class Counter implements ICounter{

    private int count = 0;

    public void increment(){
        count++;
    }

    public int getCount(){
        return count;
    }
}

class SynchronizedCounter implements ICounter{
    private int count = 0;

    public synchronized void  increment(){
        count++;
    }

    public int getCount(){
        return count;
    }
}

class SynchronizedBlockCounter implements ICounter{
    private int count = 0;

    public void  increment(){
        synchronized (this){
            count++;
        }
    }

    public int getCount(){
        return count;
    }
}


class CounterThread extends Thread {

    private ICounter counter;

    CounterThread(ICounter counter){
        this.counter = counter;
    }

    @Override
    public void run() {
        for(int i = 0 ; i < 100000; i++){
            counter.increment();
//            Thread.yield();
        }
    }
}
public class Synchronization {

    public static void main(String args[])  {

        ICounter counter = new Counter();
        Thread t1 = new CounterThread(counter);
        Thread t2 = new CounterThread(counter);
        Thread t3 = new CounterThread(counter);
        Thread t4 = new CounterThread(counter);
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        try{
            Instant start = Instant.now();
            t1.join();
            t2.join();
            t3.join();
            t4.join();
            Instant end = Instant.now();
            System.out.println("time taken : " + (end.toEpochMilli()- start.toEpochMilli()));
        }catch (InterruptedException e){

        }
        System.out.println(counter.getCount());
        ICounter scounter = new SynchronizedCounter();
        Thread st1 = new CounterThread(scounter);
        Thread st2 = new CounterThread(scounter);
        Thread st3 = new CounterThread(scounter);
        Thread st4 = new CounterThread(scounter);
        st1.start();
        st2.start();
        st3.start();
        st4.start();
        try{
            Instant start = Instant.now();
            st1.join();
            st2.join();
            st3.join();
            st4.join();
            Instant end = Instant.now();
            System.out.println("time taken with synchronization : " + (end.toEpochMilli()- start.toEpochMilli()));
        }catch (InterruptedException e){

        }
        System.out.println("Count after synchronized method : " + scounter.getCount());


        ICounter sbcounter = new SynchronizedBlockCounter();
        Thread sbt1 = new CounterThread(sbcounter);
        Thread sbt2 = new CounterThread(sbcounter);
        Thread sbt3 = new CounterThread(sbcounter);
        Thread sbt4 = new CounterThread(sbcounter);
        sbt1.start();
        sbt2.start();
        sbt3.start();
        sbt4.start();
        try{
            Instant start = Instant.now();
            sbt1.join();
            sbt2.join();
            sbt3.join();
            sbt4.join();
            Instant end = Instant.now();
            System.out.println("time taken with synchronization block : " + (end.toEpochMilli()- start.toEpochMilli()));
        }catch (InterruptedException e){

        }
        System.out.println("Count after synchronized block : " + scounter.getCount());

    }
}




