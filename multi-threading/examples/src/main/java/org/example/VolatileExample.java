package org.example;

public class VolatileExample {

    public static void main(String[] args) {
        SharedObject sharedObject = new SharedObject();
        Thread writerThread = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            sharedObject.setFlagTrue();
        });
        Thread readerThread = new Thread(() -> sharedObject.printFlagTrue());

        writerThread.start();
        readerThread.start();
    }
}

class SharedObject {
    private volatile boolean flag = false;

    public void setFlagTrue(){
        System.out.println("Writer made the flag true! ");
        flag =true;
    }

    public void printFlagTrue(){
        while(!flag){
            //do nothing
        }
        System.out.println("Flag is true !");
    }
}
