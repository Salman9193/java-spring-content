# 🧵 Understanding Threads in Java

Multithreading in Java allows concurrent execution of two or more threads for maximum CPU utilization.

---

# 1️⃣ Two Ways to Create Threads in Java

Java provides **two primary ways** to create a thread:

* **Extending the `Thread` class**
* **Implementing the `Runnable` interface**

---

## ✅ Method 1: Extending the `Thread` Class

When you extend the `Thread` class, you override its `run()` method.

```java
package org.example;

import java.util.stream.IntStream;

public class HelloThread extends Thread {

    @Override
    public void run(){
        IntStream.range(0,100)
                .forEach(i -> System.out.println(Thread.currentThread().getName() + "  " + i));
    }
}
```

To execute the thread:

```java
HelloThread helloThread = new HelloThread();
helloThread.start();   // start() creates a new thread and calls run()
```

---

## ✅ Method 2: Implementing the `Runnable` Interface

Instead of extending `Thread`, implement `Runnable` and pass it to a `Thread` object.

```java
package org.example;

import java.util.stream.IntStream;

public class HelloRunnableImpl implements Runnable {

    @Override
    public void run() {
        IntStream.range(0,100)
                .forEach(i -> System.out.println(Thread.currentThread().getName() + "  " + i));
    }
}
```

To execute:

```java
Thread helloRunnableThread = new Thread(new HelloRunnableImpl());
helloRunnableThread.start();
```

---

## 🧠 Complete Example

```java
package org.example;

public class ThreadExample {
    public static void main(String[] args) {

        HelloThread helloThread = new HelloThread();
        helloThread.start();

        Thread helloRunnableThread = new Thread(new HelloRunnableImpl());
        helloRunnableThread.start();
    }
}
```

---

# 2️⃣ Thread Life Cycle in Java

A thread goes through different states during its lifetime.

## 🔄 Thread States

* **NEW** – Thread is created but not started.
* **RUNNABLE** – Thread is ready to run.
* **BLOCKED** – Waiting for a monitor lock.
* **WAITING** – Waiting indefinitely for another thread.
* **TIMED_WAITING** – Waiting for a specified time.
* **TERMINATED** – Execution completed.

        +------------------+
        |       NEW        |
        | Thread created   |
        +------------------+
                  |
                  | start()
                  v
        +------------------+
        |     RUNNABLE     |
        | Ready to run     |
        +------------------+
                  |
                  | CPU picks thread
                  v
        +------------------+
        |     RUNNING      |
        | Executing run()  |
        +------------------+
            |         | 
            |         |
            |         | sleep(), wait(), join()
            |         v
            |   +------------------+
            |   | TIMED_WAITING /  |
            |   |     WAITING      |
            |   +------------------+
            |         |
            |         | notify(), timeout
            |         v
            |   +------------------+
            |   |    RUNNABLE      |
            |   +------------------+
            |
            | synchronized lock not available
            v
        +------------------+
        |     BLOCKED     |
        | Waiting for lock|
        +------------------+
                  |
                  | lock acquired
                  v
             RUNNABLE
                  
                  |
                  | run() completes
                  v
        +------------------+
        |   TERMINATED     |
        | Execution done   |
        +------------------+
---

## 🧪 Thread Life Cycle Example

```java
package org.example;

import java.util.Arrays;

public class ThreadLifecycle extends Thread {

    @Override
    public void run(){
        System.out.println("Running : " + Thread.currentThread().getName());
        try{
            Thread.sleep(2000);
        } catch (InterruptedException e){
            System.out.println(e);
        } finally {
            System.out.println("Completed execution");
        }
    }

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Life Cycle state of threads");
        Arrays.stream(Thread.State.values()).forEach(System.out::println);
        System.out.println("=======================================");

        ThreadLifecycle t = new ThreadLifecycle();
        System.out.println(t.getState()); // NEW

        t.start();
        System.out.println(t.getState()); // RUNNABLE

        Thread.sleep(100);
        System.out.println(t.getState()); // TIMED_WAITING

        t.join();
        System.out.println(t.getState()); // TERMINATED
    }
}
```

---

# 3️⃣ Thread vs Runnable

## ❗ Why Prefer `Runnable`?

If:

```java
class A extends Thread {}
class B extends A {}
```

Now `B` **cannot extend another class** because Java does not support multiple inheritance.

But if you:

```java
class A implements Runnable {}
```

Then:

```java
class B extends SomeOtherClass implements Runnable {}
```

✔ You maintain flexibility
✔ Better design (composition over inheritance)
✔ Recommended approach in modern Java

---

# 4️⃣ Important Thread Methods

| Method          | Description                             |
| --------------- | --------------------------------------- |
| `start()`       | Starts a new thread                     |
| `run()`         | Contains thread logic                   |
| `sleep(ms)`     | Pauses thread for given time            |
| `join()`        | Waits for thread to finish              |
| `setPriority()` | Sets thread priority                    |
| `interrupt()`   | Interrupts thread                       |
| `yield()`       | Hints scheduler to pause current thread |
| `setDaemon()`   | Marks thread as daemon                  |

---

# 5️⃣ Mastering Thread Features

## 🔹 Setting Thread Name

```java
thread.setName("Worker-1");
```

## 🔹 Setting Priority

```java
thread.setPriority(Thread.MAX_PRIORITY);
```

* `Thread.MAX_PRIORITY` (10)
* `Thread.NORM_PRIORITY` (5)
* `Thread.MIN_PRIORITY` (1)

## 🔹 Daemon Thread

Daemon threads run in the background.
JVM exits when all **non-daemon** threads finish.

---

## 🧪 Example: Thread Mastery

```java
package org.example;

import java.util.stream.IntStream;

public class ThreadMastery extends Thread {

    @Override
    public void run(){
        System.out.println("Running Thread - " + Thread.currentThread().getName());
        try {
            IntStream.range(0,100)
                    .forEach(System.out::println);
            Thread.sleep(2000);
        } catch (InterruptedException e){
            System.out.println("Interrupted exception : " +  e);
        }
    }

    public static void main(String[] args){

        ThreadMastery t1 = new ThreadMastery();
        t1.setName("Primary-Thread");
        t1.start();

        ThreadMastery h = new ThreadMastery();
        ThreadMastery m = new ThreadMastery();
        ThreadMastery l = new ThreadMastery();

        h.setPriority(Thread.MAX_PRIORITY);
        m.setPriority(Thread.NORM_PRIORITY);
        l.setPriority(Thread.MIN_PRIORITY);

        h.start();
        m.start();
        l.start();

        t1.interrupt();

        Thread daemon = new Thread(() -> {
            while(true){
                System.out.println("Daemon thread is running...");
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        daemon.setDaemon(true);
        daemon.start();
    }
}
```

---

# 🧩 Key Takeaways

* Prefer **Runnable** over extending Thread.
* Always use `start()` to create a new thread.
* Understand thread states for debugging.
* Use `join()` for synchronization.
* Use daemon threads for background tasks.
* Handle `InterruptedException` properly.

---