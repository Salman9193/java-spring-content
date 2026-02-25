---

# 🔥 Deadlock in Java

## 🧠 What is Deadlock?

A **Deadlock** occurs when:

> Two or more threads are blocked forever, each waiting for a resource held by the other.

In simple words:

```text
Thread A waits for Thread B
Thread B waits for Thread A
→ Neither proceeds
```

The program freezes.

---

# 🎯 Real-World Analogy

Two people:

* Person 1 holds a pen and needs paper.
* Person 2 holds paper and needs the pen.
* Neither releases their resource.

Result? ❌ Work never completes.

---

# 🧩 Conditions Required for Deadlock

Deadlock occurs only if **all 4 conditions** are true:

1. **Mutual Exclusion** – Resource can be held by only one thread.
2. **Hold and Wait** – Thread holds one resource and waits for another.
3. **No Preemption** – Resource cannot be forcibly taken.
4. **Circular Wait** – Circular dependency exists.

If you break even one → No deadlock.

---

# 🧪 Your Example Explained

## Classes

```java
class Pen {
    public synchronized void writeWithPaperAndPen(Paper paper){
        paper.finishWriting();
    }

    public synchronized void finishWriting(){ }
}
```

```java
class Paper {
    public synchronized void writeWithPaperAndPen(Pen pen){
        pen.finishWriting();
    }

    public synchronized void finishWriting(){ }
}
```

---

## What Happens Internally?

### Thread 1:

```text
Locks Paper
→ tries to lock Pen
```

### Thread 2:

```text
Locks Pen
→ tries to lock Paper
```

Now:

```text
Thread 1 holds Paper, waits for Pen
Thread 2 holds Pen, waits for Paper
```

🔒 Circular wait created
💀 Deadlock occurs

---

# 🔄 Visual Representation

```text
Thread A → holds Paper → waiting for Pen
Thread B → holds Pen   → waiting for Paper
```

Circular dependency:

```text
Paper → Pen → Paper
```

---

# 🚨 Why Does This Deadlock?

Because:

* Both methods are `synchronized`
* They lock different objects
* Lock acquisition order is inconsistent

Thread 1:

```
Paper → Pen
```

Thread 2:

```
Pen → Paper
```

Order mismatch = Deadlock risk.

---

# 🛠 How to Fix Deadlock

## ✅ 1. Maintain Lock Ordering (Best Practice)

Always acquire locks in same order.

Example fix:

```java
synchronized (paper) {
    synchronized (pen) {
        // critical section
    }
}
```

Or enforce a global order rule:

```text
Always lock Paper first, then Pen
```

Deadlock disappears because circular wait is removed.

---

## ✅ 2. Use TryLock with Timeout (ReentrantLock)

```java
if(lock.tryLock(1, TimeUnit.SECONDS)) {
    try {
        ...
    } finally {
        lock.unlock();
    }
}
```

Prevents indefinite blocking.

---

## ✅ 3. Avoid Nested Locks

Keep critical sections small.

Avoid:

```text
Lock A
  Lock B
```

---

## ✅ 4. Use Lock Ordering by Object Hash

Advanced technique:

```java
Object first = pen.hashCode() < paper.hashCode() ? pen : paper;
Object second = pen.hashCode() < paper.hashCode() ? paper : pen;

synchronized(first) {
    synchronized(second) {
        ...
    }
}
```

Ensures consistent order.

---

# 🔍 How to Detect Deadlock

### In Production:

Use:

```bash
jstack <pid>
```

Look for:

```text
Found one Java-level deadlock
```

---

### In Code:

Use:

```java
ThreadMXBean
```

To programmatically detect deadlocks.

---

# 📊 Deadlock vs Livelock vs Starvation

| Issue      | Meaning                               |
| ---------- | ------------------------------------- |
| Deadlock   | Threads blocked forever               |
| Livelock   | Threads active but making no progress |
| Starvation | Thread never gets CPU/lock            |

---

# 🎯 Interview Pointers (Very Important)

### 🔥 1. Always mention 4 Coffman conditions

Interviewers love this.

---

### 🔥 2. Primary Prevention Strategy

> Enforce consistent lock ordering.

---

### 🔥 3. Mention Timeouts

Using `tryLock(timeout)` avoids indefinite blocking.

---

### 🔥 4. Avoid Long Critical Sections

Never:

* Do I/O inside lock
* Sleep inside lock
* Call external services inside lock

---

### 🔥 5. Prefer High-Level Concurrency Utilities

Instead of manual locks:

* ExecutorService
* ConcurrentHashMap
* Atomic classes

---

# 🧠 High-Level System Design Insight

At scale:

Deadlocks become:

* Hard to debug
* Rare but catastrophic
* Production-stopping issues

Large systems avoid nested locking.

Instead they:

* Partition data
* Use single-writer principle
* Use async messaging
* Avoid shared mutable state

---

# 🚀 Interview-Ready Answer

If asked:

**"What is deadlock?"**

Answer:

> Deadlock occurs when two or more threads are permanently blocked because each holds a resource the other needs, forming a circular dependency.

If asked:

**"How to prevent it?"**

Say:

1. Lock ordering
2. Use timeout locks
3. Avoid nested locking
4. Reduce shared resources

---

# 🏁 Final Takeaway

✔ Deadlock = circular wait
✔ Caused by inconsistent lock ordering
✔ Prevent by design, not detection
✔ Avoid nested locks whenever possible

---
