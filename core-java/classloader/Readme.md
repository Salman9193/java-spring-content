🔥 Advanced Interview Concepts
==============================

* * * * *

❓ Can Two Classes with Same Name Exist?
---------------------------------------

Yes.

If:

-   Loaded by different ClassLoaders

JVM treats them as completely different classes.

* * * * *

❓ What Breaks Parent Delegation?
--------------------------------

Custom ClassLoaders.

Used in:

-   Application servers (Tomcat, WebLogic)

-   OSGi

-   Plugin architectures

❓ When is a Class Loaded?
-------------------------

A class is loaded when:

-   First actively used

-   `new` keyword

-   Static method call

-   Static field access

-   Reflection (`Class.forName()`)

* * * * *

🎯 Senior-Level Insight
=======================

ClassLoader enables:

-   Hot reloading

-   Modular architectures

-   Plugin systems

-   Isolation between applications

-   Multiple versions of same library in memory

* * * * *

🧠 Clean Mental Model
=====================

Request Class\
↓\
Check Loaded?\
↓\
Ask Parent\
↓\
Bootstrap?\
↓\
If Not Found → Load It\
↓\
Verify → Prepare → Resolve → Initialize

* * * * *

This version is:

-   Cleaner

-   More technically accurate

-   Interview-ready

-   Shows depth (Java 8 vs 9 change)

-   Explains preparation vs initialization (very common question)
---



❓ What Breaks Parent Delegation?
================================

Normally, Java follows the **Parent Delegation Model**:

Child → Parent → Bootstrap

The child classloader **always asks the parent first** before loading a class.

This ensures:

-   Security

-   No duplicate core classes

-   Consistency

* * * * *

🚨 What Does "Break Parent Delegation" Mean?
============================================

It means:

> A custom ClassLoader loads a class **itself first**, instead of delegating to its parent.

This is called:

### 🔹 Child-First (or Parent-Last) Loading

Instead of:

Ask Parent → If Not Found → Load

It does:

Try Load Myself → If Not Found → Ask Parent

* * * * *

🔍 Why Would We Ever Do This?
=============================

Because sometimes we **need isolation**.

* * * * *

1️⃣ Application Servers (Tomcat, WebLogic)
==========================================

Example: Apache Tomcat

Imagine:

-   Server has `commons-logging v1.0`

-   Your application bundles `commons-logging v2.0`

If parent delegation is followed strictly:

-   Server's version (1.0) will always load first

-   Your app cannot use 2.0

So application servers:

-   Create custom classloaders per application

-   Use child-first loading

-   Allow different apps to use different library versions

👉 This prevents dependency conflicts.

* * * * *

### Why This Matters

Without breaking delegation:

-   All apps would share same library versions

-   You couldn't run multiple versions in same server

* * * * *

2️⃣ OSGi (Modular Runtime)
==========================

OSGi is a dynamic module system.

It allows:

-   Installing modules at runtime

-   Uninstalling modules

-   Versioned dependencies

To achieve this:

-   Each bundle has its own classloader

-   Class visibility is tightly controlled

-   Parent delegation is modified

This allows:

-   Two bundles to use different versions of same class

-   Runtime dynamic reloading

* * * * *

3️⃣ Plugin Architectures
========================

Example:

-   IDE plugins

-   Game engines

-   Build tools

Each plugin:

-   Has its own classloader

-   Is isolated from others

-   Can be loaded/unloaded dynamically

If strict parent delegation was followed:

-   Plugins couldn't override framework classes

-   Version conflicts would occur

* * * * *

🧠 Why Parent Delegation Exists Normally
========================================

Parent delegation prevents this:

// malicious code\
package java.lang;

public class String {\
}

If child-first loading was default:

-   Malicious `java.lang.String` could override real one

-   Security disaster

So default behavior = parent-first.

* * * * *

⚠️ What Happens When Delegation is Broken?
==========================================

### 1️⃣ Same Class Name Can Exist Multiple Times

If loaded by different classloaders:

-   JVM treats them as different types

Example:

ClassLoader loader1 = ...\
ClassLoader loader2 = ...

Class<?> c1 = loader1.loadClass("com.example.MyClass");\
Class<?> c2 = loader2.loadClass("com.example.MyClass");

System.out.println(c1 == c2); // false

Even though class name is same.

* * * * *

### 2️⃣ ClassCastException Surprise

This is a famous interview case:

ClassCastException:\
com.example.MyClass cannot be cast to com.example.MyClass

Why?

-   Same class name

-   Loaded by different classloaders

-   JVM sees them as different

* * * * *

🎯 Interview-Level Summary
==========================

Default Model:
--------------

Parent-first delegation ensures:

-   Security

-   Core class protection

-   Consistency

Broken Model (Custom ClassLoader):
----------------------------------

Used for:

-   Application isolation

-   Multiple library versions

-   Dynamic module systems

-   Plugin frameworks