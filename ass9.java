
public class ass9 {

    static class Account {
        int balance = 1000;

        void transaction(int amount) {
            int temp = balance;

            Thread.yield();

            balance = temp + amount;
        }

        synchronized void safeTransaction(int amount) {
            transaction(amount);
        }
    }

    static void simulate(boolean safe) throws InterruptedException {

        Account a = new Account();

        Thread t1 = new Thread(() -> {
            for(int i = 0; i < 1000; i++) {
                if(safe)
                    a.safeTransaction(10);
                else
                    a.transaction(10);
            }
        });

        Thread t2 = new Thread(() -> {
            for(int i = 0; i < 1000; i++) {
                if(safe)
                    a.safeTransaction(-10);
                else
                    a.transaction(-10);
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final balance: " + a.balance);
    }

    public static void main(String[] args)
            throws InterruptedException {

        System.out.println("Expected balance: 1000");

        System.out.println("Without synchronization:");
        simulate(false);

        System.out.println("With synchronization:");
        simulate(true);
    }
}












































































































































































































































































































/*
====================================================
     ASSIGNMENT 9 - SMART BANKING SIMULATOR
====================================================

AIM:
Implement a banking simulation using multiple
threads operating on a shared bank account.

Compare transactions with and without synchronization
and demonstrate race conditions and thread safety.

================== 1. PROCESS AND THREAD ==========

Process:
A program currently under execution.

Thread:
An independent path of execution within a process.

A process can contain multiple threads.

Threads within the same process share resources
such as heap memory and objects.

Each thread has its own execution stack.

Process vs Thread:

Process:
- Separate address space.
- Generally more resource-intensive.
- Communication requires IPC mechanisms.

Thread:
- Shares process memory.
- Generally lightweight.
- Can communicate using shared objects.

================== 2. MULTITHREADING ================

Multithreading means executing multiple threads
within a single process.

Advantages:
- Improved responsiveness.
- Better CPU utilization.
- Concurrent task execution.
- Resource sharing.

Applications:
Banking, web servers, games, downloading files,
background tasks and online booking systems.

Concurrency:
Multiple tasks make progress during overlapping
periods of time.

Parallelism:
Multiple tasks execute simultaneously.

Concurrency is possible even with a single CPU core.

================== 3. CREATING THREADS ==============

METHOD 1: Extending Thread class.

class MyThread extends Thread {
    public void run() {
        System.out.println("Running");
    }
}

MyThread t = new MyThread();
t.start();

METHOD 2: Implementing Runnable interface.

class Task implements Runnable {
    public void run() {
        System.out.println("Running");
    }
}

Thread t = new Thread(new Task());
t.start();

METHOD 3: Using lambda expressions.

Thread t = new Thread(() -> {
    System.out.println("Running");
});

t.start();

Our assignment uses the third approach because
it requires less code.

Runnable is generally preferred over extending
Thread when the task does not need to customize
the Thread class itself.

================== 4. RUNNABLE INTERFACE ============

Runnable is a functional interface.

It contains one abstract method:

public void run();

Therefore, we can implement it using a lambda.

Thread t = new Thread(() -> {
    System.out.println("Hello");
});

The lambda defines the task that the new
thread will execute.

Equivalent traditional syntax:

Thread t = new Thread(new Runnable() {
    public void run() {
        System.out.println("Hello");
    }
});

Runnable does not return a result.

================== 5. START VS RUN ==================

start():

t.start();

Starts a new thread and schedules its run()
method for execution.

run():

t.run();

Calling run() directly executes it like a normal
method on the current thread.

It does not start a separate thread.

A Thread object can be started only once.

Calling start() again on the same Thread object
causes IllegalThreadStateException.

================== 6. THREAD LIFE CYCLE =============

Java thread states:

NEW:
Thread object created but not started.

RUNNABLE:
Thread is ready to execute or is executing.

BLOCKED:
Waiting to acquire a monitor lock.

WAITING:
Waiting indefinitely for another action.

TIMED_WAITING:
Waiting for a specified period.

TERMINATED:
Thread has completed execution.

Typical flow:

NEW -> RUNNABLE -> TERMINATED

During execution, threads may enter BLOCKED,
WAITING or TIMED_WAITING states and later
return to RUNNABLE.

================== 7. IMPORTANT THREAD METHODS ======

t.start();
Starts a new thread.

t.run();
Contains or invokes the task.

t.join();
Waits until thread t finishes execution.

Thread.sleep(1000);
Pauses the current thread for approximately
1000 milliseconds.

Thread.yield();
Hints to the scheduler that the current thread
is willing to yield execution.

t.isAlive();
Checks whether the thread has started and
has not yet terminated.

Thread.currentThread();
Returns the currently executing Thread object.

t.getName();
Returns thread name.

t.setName("Customer1");
Assigns a thread name.

t.interrupt();
Requests interruption of the thread.

================== 8. JOIN METHOD ===================

t1.start();
t2.start();

t1.join();
t2.join();

System.out.println(a.balance);

join() makes the calling thread wait until
the specified thread completes.

Why use join()?

Without join(), main() may print the balance
before all deposits and withdrawals finish.

join() does NOT prevent t1 and t2 from
running concurrently.

It only makes main() wait for completion.

Correct concurrent execution:

t1.start();
t2.start();
t1.join();
t2.join();

Mostly sequential execution:

t1.start();
t1.join();
t2.start();
t2.join();

The second approach defeats the purpose of
demonstrating concurrent transactions.

join() also ensures that completed thread
updates are visible to the joining thread.

================== 9. SHARED BANK ACCOUNT ===========

static class Account {
    int balance = 1000;
}

Inside simulate():

Account a = new Account();

Both customer threads access the same Account
object.

Thread 1 ----\
              ---> Account(balance)
Thread 2 ----/

If each thread created a separate Account object,
there would be no shared balance to protect.

A shared resource is data or an object accessed
by multiple threads.

================== 10. TRANSACTION METHOD ===========

void transaction(int amount) {
    int temp = balance;
    Thread.yield();
    balance = temp + amount;
}

Positive amount represents deposit:

transaction(10);

Negative amount represents withdrawal:

transaction(-10);

The balance update has three logical operations:

1. Read existing balance.
2. Calculate updated balance.
3. Write updated balance.

Even the shorter statement:

balance += amount;

is a read-modify-write operation and is not
automatically atomic.

================== 11. RACE CONDITION ==============

A race condition occurs when the result depends
on the unpredictable execution order of
concurrent operations.

Example:

Initial balance = 1000

Thread 1 deposits 100.
Thread 2 withdraws 50.

Expected balance:

1000 + 100 - 50 = 1050

Possible execution:

T1 reads balance: 1000
T2 reads balance: 1000

T1 calculates: 1000 + 100 = 1100
T2 calculates: 1000 - 50  = 950

T1 writes: 1100
T2 writes: 950

Final balance = 950 (incorrect).

The deposit has been overwritten.

This is called a lost update.

================== 12. CRITICAL SECTION =============

A critical section is a section of code that
accesses shared resources and requires controlled
access to prevent inconsistent results.

In this assignment:

int temp = balance;
balance = temp + amount;

The complete read-modify-write operation
must be protected.

Protecting only the final write is insufficient
because the initial read could already be stale.

================== 13. SYNCHRONIZATION ==============

Synchronization coordinates access to shared
resources between threads.

Java provides the synchronized keyword.

Synchronized method:

synchronized void transaction(int amount) {
    balance += amount;
}

Only one thread at a time can execute
synchronized instance methods that acquire
the same object's monitor.

Other threads attempting to acquire that
monitor must wait until it becomes available.

Synchronization provides:

1. Mutual exclusion:
   Only one thread holds the same monitor lock
   at a given time.

2. Memory visibility:
   Properly synchronized updates become visible
   to other threads acquiring the same monitor.

================== 14. SYNCHRONIZED BLOCK ============

Instead of synchronizing an entire method,
we can synchronize only the critical section.

Syntax:

void transaction(int amount) {

    synchronized(this) {
        balance += amount;
    }
}

this refers to the current Account object.

Synchronized method:

synchronized void transaction(int amount) {
    balance += amount;
}

Both examples acquire the current object's monitor.

A synchronized block provides finer control over
which section of code is protected.

================== 15. OBJECT LOCK AND CLASS LOCK ===

Instance method synchronization:

synchronized void transaction() {
}

Acquires the lock of the current object.

Static method synchronization:

static synchronized void transaction() {
}

Acquires the lock associated with the Class object.

Equivalent class-level block:

synchronized(Account.class) {
    // Critical section
}

Different Account objects have different
instance monitor locks.

Our threads share the same Account object,
so they compete for the same lock.

IMPORTANT:
A synchronized method does not automatically
prevent calls to unsynchronized methods.

All accesses to the shared resource must follow
the appropriate synchronization strategy.

================== 16. SAFE TRANSACTION =============

synchronized void safeTransaction(int amount) {
    transaction(amount);
}

Although transaction() itself is not synchronized,
the calling thread holds the Account lock while
executing the entire safeTransaction() method.

This includes the nested transaction() call.

Both customer threads must use safeTransaction()
during the synchronized simulation.

================== 17. THREAD.YIELD() ================

Thread.yield();

Provides a hint to the thread scheduler that
the current thread is willing to yield execution.

In our assignment, it is placed between reading
and writing balance to increase the possibility
of overlapping operations.

It helps demonstrate race conditions.

However:

- It does not guarantee a context switch.
- It does not guarantee incorrect results.
- It does not release an acquired monitor lock.
- It is not required for a race condition to occur.

================== 18. THREAD.SLEEP() ================

Thread.sleep(1000);

Pauses the current thread for approximately
one second.

Syntax:

try {
    Thread.sleep(1000);
}
catch(InterruptedException e) {
    Thread.currentThread().interrupt();
}

sleep() may throw InterruptedException.

Difference:

sleep():
Pauses current thread for a specified period.

yield():
Hints that scheduler may execute another thread.

join():
Waits for another thread to terminate.

Neither sleep() nor yield() releases a monitor
lock held by the current thread.

================== 19. INTERRUPTEDEXCEPTION =========

join() and sleep() can throw
InterruptedException.

It is a checked exception.

It can be handled using try-catch:

try {
    t1.join();
}
catch(InterruptedException e) {
    Thread.currentThread().interrupt();
}

Or declared using throws:

static void simulate(boolean safe)
        throws InterruptedException {
}

Our main() also declares throws because
simulate() may propagate the exception.

================== 20. ATOMICITY AND VISIBILITY =====

Atomic operation:
An operation that behaves as one indivisible
action with respect to other threads.

balance += 10;

is not atomic.

It involves reading, calculating and writing.

Visibility:
Whether a thread can observe changes made
by another thread.

Synchronization provides both mutual exclusion
and appropriate memory visibility.

volatile keyword:

volatile int balance = 1000;

Provides visibility guarantees for reads
and writes of that variable.

However, volatile alone does not make
balance += amount atomic.

================== 21. ATOMICINTEGER ================

Alternative to synchronization for simple
atomic integer updates.

import java.util.concurrent.atomic.AtomicInteger;

AtomicInteger balance = new AtomicInteger(1000);

Deposit:

balance.addAndGet(10);

Withdraw:

balance.addAndGet(-10);

Read:

balance.get();

AtomicInteger provides atomic operations
without requiring an explicit synchronized
method for each simple update.

However, compound logic such as checking
balance and then withdrawing may require
additional coordination.

Our assignment uses synchronized because
it explicitly requires synchronization.

================== 22. DEADLOCK =====================

Deadlock occurs when threads wait indefinitely
for resources held by one another.

Example:

Thread 1 holds Lock A and waits for Lock B.
Thread 2 holds Lock B and waits for Lock A.

Neither thread can proceed.

Prevention:
- Acquire multiple locks in a consistent order.
- Avoid unnecessary nested locking.
- Keep critical sections small.

Our simple simulator uses one Account monitor
and does not introduce a circular lock dependency.

================== 23. STARVATION AND LIVELOCK ======

Starvation:
A thread repeatedly fails to get sufficient
access to CPU time or required resources.

Livelock:
Threads remain active and respond to each other
but fail to make useful progress.

Deadlock:
Threads are stuck waiting indefinitely.

Java synchronized locks do not guarantee
fair acquisition order.

================== 24. PROGRAM WORKING ==============

simulate(false):

1. Create Account with balance 1000.
2. Create deposit thread t1.
3. Create withdrawal thread t2.
4. Each thread performs 1000 transactions.
5. Both call unsynchronized transaction().
6. Start both threads.
7. Wait for both using join().
8. Print final balance.

simulate(true):

1. Create a new Account with balance 1000.
2. Create the same two customer threads.
3. Both call synchronized safeTransaction().
4. Only one protected transaction executes
   at a time on the shared account.
5. Wait for both threads.
6. Print final balance.

Creating a fresh Account for each simulation
ensures both tests start with the same balance.

================== 25. EXPECTED RESULT ==============

Initial balance: 1000

Thread 1:
1000 deposits of 10 = +10000

Thread 2:
1000 withdrawals of 10 = -10000

Expected final balance:

1000 + 10000 - 10000 = 1000

Without synchronization:
Final balance is unpredictable because updates
may be lost.

With synchronization:
Final balance is 1000, assuming all
transactions complete normally.

The unsynchronized result may sometimes
also equal 1000 by chance.

================== 26. REAL BANKING VALIDATION ======

Our simulation allows negative balances to
keep the concurrency demonstration simple.

A more realistic implementation:

synchronized void deposit(int amount) {
    if(amount > 0)
        balance += amount;
}

synchronized void withdraw(int amount) {
    if(amount > 0 && balance >= amount)
        balance -= amount;
    else
        System.out.println("Insufficient balance");
}

IMPORTANT:

Balance checking and withdrawal must happen
inside the same synchronized operation.

Otherwise, two threads may both observe
sufficient funds and withdraw simultaneously.

With insufficient-balance validation, some
withdrawals may fail depending on execution
order, so the expected simulation result changes.

================== 27. TIME COMPLEXITY ==============

Let n = transactions performed by each thread.

Deposit:      O(1)
Withdrawal:   O(1)
Total work:   O(n)
Shared data:  O(1)

Synchronization introduces waiting and locking
overhead but protects correctness.

Multithreading does not automatically improve
performance when threads frequently compete
for the same shared resource.

================== 28. VIVA QUESTIONS ===============

Q. What is a thread?
An independent path of execution within a process.

Q. What is multithreading?
Concurrent execution of multiple threads.

Q. How can threads be created in Java?
Extend Thread, implement Runnable or provide
a Runnable lambda to a Thread object.

Q. Difference between start() and run()?
start() starts a new thread.
Direct run() executes on the current thread.

Q. What is join()?
Waits for another thread to terminate.

Q. What is a race condition?
Incorrect or unpredictable behavior caused by
the ordering of concurrent operations.

Q. What is a critical section?
Code accessing a shared resource that requires
controlled execution.

Q. What is synchronization?
A mechanism for coordinating thread access
to shared resources.

Q. What is thread safety?
Correct behavior when accessed concurrently
by multiple threads.

Q. What is mutual exclusion?
Allowing only one thread at a time to hold
a particular lock.

Q. What is a monitor lock?
An intrinsic Java lock associated with an object.

Q. What does synchronized(this) mean?
Acquire the monitor of the current object.

Q. Can synchronized methods be static?
Yes. They acquire the Class object's monitor.

Q. Can two threads execute synchronized methods
on different Account objects simultaneously?
Yes, because the objects have different locks.

Q. Does synchronization stop all other threads?
No. It restricts threads attempting to acquire
the same monitor.

Q. What is a lost update?
One thread overwrites another thread's update.

Q. Is balance++ atomic?
No. It is a read-modify-write operation.

Q. What is volatile?
A keyword providing memory visibility guarantees
for variable accesses.

Q. Can volatile alone prevent lost updates?
No, not for compound read-modify-write operations.

Q. What is AtomicInteger?
A class providing atomic integer operations.

Q. Difference between sleep() and join()?
sleep() pauses current thread for a duration.
join() waits for another thread to finish.

Q. Does sleep() release a lock?
No.

Q. What is yield()?
A scheduling hint that the current thread
is willing to yield execution.

Q. What is deadlock?
Threads waiting indefinitely for one another's
resources.

Q. What is context switching?
Switching execution from one thread or
process to another.

Q. Why can the unsynchronized balance differ
on every execution?
Thread scheduling and operation interleaving
are not deterministic.

Q. Why is the synchronized balance correct?
Each complete balance update is protected
by the same Account lock.

Q. Is Runnable a functional interface?
Yes. It has one abstract method, run().

Q. What is the main thread?
The thread that initially executes main().

Q. Difference between concurrency and parallelism?
Concurrency means overlapping task progress.
Parallelism means simultaneous execution.

================== 29. COMMON MISTAKES ==============

1. Calling run() instead of start().
2. Forgetting join() before printing balance.
3. Creating separate Account objects for threads.
4. Assuming balance += amount is atomic.
5. Assuming volatile guarantees atomicity.
6. Synchronizing on different objects.
7. Forgetting InterruptedException handling.
8. Starting the same Thread object twice.
9. Assuming yield() guarantees a context switch.
10. Expecting a race condition on every run.
11. Protecting only the write instead of the
    complete read-modify-write operation.

================== 30. LIMITATIONS ==================

- Simulates only two customer threads.
- Transactions are predefined.
- Uses integer balance for simplicity.
- Allows negative balance to demonstrate races.
- No customer authentication or transaction logs.
- Unsynchronized failure is not guaranteed.
- Not suitable for real banking applications.

================== 31. EXECUTION ====================

Filename:
ass9.java

Compile:
javac ass9.java

Run:
java ass9

Requires Java 8 or later due to lambda expressions.

No external dependencies required.

====================================================
                 END OF ASSIGNMENT 9
====================================================
*/
