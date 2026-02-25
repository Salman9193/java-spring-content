package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CountdownLatchExample {

    public static void main(String[] args) {
        try (ExecutorService executorService = Executors.newFixedThreadPool(3)) {
            Future<String> future1 = executorService.submit(new DependentService());
            Future<String> future2 = executorService.submit(new DependentService());
            Future<String> future3 = executorService.submit(new DependentService());
            future1.get();
            future2.get();
            future3.get();
             executorService.shutdown();
            System.out.println("All dependent services finished successfully, Starting main service ... ");

            // In case more services , we would have to more futures and get ...
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        int numberOfServices = 3;
        try(ExecutorService executorService = Executors.newFixedThreadPool(numberOfServices)){
            CountDownLatch latch = new CountDownLatch(numberOfServices);
            List<Future<String>> futures = IntStream.range(0,numberOfServices)
                    .mapToObj(i -> executorService.submit(new DependentService(latch)))
                    .toList();
            latch.await();
            System.out.println(futures.stream().map(f -> {
                try {
                    return f.get();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } catch (ExecutionException e) {
                    throw new RuntimeException(e);
                }
            }).toList());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }
}

class DependentService implements Callable<String> {

    private final CountDownLatch countDownLatch;

    DependentService(){
        this.countDownLatch = null;
    }

    DependentService(CountDownLatch countDownLatch){
        this.countDownLatch = countDownLatch;
    }

    @Override
    public String call()  {
        try{
            Thread.sleep(10000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }finally {
            if(countDownLatch != null){
                countDownLatch.countDown();
            }
        }



        return "success";
    }
}
