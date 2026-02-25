package org.example;


import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

interface IBank {
    void withdraw(int amount);
    int getBalance();
}

class Bank implements IBank {

    private int balance;

    Bank(int balance){
        this.balance = balance;
    }

    @Override
    public synchronized void withdraw(int amount) {
        System.out.println(Thread.currentThread().getName() + " attempting to withdraw " + amount );
        if(balance >= amount){
            System.out.println(Thread.currentThread().getName() + " proceeding to withdraw " + amount );
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e){

            }

            balance -= amount;
            System.out.println(Thread.currentThread().getName() + " withdraws " + amount );
        } else {
            System.out.println(Thread.currentThread().getName() + " cannot withdraw " + amount );
        }

    }

    @Override
    public int getBalance() {
        return this.balance;
    }
}

class BankWithLocks implements IBank {


    private int balance;

    private final Lock lock = new ReentrantLock();

    BankWithLocks(int balance){
        this.balance = balance;
    }

    @Override
    public void withdraw(int amount) {
        System.out.println(Thread.currentThread().getName() + " attempting to withdraw " + amount);
        try {
            if(lock.tryLock(1000, TimeUnit.MILLISECONDS)){
                if (balance >= amount) {
                    System.out.println(Thread.currentThread().getName() + " proceeding to withdraw " + amount);
                    try {
                        Thread.sleep(10000);
                        balance -= amount;
                        System.out.println(Thread.currentThread().getName() + " withdraws " + amount);
                    } catch (Exception e) {
                        Thread.currentThread().interrupt();
                    }finally {
                        lock.unlock();
                    }

                } else {
                    System.out.println(Thread.currentThread().getName() + " cannot withdraw " + amount);
                }
            } else {
                System.out.println(Thread.currentThread().getName() + " was Unable to obtain lock");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        if(Thread.currentThread().isInterrupted()){
            System.out.println("Interrupted due to some exception");
        }

    }

    @Override
    public int getBalance() {
        return this.balance;
    }


}

public class Locks {

    public static void main(String[] args) {
        IBank bank = new Bank(100);
        Runnable task = new Runnable() {
            @Override
            public void run() {
                bank.withdraw(50);
            }
        };
        Thread t1 = new Thread(task,"Thread 1");
        Thread t2 = new Thread(task,"Thread 2");
        t1.start();
        t2.start();



        IBank bankWithLocksk = new BankWithLocks(100);
        Runnable taskWithLocks = new Runnable() {
            @Override
            public void run() {
                bankWithLocksk.withdraw(50);
            }
        };
        Thread t3 = new Thread(taskWithLocks,"Thread lock 1");
        Thread t4 = new Thread(taskWithLocks,"Thread lock 2");
        t3.start();
        t4.start();



    }
}
