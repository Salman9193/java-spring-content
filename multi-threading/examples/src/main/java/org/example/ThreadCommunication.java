package org.example;

class SharedResource {
    private int data;
    private boolean hasData;

    public synchronized void produce(int value){
        while(hasData){
            try{
                wait();
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }

        }
        data = value;
        hasData = true;
        System.out.println("Produced : " + value);
        notify();
    }

    public synchronized int consume(){
        while(!hasData){
            try {
                wait();
            } catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }


        }
        System.out.println("Consumed : " + data);
        hasData = false;
        notify();
        return data;

    }
}

class Producer implements Runnable {

    private SharedResource sharedResource;

    public Producer(SharedResource sharedResource){
        this.sharedResource = sharedResource;
    }

    @Override
    public void run() {

        for(int i = 0 ; i  < 10 ; i++){
            this.sharedResource.produce(i);
        }

    }
}

class Consumer implements Runnable {

    private SharedResource sharedResource;

    public Consumer(SharedResource sharedResource){
        this.sharedResource = sharedResource;
    }

    @Override
    public void run() {

        for(int i = 0 ; i  < 10 ; i++){
            int value = this.sharedResource.consume();
        }

    }
}
public class ThreadCommunication {
    public static void main(String[] args) {
        SharedResource sharedResource = new SharedResource();
        Thread producerThread = new Thread(new Producer(sharedResource));
        Thread consumerThread = new Thread(new Consumer(sharedResource));

        producerThread.start();
        consumerThread.start();
    }
}
