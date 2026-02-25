---

# 🔄 CyclicBarrier Deep Dive

---

# 🧠 1️⃣ Definition

**CyclicBarrier** is a synchronization utility that allows a fixed number of threads to:

> Wait for each other at a common barrier point before proceeding.

Unlike CountDownLatch:

* All threads wait
* Barrier can be reused (cyclic)
* Supports barrier action

---

# 📊 How CyclicBarrier Works

![Image](https://jenkov.com/images/java-concurrency-utils/cyclic-barrier.png)

![Image](https://javadevcentral.com/cyclicbarrier-in-java/CyclicBarrier.png)

![Image](https://miro.medium.com/1%2ATicyKcC4lESY2xm6WUF3iA.png)

![Image](https://miro.medium.com/v2/resize%3Afit%3A876/0%2ASTBzCU8LQfdtqUuL.jpg)

### Flow

```text
Thread 1 → await()
Thread 2 → await()
Thread 3 → await()
Thread 4 → await()
        ↓
All threads reached barrier
        ↓
Barrier action executes
        ↓
All threads released
        ↓
Barrier resets automatically
```

---

# 🔥 Understanding Your Example

You created:

```java
CyclicBarrier cyclicBarrier = new CyclicBarrier(4, () -> {
    System.out.println("Completed initialization of the required servers");
});
```

### What Happens?

1. 4 subsystems start initialization
2. Each calls `await()` after completion
3. When 4th thread arrives:

    * Barrier action runs
    * All 4 threads are released

Main thread does NOT wait in your example.

---

# 📌 Key Characteristics

| Feature          | CyclicBarrier                   |
| ---------------- | ------------------------------- |
| Reusable         | ✅ Yes                           |
| Direction        | All threads wait for each other |
| Barrier Action   | ✅ Optional                      |
| Failure Handling | Throws `BrokenBarrierException` |

---

# 🧠 Internal Working

Internally uses:

* **ReentrantLock**
* Condition variables
* Generation concept (to reset barrier)

Mechanism:

1. Count decrements when thread calls `await()`
2. If count != 0 → thread waits
3. If count == 0:

    * Barrier action runs
    * Count resets
    * New generation begins

---

# 🆚 CyclicBarrier vs CountDownLatch

| Feature           | CountDownLatch | CyclicBarrier |
| ----------------- | -------------- | ------------- |
| Reusable          | ❌ No           | ✅ Yes         |
| Waiting Direction | Workers → Main | All ↔ All     |
| Resettable        | ❌              | ✅             |
| Barrier Action    | ❌              | ✅             |

---

# 🚀 Real-World Use Cases

---

## 1️⃣ Multi-Phase Computation

Example:

```text
Phase 1 → All threads complete
Phase 2 → All threads complete
Phase 3 → All threads complete
```

Barrier reused after every phase.

---

## 2️⃣ Parallel Simulation (Game Engines)

All players compute move → wait → next tick.

---

## 3️⃣ Scientific Computing

Each thread computes part of dataset → wait → merge → continue.

---

# 📊 CyclicBarrier for Matrix Multiplication

---

# 🧮 Problem

Multiply two matrices:

```
A (NxM)
B (MxP)
Result = C (NxP)
```

Large matrices → parallelize by rows.

---

# 🔥 Parallel Strategy

1. Divide matrix rows among threads
2. Each thread computes its assigned rows
3. After finishing rows → call `await()`
4. Barrier action:

    * Merge partial results
    * Validate computation
    * Possibly start next phase

---

# 📊 Matrix Barrier Visualization

![Image](https://www.researchgate.net/publication/252075060/figure/fig3/AS%3A669520217784336%401536637467858/Parallel-matrix-multiplication-using-four-threads-and-its-corresponding-affinity-graph.png)

![Image](https://athemathmo.github.io/assets/mat_mul_dnc.jpg)

![Image](https://www.w3resource.com/w3r_images/java-thread-exercise-flowchart-4.png)

![Image](https://www.researchgate.net/publication/371040477/figure/fig1/AS%3A11431281161826036%401685070250998/An-Example-Matrix-Multiplication.png)

---

# 🧠 Example: Matrix Multiplication with CyclicBarrier

```java
import java.util.concurrent.*;

public class MatrixMultiplication {

    static final int N = 4;
    static final int THREADS = 2;

    static int[][] A = {
        {1, 2, 3, 4},
        {5, 6, 7, 8},
        {9, 1, 2, 3},
        {4, 5, 6, 7}
    };

    static int[][] B = {
        {1, 0, 2, 1},
        {0, 1, 3, 2},
        {4, 1, 0, 3},
        {2, 3, 1, 0}
    };

    static int[][] C = new int[N][N];

    public static void main(String[] args) {

        CyclicBarrier barrier = new CyclicBarrier(THREADS, () -> {
            System.out.println("Matrix multiplication completed!");
        });

        ExecutorService executor = Executors.newFixedThreadPool(THREADS);

        int rowsPerThread = N / THREADS;

        for (int t = 0; t < THREADS; t++) {
            int start = t * rowsPerThread;
            int end = (t == THREADS - 1) ? N : start + rowsPerThread;

            executor.submit(() -> {
                multiplyRows(start, end);
                try {
                    barrier.await();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        }

        executor.shutdown();
    }

    static void multiplyRows(int start, int end) {
        for (int i = start; i < end; i++) {
            for (int j = 0; j < N; j++) {
                for (int k = 0; k < N; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        System.out.println("Rows " + start + " to " + (end - 1) + " computed.");
    }
}
```

---

# 🔥 Why CyclicBarrier is Perfect Here

✔ All threads must finish computation before results are used
✔ Supports multiple computation phases
✔ Automatically resets for iterative matrix algorithms

---

# ⚠ What Happens If One Thread Fails?

* Barrier becomes **broken**
* All waiting threads throw `BrokenBarrierException`
* Barrier must be reset manually

---

# 🎯 Interview-Ready Answer

> CyclicBarrier is used when multiple threads must wait for each other at a common synchronization point. It is reusable and supports barrier actions. It is ideal for iterative algorithms like matrix multiplication, simulations, and parallel computations where phases must complete before moving forward.

---

# 🏁 Final Takeaways

* Reusable synchronization point
* All threads wait
* Optional barrier action
* Good for multi-phase problems
* Used heavily in scientific computing
* Not ideal for simple one-time waits

---