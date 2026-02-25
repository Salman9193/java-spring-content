package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ExecutorServiceExample {

    public static void main(String[] args) throws InterruptedException {
        long startTime = System.currentTimeMillis();
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        for(int i = 1 ; i < 10; i++){
            final int finali = i;
            executorService.submit(() -> {
                long result = factorial(finali);
                System.out.println(result);
            });

        }
        executorService.shutdown();
        while(!executorService.awaitTermination(3000, TimeUnit.MILLISECONDS)){
            System.out.println("awaiting termination ");
        }

        System.out.println("Total Time Taken : " + (System.currentTimeMillis() - startTime));

        executorService = Executors.newSingleThreadExecutor();

        for(int i = 1 ; i < 10; i++){
            final int finali = i;
            executorService.submit(() -> {
                long result = factorial(finali);
                System.out.println(result);
            });

        }
        executorService.shutdown();
        while(!executorService.awaitTermination(3000, TimeUnit.MILLISECONDS)){
            System.out.println("awaiting termination ");
        }

        System.out.println("Total Time Taken : " + (System.currentTimeMillis() - startTime));
    }

    private static long factorial(int n){
        try{
            Thread.sleep(1000);
        } catch (InterruptedException e){
            throw new RuntimeException();
        }
        long result = 1;
        for(int i = 1 ; i<=n ;i++){
            result *=i;
        }
        return result;
    }
}
