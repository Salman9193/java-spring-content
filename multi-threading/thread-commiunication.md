# 🧵 Thread Communication & Thread Safety in Java

You can save it as:

```
Thread-Communication-and-Thread-Safety.md
```

---

# 🧵 Thread Communication in Java

## 🧠 What is Thread Communication?

Thread communication allows multiple threads to:

* Coordinate their execution
* Share resources safely
* Avoid busy waiting
* Avoid unnecessary CPU usage

Without proper communication:

* Threads may continuously check conditions (busy waiting)
* CPU resources are wasted
* Risk of race conditions and deadlocks increases

---

# 🚨 Problem Without Thread Communication

Consider Producer–Consumer without `wait()` / `notify()`.

❌ Consumer keeps checking if data is available
❌ Producer keeps checking if buffer is free
❌ Both waste CPU cycles

Example of bad design (busy waiting):

```java
while(!hasData) {
    // keep checking (waste CPU)
}
```

This is called **busy waiting** or **spinning**.

---

# 🧩 Java Thread Communication Methods

All defined in `java.lang.Object`.

| Method        | Purpose                         |
| ------------- | ------------------------------- |
| `wait()`      | Releases lock & suspends thread |
| `notify()`    | Wakes one waiting thread        |
| `notifyAll()` | Wakes all waiting threads       |

---

# 🔍 How `wait()` Works

When a thread calls:

```java
wait();
```

It:

1. Must hold the object's monitor
2. Releases the monitor
3. Moves to WAITING state
4. Sleeps until notified
5. Re-acquires monitor before continuing

---

# 🔔 How `notify()` Works

```java
notify();
```

* Wakes one waiting thread
* That thread competes to re-acquire the monitor
* Does NOT release the lock immediately

---

# 📢 How `notifyAll()` Works

```java
notifyAll();
```

* Wakes all waiting threads
* They compete for lock
* Useful when multiple conditions exist

---

# 🏗 Producer-Consumer Example (Your Code)

## 📦 Shared Resource

```java
class SharedResource {
    private int data;
    private boolean hasData;
```

---

## 🏭 Producer Logic

```java
public synchronized void produce(int value){
    while(hasData){
        wait();
    }

    data = value;
    hasData = true;
    notify();
}
```

### Why `while` instead of `if`?

Because of:

* Spurious wakeups
* Multiple producers/consumers
* Rechecking condition is mandatory

Golden rule:

> Always use `while(condition)` with wait()

---

## 🛒 Consumer Logic

```java
public synchronized int consume(){
    while(!hasData){
        wait();
    }

    hasData = false;
    notify();
    return data;
}
```

---

# 🔄 Execution Flow

1. Producer produces
2. Sets `hasData = true`
3. Calls `notify()`
4. Consumer wakes up
5. Consumes data
6. Sets `hasData = false`
7. Calls `notify()`
8. Cycle repeats

---

# 🎯 What Problem Did We Solve?

Without `wait()`:

```text
Consumer keeps looping → 100% CPU usage
```

With `wait()`:

```text
Consumer sleeps efficiently → 0% CPU waste
```

This is **cooperative thread coordination**.

---

# ⚠ Important Rules

### 1️⃣ Must call inside synchronized block

```java
synchronized(this){
    wait();
}
```

Otherwise:

```
IllegalMonitorStateException
```

---

### 2️⃣ Always use `while`, never `if`

Correct:

```java
while(!condition){
    wait();
}
```

---

### 3️⃣ Prefer notifyAll in complex systems

If multiple waiting threads:

```java
notifyAll();
```

Avoid missed notifications.

---

# 📊 Thread States During Communication

| State         | Meaning             |
| ------------- | ------------------- |
| RUNNABLE      | Executing           |
| BLOCKED       | Waiting for monitor |
| WAITING       | Inside wait()       |
| TIMED_WAITING | wait(timeout)       |

---

# 🧠 Thread Safety

## What is Thread Safety?

A class is **thread-safe** if:

> It behaves correctly when accessed by multiple threads without external synchronization.

Meaning:

* No race conditions
* No inconsistent state
* No corrupted data

---

# 🧩 What Makes a Collection Thread-Safe?

A collection is thread-safe when:

* All its public methods are synchronized
* Or it uses internal concurrency control

---

# 📦 Examples of Thread-Safe Collections

### 1️⃣ Legacy Synchronized Collections

* `Vector`
* `Hashtable`

All methods synchronized → slower.

---

### 2️⃣ Synchronized Wrappers

```java
Collections.synchronizedList(new ArrayList<>());
```

Adds synchronization wrapper.

---

### 3️⃣ Concurrent Collections (Preferred)

From:

```
java.util.concurrent
```

Examples:

* `ConcurrentHashMap`
* `CopyOnWriteArrayList`
* `BlockingQueue`

They use:

* Fine-grained locking
* Lock striping
* CAS operations
* Lock-free algorithms

Much more scalable.

---

# 🚀 Why Concurrent Collections Are Better

Instead of:

```text
One big lock for entire collection
```

They use:

```text
Multiple smaller locks
```

So multiple threads can operate simultaneously.

---

# 🏢 High-Level System Design Insight

In large systems (like Netflix/Amazon style):

❌ Avoid manual wait/notify
✅ Prefer:

* `BlockingQueue`
* `ExecutorService`
* `Semaphore`
* `CountDownLatch`
* `CompletableFuture`

Manual wait/notify is:

* Error-prone
* Hard to debug
* Easy to deadlock

---

# 🧠 Interview Answer Summary

If asked:

### "What is thread communication?"

> It is coordination between threads using wait(), notify(), and notifyAll() so that they can efficiently share resources without busy waiting.

---

### "Why use while with wait?"

> To guard against spurious wakeups and recheck condition after reacquiring the lock.

---

### "What does wait() do internally?"

> It releases the monitor and moves thread to WAITING state until notified.

---

### "What is thread safety?"

> A class is thread-safe if it behaves correctly when accessed by multiple threads concurrently without external synchronization.

---

# 🏁 Final Takeaways

✔ wait() releases monitor
✔ notify() wakes one thread
✔ notifyAll() wakes all threads
✔ Always use while loop
✔ Avoid busy waiting
✔ Prefer concurrent collections in production

---