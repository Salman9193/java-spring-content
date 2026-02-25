
---

# 🔐 Locks in Java

Locks provide advanced thread synchronization mechanisms beyond `synchronized`.

They allow:

* Better control
* Interruptibility
* Fairness
* Timeout support
* Multiple condition variables
* Read/Write separation

---

# 🧠 Types of Locks

## 1️⃣ Intrinsic Locks (Built-in Locks)

Also called:

* Monitor Locks
* `synchronized` locks

### Characteristics:

* Built into every Java object
* Automatically acquired using `synchronized`
* JVM managed
* No explicit unlock required

Example:

```java
public synchronized void withdraw(int amount) {
    // critical section
}
```

---

## 2️⃣ Explicit Locks

Located in:

```text
java.util.concurrent.locks
```

Main implementations:

* `ReentrantLock`
* `ReentrantReadWriteLock`
* `StampedLock`

These provide more features than intrinsic locks.

---

# ⚠ Issues with `synchronized` (Intrinsic Lock)

| Limitation               | Explanation                                   |
| ------------------------ | --------------------------------------------- |
| ❌ No timeout             | Cannot attempt lock for specific duration     |
| ❌ No fairness            | No control over lock acquisition order        |
| ❌ Not interruptible      | Thread waiting for lock cannot be interrupted |
| ❌ Single condition queue | Cannot create multiple wait conditions        |
| ❌ Less flexible          | Entire method or block only                   |

---

# 🔐 The `Lock` Interface

```java
public interface Lock {

    void lock();

    void lockInterruptibly() throws InterruptedException;

    boolean tryLock();

    boolean tryLock(long time, TimeUnit unit) throws InterruptedException;

    void unlock();

    Condition newCondition();
}
```

---

## 🔎 Important Methods

### `lock()`

Acquires the lock. Blocks until available.

### `lockInterruptibly()`

Can be interrupted while waiting.

### `tryLock()`

Attempts to acquire lock immediately.

### `tryLock(timeout)`

Waits for specified time before giving up.

### `unlock()`

Must be called manually (usually in `finally`).

---

# ⚠ Why `InterruptedException` and `ThreadDeath` Should Not Be Ignored

If you swallow:

```java
catch (InterruptedException e) {}
```

Problems:

* Thread’s interrupt status is lost
* Higher-level logic cannot detect interruption
* May cause stuck threads

Correct handling:

```java
catch (InterruptedException e) {
    Thread.currentThread().interrupt();
}
```

Lint warning appears because:

> Ignoring interruption breaks cooperative thread cancellation.

---

# 🔁 ReentrantLock

## Why the name "Reentrant"?

Because:

> The same thread can acquire the same lock multiple times without deadlocking.

Example:

```java
outerMethod() → innerMethod()
```

Both use `lock()`, but same thread can re-enter.

---

# 🧪 ReentrantLock Example

```java
private final Lock lock = new ReentrantLock();
```

```java
lock.lock();
try {
    // critical section
} finally {
    lock.unlock();
}
```

Important:

* Every `lock()` must match one `unlock()`
* Otherwise → `IllegalMonitorStateException`

---

# 🏦 Bank Example – Intrinsic vs Explicit Lock

## 1️⃣ Using `synchronized`

```java
@Override
public synchronized void withdraw(int amount) {
    ...
}
```

Limitations:

* No timeout
* No interruptibility
* No fairness

---

## 2️⃣ Using `ReentrantLock`

```java
if(lock.tryLock(1000, TimeUnit.MILLISECONDS)) {
    try {
        ...
    } finally {
        lock.unlock();
    }
}
```

Advantages:

* Timeout support
* Interruptible locking
* Better control

---

# ⚖ Lock Fairness

By default:

```java
new ReentrantLock();
```

Is **unfair**.

Thread scheduling is unpredictable.

---

## Fair Lock

```java
new ReentrantLock(true);
```

Guarantees:

> First come, first served (FIFO).

Tradeoff:

* Fair locks reduce throughput
* Unfair locks are faster

---

# ⚠ Important: `synchronized` Has No Fairness

Intrinsic locks:

* No FIFO guarantee
* JVM decides scheduling

---

# 🧵 Interruptibility

With `ReentrantLock`:

```java
lock.lockInterruptibly();
```

Thread can:

* Be interrupted while waiting
* Exit gracefully

`synchronized` does NOT allow this.

---

# 📖 ReadWriteLock

Used when:

* Many readers
* Few writers

Improves performance by allowing:

* Multiple readers simultaneously
* Only one writer exclusively

---

# 🔄 ReentrantReadWriteLock

```java
private final ReadWriteLock readWriteLock = new ReentrantReadWriteLock();
```

It provides:

* `readLock()`
* `writeLock()`

---

## 🧪 ReadWriteCounter Example

### Write Operation

```java
writeLock.lock();
try {
    count++;
} finally {
    writeLock.unlock();
}
```

### Read Operation

```java
readLock.lock();
try {
    return count;
} finally {
    readLock.unlock();
}
```

---

## Behavior

✔ Multiple readers allowed
❌ Writers block readers
❌ Readers block writers

---

# 📊 Lock Comparison Summary

| Feature             | synchronized | ReentrantLock | ReadWriteLock |
| ------------------- | ------------ | ------------- | ------------- |
| Mutual exclusion    | ✔            | ✔             | ✔             |
| Fairness option     | ❌            | ✔             | ✔             |
| Interruptible       | ❌            | ✔             | ✔             |
| Timeout support     | ❌            | ✔             | ✔             |
| Multiple conditions | ❌            | ✔             | ✔             |
| Multiple readers    | ❌            | ❌             | ✔             |

---

# 🎯 Critical Interview Pointers

### 🔥 1. Always unlock in finally

```java
lock.lock();
try {
   ...
} finally {
   lock.unlock();
}
```

---

### 🔥 2. Prefer `ReentrantLock` When:

* Need fairness
* Need interruptibility
* Need timeout
* Complex coordination

---

### 🔥 3. Prefer `synchronized` When:

* Simple critical section
* Low contention
* Cleaner code

---

### 🔥 4. Reentrancy Means:

> Same thread can acquire lock multiple times.

Each acquisition increments hold count.

---

### 🔥 5. ReadWriteLock Improves Performance When:

* Reads >> Writes
* High read concurrency

---

### 🔥 6. Never Ignore InterruptedException

Always:

```java
Thread.currentThread().interrupt();
```

---

### 🔥 7. Deadlock Risk

Explicit locks increase deadlock risk if:

* Multiple locks acquired
* Different acquisition order

---

### 🔥 8. Fair Locks Reduce Throughput

FIFO scheduling adds overhead.

---

# 🏁 Final Takeaways

✔ Intrinsic locks are simple but limited
✔ Explicit locks provide advanced control
✔ ReentrantLock is more flexible
✔ ReadWriteLock improves read-heavy systems
✔ Always release locks properly
✔ Handle interruptions correctly

---
