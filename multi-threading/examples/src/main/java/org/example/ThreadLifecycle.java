package org.example;

import java.util.Arrays;

public class ThreadLifecycle extends Thread{

    @Override
    public void run(){
        System.out.println("Running : " + Thread.currentThread().getName());
        try{
            Thread.sleep(2000);
        }catch (InterruptedException e){
            System.out.println(e);
        }finally {
            System.out.println("Completed execution");
        }
    }

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Life Cycle state of threads");
        Arrays.stream(Thread.State.values()).forEach(System.out::println);
        System.out.println("=======================================");
        ThreadLifecycle t = new ThreadLifecycle();
        System.out.println(t.getState());

        t.start();
        System.out.println(t.getState());
        Thread.sleep(100);
        System.out.println(t.getState());
        t.join();
        System.out.println(t.getState());

    }
}
