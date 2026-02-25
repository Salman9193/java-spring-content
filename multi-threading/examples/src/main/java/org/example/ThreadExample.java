package org.example;

public class ThreadExample {
    public static void main(String[] args1) {

        HelloThread helloThread = new HelloThread();
        helloThread.start();

        Thread helloRunnableThread = new Thread(new HelloRunnableImpl());
        helloRunnableThread.start();

    }
}
