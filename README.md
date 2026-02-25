# ☕ Core Java – Fundamentals & JVM Deep Dive

> A structured revision guide for Core Java fundamentals and JVM internals.
> Designed for interviews, system design clarity, and backend engineering depth.

---

# Table of Contents

* [1. Introduction to Java](#1-introduction-to-java)
* [2. Platform Independence](#2-platform-independence)
* [3. JVM vs JRE vs JDK](#3-jvm-vs-jre-vs-jdk)
* [4. JVM Architecture](#4-jvm-architecture)
* [5. ClassLoader Subsystem](#5-classloader-subsystem)
* [6. Runtime Memory Areas](#6-runtime-memory-areas)
* [7. Garbage Collection](#7-garbage-collection)
* [8. Execution Engine & JIT](#8-execution-engine--jit)
* [9. JVM Performance Tuning](#9-jvm-performance-tuning)
* [10. Interview Questions](#10-interview-questions)
* [11. Final Mental Model](#11-final-mental-model)

---

# 1. Introduction to Java

Java is a:

* High-level
* Object-oriented
* Strongly typed
* Compiled + interpreted language

Java follows:

> **Write Once, Run Anywhere (WORA)**

---

# 2. Platform Independence

## 🔹 How Java Achieves Platform Independence

```
.java  →  javac  →  .class (bytecode)  →  JVM  →  OS
```

### Key Idea

* Java source code compiles to **bytecode**
* Java source code is portable
* Bytecode runs on **JVM**
* JVM is platform-specific
* Bytecode is platform-independent
* Platform independence is achieved at the bytecode + JVM layer

### Important Clarification

| Component | Platform Independent? |
| --------- | --------------------- |
| Java Code | ❌⚠️ Portable, but not strictly independent                     |
| Bytecode  | ✅                     |
| JVM       | ❌                     |

---

# 3. JVM vs JRE vs JDK

## 🔹 JVM (Java Virtual Machine)

* Executes bytecode
* Manages memory
* Performs garbage collection
* Ensures security

---

## 🔹 JRE (Java Runtime Environment)

JRE = JVM + Libraries

Used to **run** Java applications.

---

## 🔹 JDK (Java Development Kit)

JDK = JRE + Development Tools

Includes:

* `javac`
* `javadoc`
* `jar`
* `jstack`
* `jmap`

Used to **develop** Java applications.

---

## 🔹 Comparison Table

| Feature           | JVM | JRE | JDK |
| ----------------- | --- | --- | --- |
| Executes Code     | ✅   | ✅   | ✅   |
| Contains JVM      | ❌   | ✅   | ✅   |
| Compiler          | ❌   | ❌   | ✅   |
| Development Tools | ❌   | ❌   | ✅   |

---

# 4. JVM Architecture

```
                +-----------------------+
                |     ClassLoader       |
                +-----------------------+
                            |
                +-----------------------+
                |   Runtime Data Areas  |
                +-----------------------+
                            |
                +-----------------------+
                |   Execution Engine    |
                | (Interpreter + JIT)   |
                +-----------------------+
                            |
                +-----------------------+
                |   Native Interface    |
                +-----------------------+
```

---

# 5. ClassLoader Subsystem

Responsible for loading `.class` files into memory.

---

## 🔹 Types of ClassLoaders

Reference : 
- https://www.youtube.com/watch?v=J_vAwYpRbhs
- https://www.youtube.com/watch?v=o_MouGNA1AE
- https://www.youtube.com/watch?v=UwB0OSmkOtQ
- 
- 
ClassLoader Subsystem
========================

The **ClassLoader subsystem** is responsible for:

-   Loading `.class` files into JVM memory

-   Ensuring classes are loaded only once

-   Maintaining namespace separation

-   Enforcing security via the delegation model

> A class in JVM is uniquely identified by:\
> **(Fully Qualified Class Name + ClassLoader instance)**


* * * * *

🔹 Types of ClassLoaders
========================

Java follows a hierarchical class loading mechanism.

Bootstrap ClassLoader
-------------------------

-   Loads core Java classes (`java.lang.*`, `java.util.*`)

-   Loads from `JAVA_HOME/lib`

-   Implemented in native code (C/C++)

-   Parent of all class loaders

⚠️ Not a Java object.

* * * * *

Platform ClassLoader (Java 9+)
----------------------------------

-   Replaced the old Extension ClassLoader

-   Loads platform-specific modules

-   Loads from `jmods` directory

In Java 8:

-   Called **Extension ClassLoader**

-   Loaded classes from `lib/ext`

* * * * *

Application (System) ClassLoader
------------------------------------

-   Loads classes from:

    -   Classpath

    -   Application-level JARs

-   Default loader for user-defined classes

You can get it using:

ClassLoader.getSystemClassLoader();

* * * * *

Class Loading Phases
=======================

Class loading happens in **three major stages**:

* * * * *

Loading
-----------

-   Reads `.class` file

-   Generates binary representation

-   Creates `Class` object in heap

* * * * *

Linking
-----------

### 🔹 Verification

-   Ensures bytecode is valid

-   Prevents malicious code

-   Checks format & metadata

### 🔹 Preparation

-   Allocates memory for static variables

-   Assigns default values (NOT actual values)

Example:

```java
static int x = 10;
```
During preparation:

x = 0;

* * * * *

### 🔹 Resolution

-   Replaces symbolic references with direct references

-   Converts class names → actual memory addresses

* * * * *

Initialization
------------------

-   Executes static blocks

-   Assigns actual static variable values

Example:
```java
static int x = 10;
```


Now:

x = 10

Initialization happens only once per class.

* * * * *

🔹 Parent Delegation Model
==========================

When a class is requested:

1.  Check if class is already loaded

2.  Delegate request to parent ClassLoader

3.  Parent repeats the same process

4.  Bootstrap ClassLoader attempts loading

5.  If not found → child ClassLoader loads it

* * * * *

🔐 Why Parent Delegation Exists?
--------------------------------

### 1️⃣ Security

Prevents overriding core Java classes like:

java.lang.String

A malicious user cannot replace core classes.

* * * * *

### 2️⃣ Avoids Duplicate Loading

Ensures class is loaded only once.

* * * * *

# 6️⃣ Runtime Memory Areas

## 🔹 Heap (Shared Across Threads)

Stores:

* Objects
* Instance variables

### Heap Structure

* Young Generation

    * Eden
    * Survivor S0
    * Survivor S1
* Old Generation
* Metaspace (Java 8+)

---

## 🔹 Stack (Thread-Specific)

Each thread has its own stack.

Each method call creates a:

* Stack Frame

    * Local variables
    * Operand stack
    * Frame metadata

### Common Error

```
StackOverflowError
```

---

## 🔹 Method Area (Metaspace)

Stores:

* Class metadata
* Static variables
* Runtime constant pool

Stored in **native memory** (Java 8+).

---

## 🔹 PC Register

* Holds address of current instruction
* Thread-specific

---

## 🔹 Native Method Stack

Used for:

* JNI calls
* C/C++ integration

---

# 7️⃣ Garbage Collection

## 🔹 Why GC?

Automatically removes unused objects from heap.

---

## 🔹 GC Phases

1. Mark
2. Sweep
3. Compact

---

## 🔹 Types of GC

| GC Type     | Description           |
| ----------- | --------------------- |
| Serial GC   | Single-threaded       |
| Parallel GC | Multi-threaded        |
| CMS         | Concurrent Mark Sweep |
| G1 GC       | Modern default        |
| ZGC         | Low latency           |

---

## 🔹 When is an Object Eligible for GC?

When no live references point to it.

---

## 🔹 Memory Leak Example

```java
static List<Object> list = new ArrayList<>();

public void add() {
    list.add(new Object());
}
```

Static reference prevents GC.

---

# 8️⃣ Execution Engine & JIT

## 🔹 Interpreter

* Executes bytecode line-by-line
* Slower

---

## 🔹 JIT (Just-In-Time Compiler)

* Detects frequently executed code
* Converts bytecode to native machine code
* Stores in Code Cache

### Advanced Optimizations

* Method inlining
* Escape analysis
* Dead code elimination
* Loop unrolling

---

# 9️⃣ JVM Performance Tuning

Common JVM Flags:

```
-Xms   → Initial heap size
-Xmx   → Maximum heap size
-XX:+UseG1GC
-XX:+PrintGCDetails
```

---

# 10 Interview Questions

### Q1: Difference between JDK, JRE, JVM?

* JDK = JRE + tools
* JRE = JVM + libraries
* JVM = Executes bytecode

---

### Q2: Why is Java not fully platform independent?

Because JVM implementation is platform dependent.

---

### Q3: Difference between Heap and Stack?

| Heap           | Stack               |
| -------------- | ------------------- |
| Stores objects | Stores method calls |
| Shared         | Thread-specific     |
| GC managed     | Auto cleaned        |

---

### Q4: What is Stop-The-World?

During GC:

* All application threads pause.

---

### Q5: Why is `main` static?

Because JVM calls it without creating an object.

---

# 11️⃣ Final Mental Model

Java is:

* Compiled to bytecode
* Interpreted by JVM
* JIT optimized
* Garbage collected
* Multi-threaded
* Platform independent via bytecode

---

# 🚀 Modules

* Java Memory Model (JMM)
* Multithreading & Concurrency
* Collections Internals
* OOPS & SOLID
* Exception Handling Deep Dive
* Java 8 Features

---
