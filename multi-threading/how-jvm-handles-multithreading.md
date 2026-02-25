# ☕ Java Multithreading – Introduction

## 🔹 What is Multithreading in Java?

In Java, **multithreading** is the concurrent execution of two or more threads to maximize CPU utilization.

Java provides built-in support for multithreading through the **`java.lang` package**, making it easy to implement concurrent execution.

> Every Java program has at least one thread — the **main thread**.

---

## 🖥️ Multithreading in Single-Core Environment

In a **single-core CPU**, true parallelism is not possible.

* Only one thread executes at a time
* JVM + Operating System manage thread scheduling
* Threads share the single core
* **Time slicing** is used to switch between threads

This creates the **illusion of concurrency**.

---

![Image](https://cpu.land/images/linux-scheduler-target-latency.png)

![Image](https://miro.medium.com/1%2AfgXNHhrL7Fj-4ErVdLNusQ.png)

![Image](https://miro.medium.com/1%2AKTviAGwWbJSYwQo3Pl7KqA.png)

![Image](https://miro.medium.com/1%2ARdwj5rk6xICK7JxrhTvlPQ.png)

---

### 🔁 How It Works

1. Thread A runs for a small time slice
2. Context switch happens
3. Thread B runs
4. Context switch happens
5. Thread C runs
6. Repeat...

To the user, everything appears to run simultaneously.

---

## 🖥️🖥️ Multithreading in Multi-Core Environment

In a **multi-core CPU**, Java can take full advantage of available cores.

* Multiple threads can execute truly in parallel
* JVM relies on the OS scheduler
* Threads can be distributed across different cores

This enables **true parallel execution**.

### 🔹 Important

Even in multi-core systems:

* If threads > cores → time slicing still happens
* OS decides which thread runs on which core

---

# 🧵 Thread

A **Thread** is:

> The smallest unit of execution within a process.

It is also called a **lightweight process**.

### Characteristics:

* Shares memory with other threads in the same process
* Faster to create than processes
* Managed by JVM + OS

---

## 📦 Java Thread Support

Java supports multithreading through:

* `java.lang.Thread` class
* `java.lang.Runnable` interface

Every Java application automatically starts with **one thread**.

---

# 🚀 The Main Thread

When a Java program starts:

1. JVM starts a new **process**
2. Inside that process, JVM creates the **main thread**
3. The main thread executes the `main()` method

---

## ✅ Example

```java
package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World!!!");
        System.out.println(Thread.currentThread().getName());
    }
}
```

### 🔎 Output

```
Hello World!!!
main
```

---

## 🧠 Explanation

* `Thread.currentThread()` → returns reference to the currently executing thread
* `getName()` → returns the thread name
* Default main thread name is **"main"**

---

## 📌 Important Observation

When program finishes, you may see:

```
Process finished with exit code 0
```

This means:

* JVM started a **Java process**
* That process created the **main thread**
* After execution completed successfully → exit code `0` is returned
* JVM terminates the process

---

# 🧩 Execution Flow Summary

```
OS → Starts Java Process
        ↓
JVM initializes
        ↓
JVM creates Main Thread
        ↓
Main thread executes main()
        ↓
Program ends → Process exits
```

---

# 🎯 Quick Revision Points

✔ Every Java program has at least one thread (main thread)

✔ Threads are lightweight processes

✔ In single-core → concurrency via time slicing

✔ In multi-core → true parallelism possible

✔ JVM + OS work together to manage threads

---