package org.example;

import java.util.stream.IntStream;

public class HelloThread extends Thread {

    @Override
    public void run(){
        IntStream.range(0,100)
                .forEach(i -> System.out.println(Thread.currentThread().getName() + "  " + i));
    }
}
