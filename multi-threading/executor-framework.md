
---

# 🚀 Executor Framework in Java

## 🧠 What is the Executor Framework?

The **Executor Framework** (introduced in Java 5) simplifies development of concurrent applications by:

> Abstracting away the complexity of thread creation, lifecycle management, scheduling, and error handling.

Package:

```text
java.util.concurrent
```

---

# ❌ Problems Before Executor Framework

Before Java 5, we used:

```java
new Thread(runnable).start();
```

### Issues:

### 1️⃣ Manual Thread Management

* Developers create & manage threads manually.
* Hard to scale.

### 2️⃣ Resource Management

* Too many threads → memory exhaustion.
* OS context switching overhead.

### 3️⃣ Scalability Issues

* No control over concurrency.
* Cannot limit thread count easily.

### 4️⃣ Thread Issues

* Hard to reuse threads.
* Hard to track state.

### 5️⃣ Error Handling

* Exceptions inside threads were hard to capture.

---

# 🏗 Core Interfaces

## 1️⃣ Executor Interface

```java
public interface Executor {
    void execute(Runnable command);
}
```

* Basic abstraction
* Only executes tasks
* No lifecycle management

---

## 2️⃣ ExecutorService Interface

Extends `Executor` + `AutoCloseable`

Adds:

* Lifecycle management
* Future support
* Bulk execution

Important methods:

```java
void shutdown();
List<Runnable> shutdownNow();
boolean isShutdown();
boolean isTerminated();
boolean awaitTermination(...);
<T> Future<T> submit(...);
<T> List<Future<T>> invokeAll(...);
<T> T invokeAny(...);
```

---

# 🏭 Executors Factory Methods

From `Executors` utility class:

---

## ✅ newFixedThreadPool(n)

```java
ExecutorService executor = Executors.newFixedThreadPool(2);
```

* Fixed number of threads
* Tasks queued if all threads busy

---

## ✅ newCachedThreadPool()

* Creates threads as needed
* Reuses idle threads
* Risky for high load

---

## ✅ newSingleThreadExecutor()

* One worker thread
* Sequential execution

---

# 📥 Submitting Tasks

## 1️⃣ submit(Runnable)

```java
Future<?> future = executor.submit(() -> task());
```

---

## 2️⃣ submit(Runnable, result)

```java
Future<String> future = executor.submit(runnable, "Done");
```

---

## 3️⃣ submit(Callable)

```java
Future<Long> future = executor.submit(() -> factorial(5));
```

---

# 🧠 Callable Interface

Unlike `Runnable`:

| Runnable             | Callable                    |
| -------------------- | --------------------------- |
| No return value      | Returns value               |
| No checked exception | Can throw checked exception |

```java
Callable<Long> task = () -> factorial(5);
```

---

# 📦 Future

Represents result of async computation.

Important methods:

```java
get()
get(timeout)
cancel()
isDone()
isCancelled()
```

---

# ⚠ Exceptions in Executor

### 1️⃣ InterruptedException

Thrown when thread interrupted while waiting.

### 2️⃣ ExecutionException

Wraps exception thrown inside task.

### 3️⃣ CancellationException

Thrown if task cancelled.

---

# 🔄 invokeAll()

Executes all tasks and waits for completion.

```java
List<Future<Long>> results =
    executor.invokeAll(callables);
```

---

# 🔥 invokeAny()

Returns result of first successfully completed task.

```java
Long result = executor.invokeAny(callables);
```

Other tasks are cancelled.

---

# 🛑 Shutdown Methods

## shutdown()

* Stops accepting new tasks
* Completes existing tasks

---

## shutdownNow()

* Attempts to stop running tasks
* Returns unexecuted tasks

---

## awaitTermination()

```java
executor.awaitTermination(3, TimeUnit.SECONDS);
```

Waits for termination.

---

# ⏰ ScheduledExecutorService

Used for delayed or periodic tasks.

```java
ScheduledExecutorService scheduler =
    Executors.newScheduledThreadPool(2);
```

---

## schedule()

```java
scheduler.schedule(task, 2, TimeUnit.SECONDS);
```

---

## scheduleAtFixedRate()

Runs at fixed interval regardless of task duration.

---

## scheduleAtFixedDelay()

Waits for task completion before next execution.

---

# 🧠 ScheduledFuture

Returned by scheduled tasks.

Extends `Future`.

Allows:

* Cancel
* Check completion

---

# 🚀 CompletableFuture

Modern async programming tool.

---

## Key Methods

### get()

Blocks until result ready.

---

### getNow(defaultValue)

Returns immediately if available.

---

### thenApply()

Transforms result.

```java
cf.thenApply(result -> result * 2);
```

---

### allOf()

Waits for multiple futures.

```java
CompletableFuture.allOf(cf1, cf2);
```

---

### orTimeout()

Timeout handling.

---

### exceptionally()

Handles exceptions.

---

# 🔁 CountDownLatch

Used to wait until multiple threads finish.

```java
CountDownLatch latch = new CountDownLatch(3);
```

Methods:

* countDown()
* await()

---

# 🔄 CyclicBarrier

Used when multiple threads must meet at a common barrier.

```java
CyclicBarrier barrier = new CyclicBarrier(3);
```

Method:

* await()
* getParties()

Reusable barrier.

---

# 🔥 Volatile Keyword

## What is volatile?

Ensures:

* Visibility of variable changes across threads
* No thread-local caching

---

# 🧠 Thread Cache & Visibility

Each thread may cache variables locally.

Without volatile:

```text
Thread A updates flag
Thread B may not see update
```

With volatile:

```text
Change immediately visible
```

---

# ✅ When to Use volatile?

* As a status flag
* Boolean stop signals
* Configuration switches

---

# ❌ Limitations of volatile

* No atomicity
* Cannot replace synchronization
* Not safe for compound operations

Example NOT safe:

```java
count++;
```

---

# ⚡ Atomic Classes

Package:

```text
java.util.concurrent.atomic
```

Example:

```java
AtomicInteger counter = new AtomicInteger(0);
counter.incrementAndGet();
```

Uses CAS (Compare-And-Swap).

Lock-free and thread-safe.

---

# 📊 Manual Threads vs Executor Example

Your example comparison:

## Without Executor

* 9 threads created
* All run simultaneously
* High thread overhead

---

## With Fixed Thread Pool (2 threads)

* Only 2 threads execute at a time
* Others wait in queue
* Better resource control

---

# 🏢 System Design Insight

Executor Framework:

* Provides backpressure
* Controls concurrency
* Prevents thread explosion
* Improves stability

Used heavily in:

* Web servers
* Microservices
* Batch processing
* Async pipelines

---

# 🎯 Interview-Ready Summary

### What is Executor Framework?

> A high-level concurrency API that manages thread creation, execution, and lifecycle.

---

### Difference between execute() and submit()?

* execute() → no result
* submit() → returns Future

---

### Difference between shutdown() and shutdownNow()?

* shutdown() → graceful
* shutdownNow() → forceful

---

### When use Callable?

When task returns result or throws checked exception.

---

### When use volatile?

For visibility guarantees but not atomicity.

---

# 🏁 Final Takeaways

✔ Prefer ExecutorService over manual threads
✔ Use Callable for returning results
✔ Handle Future exceptions
✔ Always shutdown executor
✔ Use CompletableFuture for async composition
✔ Use Atomic for lock-free counters
✔ Use volatile only for visibility

---
