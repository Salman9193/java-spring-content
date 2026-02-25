package org.example;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompletableFutureExample {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        CompletableFuture<String> cf = CompletableFuture.supplyAsync(
                () -> {
                    try{
                        Thread.sleep(1000);
                        System.out.println("Worker working");
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                    return "ok";
                }
        );

        CompletableFuture<String> cf1 = CompletableFuture.supplyAsync(
                () -> {
                    try{
                        Thread.sleep(1000);
                        System.out.println("Worker working");
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                    return "ok";
                }
        );

        CompletableFuture<String> cf2 = CompletableFuture.supplyAsync(
                () -> {
                    try{
                        Thread.sleep(1000);
                        System.out.println("Worker working");
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                    return "ok";
                }
        );
        try{
            System.out.println(cf.getNow("nothin"));
            System.out.println(cf.get());
        }catch (Exception e){
            e.printStackTrace();
        }

        CompletableFuture cfAll = CompletableFuture.allOf(cf1,cf2);
        System.out.println(cfAll.get());
        System.out.println("Main Thread completed");

    }
}
