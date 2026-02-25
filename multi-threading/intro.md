# 🧵 Multithreading in Java – Starter Notes

This document covers the fundamental concepts required to understand multithreading in Java.

Reference : https://www.youtube.com/watch?v=091vJWjl1A4&list=PLA3GkZPtsafYhmrZR_1nmQqfFSnkftOud
## 🖥️ CPU (Central Processing Unit)

The CPU is the brain of the computer.

**What it does:**
- Executes instructions from programs
- Performs calculations
- Executes program logic
- Manages system operations

> **Key Point:** A CPU can have one or more cores.

## 🧠 Core

A **Core** is an individual processing unit inside a CPU.

| Type | Execution Capability |
|------|---------------------|
| **Single-core CPU** | Executes **one task at a time** |
| **Multi-core CPU** | Executes **multiple tasks simultaneously** |

**Example:**
```
1 CPU with 4 cores → can execute 4 independent tasks at the same time
```

## 📦 Process

A **Process** is an independent program in execution.

**Characteristics:**
- ✅ Has its own memory space
- ⚠️ Heavyweight
- ❌ Cannot directly share memory with other processes

**Examples:**
- `Chrome`
- `VS Code`
- `java MyProgram`

```bash
# In Java:
java MyProgram
# → A new process is created by the OS
```

## 🧵 Thread

A **Thread** is a lightweight unit of execution inside a process.

**Key Features:**
- Multiple threads within single process
- ✅ **Share same memory space**
- ⚡ Faster to create than processes

**Examples:**
- Web server handling multiple requests
- Java program with background tasks

```java
class MyThread extends Thread {
    public void run() {
        System.out.println("Thread is running");
    }
}
```

## 🔄 Multitasking

**Multitasking** = executing multiple tasks during the same time period.

| Type | Description |
|------|-------------|
| **Process-based** | Multiple processes |
| **Thread-based** | **Multithreading** |

## 🧵 Multithreading

**Multithreading** = multiple threads within **same process**.

**Benefits:**
- 🚀 Improves performance
- 💻 Better CPU utilization

**Use Cases:**
- 🎮 Games
- 🌐 Web servers
- ⏱️ Background processing

**Example:**
```
Thread 1: User input
Thread 2: Data download
Thread 3: UI updates
```

## 🖥️ Single Core Multitasking

**Single-core CPU:**
- Only **1 task** executes at a time
- OS switches tasks rapidly
- Creates **illusion** of parallelism

### ⏳ Time Slicing
```
Task A → 10ms
Task B → 10ms  
Task C → 10ms
Repeat cycle...
```

## 🖥️🖥️ Multi-Core Multitasking

**Multi-core CPU:**
- **True simultaneous execution**
- Each core runs separate thread/process

```
Core 1 → Chrome
Core 2 → VS Code
Core 3 → Spotify
Core 4 → Java Program
```

## ⏳ Time Slicing Details

**Scheduling technique:**
1. Each thread gets **time quantum** (e.g., 10ms)
2. CPU switches after time expires
3. Used mainly in **single-core** systems

## 🔁 Context Switching

**Process when switching Thread A → Thread B:**

```mermaid
graph LR
    A[Save Thread A state] --> B[Load Thread B state]
    B --> C[Registers, PC, Stack Pointer]
```

⚠️ **Overhead cost** due to state saving/loading.

## 🔎 Quick Comparison Table

| Concept | Description | Memory Sharing |
|---------|-------------|----------------|
| **Process** | Independent program | ❌ No |
| **Thread** | Unit inside process | ✅ Yes |
| **Multitasking** | Multiple tasks | Depends |
| **Multithreading** | Multiple threads in process | ✅ Yes |

## 🚀 Java Multithreading Toolkit

Java provides:
```java
Thread class
Runnable interface
Executor Framework
Synchronization (synchronized, Locks)
```

