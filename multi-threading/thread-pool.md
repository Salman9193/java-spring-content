
---

# 🧵 Thread Pool in Java

## 🧠 What is a Thread Pool?

A **Thread Pool** is:

> A collection of pre-initialized worker threads that are reused to execute tasks.

Instead of creating a new thread for every task:

```text
Task → Assign to existing thread → Execute → Reuse thread
```

---

# 🚨 Problem Without Thread Pool

If you create threads like this:

```java
new Thread(task).start();
```

For every request:

❌ Thread creation is expensive
❌ High memory usage
❌ Too many threads → CPU context switching
❌ Risk of OutOfMemoryError
❌ No control over concurrency

---

# 🎯 Why Do We Need Thread Pool?

## 1️⃣ Resource Management

Threads are expensive because they consume:

* Stack memory
* Native OS resources
* CPU scheduling overhead

Thread pool:

```text
Limits number of active threads
```

Prevents resource exhaustion.

---

## 2️⃣ Better Response Time

Thread creation takes time.

With thread pool:

```text
Threads are already created
→ Tasks start immediately
```

Improves latency.

---

## 3️⃣ Control Over Thread Count

You can define:

* Fixed number of threads
* Dynamic threads
* Max thread limit
* Queue size

This prevents:

```text
Thread explosion
```

---

# 🏗 Thread Pool in Java

Java provides thread pool via:

```text
java.util.concurrent
```

Main interface:

```text
ExecutorService
```

---

# 🔥 Creating Thread Pools

## ✅ 1. Fixed Thread Pool

```java
ExecutorService executor = Executors.newFixedThreadPool(4);
```

* Fixed number of threads
* Good for CPU-bound tasks

---

## ✅ 2. Cached Thread Pool

```java
ExecutorService executor = Executors.newCachedThreadPool();
```

* Creates threads as needed
* Reuses idle threads
* Risky if tasks spike

---

## ✅ 3. Single Thread Executor

```java
ExecutorService executor = Executors.newSingleThreadExecutor();
```

* Only one worker thread
* Sequential execution

---

## ✅ 4. Scheduled Thread Pool

```java
ScheduledExecutorService scheduler =
    Executors.newScheduledThreadPool(2);
```

* Used for delayed & periodic tasks

---

# 📦 Example

```java
ExecutorService executor = Executors.newFixedThreadPool(3);

for(int i = 0; i < 10; i++) {
    int taskId = i;
    executor.submit(() -> {
        System.out.println("Executing task " + taskId +
                           " by " + Thread.currentThread().getName());
    });
}

executor.shutdown();
```

---

# 🔄 How Thread Pool Works Internally

ThreadPoolExecutor has:

* Core pool size
* Maximum pool size
* Work queue
* Rejection policy

Flow:

```text
Task submitted
    ↓
If thread available → execute
Else → queue task
If queue full → create new thread (if allowed)
If max reached → reject task
```

---

# 🧠 ThreadPoolExecutor Deep View

Constructor:

```java
new ThreadPoolExecutor(
    corePoolSize,
    maximumPoolSize,
    keepAliveTime,
    unit,
    workQueue
);
```

---

# 📊 Key Components

| Component        | Meaning                    |
| ---------------- | -------------------------- |
| Core Pool Size   | Minimum threads kept alive |
| Max Pool Size    | Maximum allowed threads    |
| Work Queue       | Stores waiting tasks       |
| Keep Alive Time  | Idle thread timeout        |
| Rejection Policy | What happens when full     |

---

# 🚨 Rejection Policies

If queue full & max threads reached:

| Policy              | Behavior             |
| ------------------- | -------------------- |
| AbortPolicy         | Throws exception     |
| CallerRunsPolicy    | Caller executes task |
| DiscardPolicy       | Silently drops task  |
| DiscardOldestPolicy | Drops oldest task    |

---

# 🏢 High-Level System Design Insight

In systems like Netflix/Amazon:

Thread pools:

* Prevent thread explosion
* Provide backpressure
* Improve stability
* Control concurrency

For example:

```text
Web server → Fixed thread pool of 200 threads
If 1000 requests come → 200 execute, rest queued
```

System remains stable instead of crashing.

---

# 🧠 CPU-bound vs IO-bound

### CPU-Bound Tasks

Use:

```text
Threads ≈ Number of CPU cores
```

Because too many threads cause context switching.

---

### IO-Bound Tasks

Can use more threads because:

```text
Threads spend time waiting on I/O
```

---

# 🚀 Best Practices

✔ Always shutdown executor
✔ Avoid unbounded queues
✔ Prefer ThreadPoolExecutor over Executors factory in production
✔ Monitor queue size and active threads
✔ Use meaningful thread names

---

# 🔍 Thread Pool vs Creating Threads Manually

| Manual Threads | Thread Pool            |
| -------------- | ---------------------- |
| Expensive      | Reusable               |
| No control     | Controlled concurrency |
| Risky          | Stable                 |
| Hard to manage | Managed lifecycle      |

---

# 🎯 Interview-Ready Answers

### What is Thread Pool?

> A collection of pre-initialized reusable threads used to execute tasks efficiently.

---

### Why use Thread Pool?

1. Resource management
2. Faster response time
3. Control over concurrency

---

### What happens if too many threads are created?

> Context switching overhead, memory pressure, performance degradation, possible system crash.

---

# 🏁 Final Takeaway

✔ Threads are expensive
✔ Reuse threads
✔ Control concurrency
✔ Use ExecutorService
✔ Design for stability
