---

# 🧵 Synchronization in Java

## 📌 What is Synchronization?

**Synchronization** is a mechanism that ensures:

* Only one thread executes a critical section at a time
* Shared resources are accessed safely
* Data inconsistency is prevented

It provides:

* ✅ Mutual exclusion
* ✅ Memory visibility
* ✅ Happens-before guarantee

---

# 🔥 Why Do We Need Synchronization?

When multiple threads access shared data:

```java
count++;
```

This operation is **NOT atomic**.

It actually performs:

1. Read
2. Modify
3. Write

If two threads execute it simultaneously:

```text
Thread A reads 5
Thread B reads 5
Thread A writes 6
Thread B writes 6
```

✔ One update is lost
❌ This is a race condition

---

# ⚠️ Race Condition

A **Race Condition** occurs when:

> Two or more threads access shared data simultaneously and at least one modifies it.

It leads to:

* Data inconsistency
* Lost updates
* Unpredictable results

---

# 🔐 Critical Section

A **Critical Section** is:

> A piece of code that accesses shared resources and must not be executed by more than one thread at a time.

Example:

```java
count++;
```

This must be protected.

---

# 🧠 The `synchronized` Keyword

The `synchronized` keyword:

* Acquires a monitor lock
* Ensures mutual exclusion
* Adds memory visibility guarantees

---

# 🏗 Types of Synchronization

## 1️⃣ Synchronized Method

Locks the **entire method**.

```java
public synchronized void increment(){
    count++;
}
```

* Lock is acquired on `this`
* Only one thread can execute the method per object instance

---

## 2️⃣ Synchronized Block

Locks only a specific section of code.

```java
public void increment(){
    synchronized (this){
        count++;
    }
}
```

* More fine-grained control
* Better performance if only part of method needs protection

---

## 🔎 What Does `synchronized(this)` Mean?

It means:

> Lock the current object instance.

Only threads using the **same object reference** will block each other.

---

# 🧪 Complete Example for Revision

```java
package org.example;

import java.time.Instant;

interface ICounter {
    void increment();
    int getCount();
}
```

---

## ❌ 1. Without Synchronization (Race Condition)

```java
class Counter implements ICounter {

    private int count = 0;

    public void increment(){
        count++;
    }

    public int getCount(){
        return count;
    }
}
```

Problems:

* Not thread-safe
* May produce incorrect result

---

## ✅ 2. Using Synchronized Method

```java
class SynchronizedCounter implements ICounter {

    private int count = 0;

    public synchronized void increment(){
        count++;
    }

    public int getCount(){
        return count;
    }
}
```

✔ Entire method locked
✔ Thread-safe

---

## ✅ 3. Using Synchronized Block

```java
class SynchronizedBlockCounter implements ICounter {

    private int count = 0;

    public void increment(){
        synchronized (this){
            count++;
        }
    }

    public int getCount(){
        return count;
    }
}
```

✔ Only critical section locked
✔ More flexible

---

## 🧵 Worker Thread

```java
class CounterThread extends Thread {

    private ICounter counter;

    CounterThread(ICounter counter){
        this.counter = counter;
    }

    @Override
    public void run() {
        for(int i = 0 ; i < 100000; i++){
            counter.increment();
        }
    }
}
```

---

# 🚀 Main Execution

The program runs:

1. Without synchronization
2. With synchronized method
3. With synchronized block

And measures time taken.

---

# 📊 Expected Output Behavior

### ❌ Without Synchronization

* Final count may be incorrect
* Faster execution
* Race condition present

Example:

```
Count: 389452 (instead of 400000)
```

---

### ✅ With Synchronized Method

* Correct count: 400000
* Slower than unsynchronized
* Thread-safe

---

### ✅ With Synchronized Block

* Correct count: 400000
* Similar performance to synchronized method
* More control

---

# ⚖️ Performance Comparison

| Type                | Thread Safe | Speed                   | Risk           |
| ------------------- | ----------- | ----------------------- | -------------- |
| No synchronization  | ❌ No        | Fastest                 | Race condition |
| Synchronized method | ✅ Yes       | Slower                  | Safe           |
| Synchronized block  | ✅ Yes       | Slightly better control | Safe           |

---

# 🧠 Important Notes

* `synchronized` works on object monitors
* Lock is stored in object header
* JVM may use lightweight or heavyweight locks
* Under high contention → performance drops

---

# 🎯 Interview Quick Summary

**What is synchronization?**

> A mechanism to control access to shared resources in multithreading.

**What is race condition?**

> When multiple threads modify shared data without proper locking.

**Difference between synchronized method and block?**

> Method locks entire method; block locks only specific section.

**Does synchronized affect performance?**

> Yes, due to locking overhead and reduced parallelism.

---

# 🏁 Final Takeaways

✔ Use synchronization when modifying shared mutable data

✔ Protect only critical sections

✔ Prefer fine-grained locking when possible

✔ Correctness > performance

---