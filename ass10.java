
import java.util.*;
import java.util.concurrent.*;
import java.time.LocalDateTime;

public class ass10 {

    static class Auction {

        List<String> bids = Collections.synchronizedList(
            new ArrayList<>());

        int highest = 0;
        String winner = "";

        synchronized void bid(String name, int amount) {

            String log = LocalDateTime.now() +
                         " " + name + " " + amount;

            bids.add(log);
            System.out.println(log);

            if(amount > highest) {
                highest = amount;
                winner = name;
            }

            System.out.println("Current winner: " +
                               winner + " " + highest);
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        Auction a = new Auction();

        ExecutorService ex = Executors.newFixedThreadPool(3);

        ex.submit(() -> a.bid("Amit", 1000));
        ex.submit(() -> a.bid("Rahul", 1500));
        ex.submit(() -> a.bid("Yash", 2000));
        ex.submit(() -> a.bid("Neha", 1800));
        ex.submit(() -> a.bid("Riya", 2500));

        ex.shutdown();
        ex.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println("\n--- BID HISTORY ---");

        for(String b : a.bids)
            System.out.println(b);

        System.out.println("\nFinal winner: " +
                           a.winner + " " + a.highest);
    }
}

































































































































































































































































































































/*
====================================================
   ASSIGNMENT 10 - REAL-TIME AUCTION PROCESSING
====================================================

AIM:
Implement a concurrent auction system using modern
Java concurrency features to process multiple bids,
maintain thread-safe bid history, dynamically
identify the winner and log timestamped bids.

================== 1. CONCURRENCY ==================

Concurrency:
Multiple tasks make progress during overlapping
periods of time.

Parallelism:
Multiple tasks execute simultaneously.

Multithreading:
Using multiple threads within a single process.

Traditional multithreading:

Thread t = new Thread(() -> {
    System.out.println("Task");
});

t.start();

Modern concurrency uses higher-level APIs to
simplify thread creation, scheduling and management.

Import:

import java.util.concurrent.*;

================== 2. THREAD POOL ==================

A thread pool is a group of reusable worker threads
that execute submitted tasks.

Without thread pool:
Create and manage threads manually for every task.

With thread pool:
Submit tasks to an executor, which manages threads.

Advantages:
- Reuses worker threads.
- Reduces thread creation overhead.
- Controls the number of active worker threads.
- Manages task scheduling.
- Simplifies concurrent programming.

Example:

3 worker threads and 5 tasks.

Up to 3 tasks execute concurrently.
Remaining tasks wait in the task queue.

When a worker finishes, it can execute another task.

================== 3. EXECUTOR FRAMEWORK ===========

Introduced in Java 5.

The Executor Framework separates task submission
from thread management.

Important interfaces/classes:

Executor:
Basic interface for executing Runnable tasks.

ExecutorService:
Extends Executor and provides task submission,
shutdown and result-management methods.

Executors:
Utility class for creating executor services.

Future:
Represents the result of an asynchronous task.

Callable:
Represents a task that can return a result.

================== 4. EXECUTORSERVICE ==============

Syntax:

ExecutorService ex =
    Executors.newFixedThreadPool(3);

Creates an executor with a fixed maximum of
3 worker threads.

Submit a task:

ex.submit(() -> {
    System.out.println("Running");
});

The executor schedules the task on an
available worker thread.

Unlike Thread.start(), we do not manually
manage individual worker threads.

================== 5. TYPES OF THREAD POOLS =========

A. Fixed Thread Pool:

ExecutorService ex =
    Executors.newFixedThreadPool(3);

Uses a fixed number of worker threads.
Additional tasks wait in a queue.

B. Single Thread Executor:

ExecutorService ex =
    Executors.newSingleThreadExecutor();

Uses one worker thread.
Tasks execute sequentially.

C. Cached Thread Pool:

ExecutorService ex =
    Executors.newCachedThreadPool();

Creates threads as needed and reuses available
threads. Can create many threads under load.

D. Scheduled Thread Pool:

ScheduledExecutorService ex =
    Executors.newScheduledThreadPool(2);

Used for delayed or periodic tasks.

Example:

ex.schedule(() -> System.out.println("Hello"),
            5, TimeUnit.SECONDS);

E. Virtual Thread Per Task Executor:

ExecutorService ex =
    Executors.newVirtualThreadPerTaskExecutor();

Creates a virtual thread for each task.
Requires Java 21 or later.

Our assignment uses a fixed thread pool.

================== 6. RUNNABLE AND CALLABLE =========

Runnable:
A functional interface representing a task
that does not return a result.

Method:

void run();

Example:

Runnable r = () -> System.out.println("Hello");

ex.submit(r);

Callable:
A functional interface representing a task
that returns a result.

Method:

V call() throws Exception;

Example:

Callable<Integer> c = () -> 10 + 20;

Future<Integer> f = ex.submit(c);

System.out.println(f.get());

Output: 30

Runnable:
- Uses run().
- Does not return a result.
- Cannot declare checked exceptions in run().

Callable:
- Uses call().
- Returns a result.
- Can declare checked exceptions.

Our auction uses Runnable tasks because bid()
does not need to return a result.

================== 7. SUBMIT VS EXECUTE =============

execute():

ex.execute(() -> System.out.println("Task"));

Accepts Runnable.
Does not return a Future.

submit():

Future<?> f = ex.submit(
    () -> System.out.println("Task"));

Accepts Runnable or Callable.
Returns a Future representing the task.

submit() allows task completion, cancellation
and exceptions to be inspected through Future.

Our program uses submit().

================== 8. FUTURE ========================

Future represents a result that may become
available after a task finishes.

Example:

Future<Integer> f = ex.submit(() -> 100);

int result = f.get();

Important methods:

f.get();
Waits for completion and retrieves result.

f.isDone();
Checks whether task has completed.

f.cancel(true);
Attempts to cancel the task and may interrupt
a running task.

f.isCancelled();
Checks whether task was cancelled.

get() may throw:
InterruptedException
ExecutionException

A Future returned from a Runnable task
normally returns null from get() on success.

================== 9. SHUTDOWN ======================

ex.shutdown();

Stops accepting new tasks.

Already submitted tasks are allowed to finish.

shutdown() does not wait for all tasks to finish.

shutdownNow():

ex.shutdownNow();

Attempts to interrupt running tasks and returns
tasks that were waiting and did not start.

It does not guarantee immediate termination.

Always shut down the executor when it is
no longer required.

================== 10. AWAITTERMINATION =============

ex.awaitTermination(1, TimeUnit.MINUTES);

Makes the current thread wait until:
- Executor terminates, or
- Specified timeout expires, or
- Current thread is interrupted.

Returns boolean:

true  -> Executor terminated.
false -> Timeout expired before termination.

Typical syntax:

ex.shutdown();

if(!ex.awaitTermination(1, TimeUnit.MINUTES)) {
    ex.shutdownNow();
}

Our short implementation assumes that the
five small tasks finish within one minute.

A more robust program would check the return
value before reading the final results.

Difference:

Thread.join():
Waits for an individual thread.

awaitTermination():
Waits for executor termination.

================== 11. TIMEUNIT =====================

TimeUnit is an enum representing time units.

Examples:

TimeUnit.SECONDS
TimeUnit.MILLISECONDS
TimeUnit.MINUTES
TimeUnit.HOURS
TimeUnit.DAYS

ex.awaitTermination(5, TimeUnit.SECONDS);

Waits for up to 5 seconds.

TimeUnit.SECONDS.sleep(2);

Pauses the current thread for approximately
2 seconds.

================== 12. SHARED AUCTION OBJECT ========

static class Auction {
    int highest = 0;
    String winner = "";
}

Auction a = new Auction();

All bidder tasks access the same Auction object.

ex.submit(() -> a.bid("Amit", 1000));
ex.submit(() -> a.bid("Rahul", 1500));

Both tasks use the same reference a.

Shared resources:
- highest
- winner
- bids collection

Concurrent access must be controlled to
maintain consistent auction results.

================== 13. RACE CONDITION ==============

A race condition occurs when correctness depends
on unpredictable timing of concurrent operations.

Example:

Current highest = 1000

Bidder A bids 2000.
Bidder B bids 1500.

Both threads read highest = 1000.

Both find their bids greater than 1000.

A updates highest to 2000.
B updates highest to 1500.

Incorrect result:
Highest = 1500

The higher bid has been overwritten.

Synchronization prevents this type of race.

================== 14. SYNCHRONIZATION ==============

Syntax:

synchronized void bid(String name, int amount) {

    if(amount > highest) {
        highest = amount;
        winner = name;
    }
}

The synchronized method acquires the current
Auction object's monitor lock.

Only one thread at a time can execute this
protected method on the same Auction object.

Both comparison and update must be protected.

Updating highest and winner together ensures
that the winning name corresponds to the
correct winning amount.

Alternative synchronized block:

void bid(String name, int amount) {
    synchronized(this) {
        if(amount > highest) {
            highest = amount;
            winner = name;
        }
    }
}

================== 15. CRITICAL SECTION =============

A critical section accesses shared resources
and requires controlled concurrent execution.

In this assignment:

if(amount > highest) {
    highest = amount;
    winner = name;
}

This entire check-and-update operation must
execute atomically with respect to other bids.

Protecting only the assignments is not enough
because the comparison could use an old value.

================== 16. THREAD-SAFE COLLECTIONS ======

Normal ArrayList is not thread-safe.

Multiple threads modifying an ArrayList without
coordination may cause incorrect results.

Thread-safe alternatives:

1. Collections.synchronizedList()
2. CopyOnWriteArrayList
3. ConcurrentLinkedQueue
4. ConcurrentHashMap

Our program uses:

List<String> bids =
    Collections.synchronizedList(new ArrayList<>());

This wraps an ArrayList with synchronized
collection operations.

Add bid:

bids.add(log);

Individual list operations are synchronized.

When iterating while other threads may modify
the list, external synchronization is required.

Example:

synchronized(bids) {
    for(String b : bids)
        System.out.println(b);
}

Our main program reads the history after
the executor is expected to have terminated.

Because bid() is already synchronized, its
list additions are also protected by the
Auction lock. The synchronized list additionally
demonstrates a thread-safe collection explicitly.

================== 17. CONCURRENT COLLECTIONS =======

ConcurrentLinkedQueue:

Queue<String> q = new ConcurrentLinkedQueue<>();

q.add("Bid 1000");
q.offer("Bid 2000");

Thread-safe queue supporting concurrent access.

ConcurrentHashMap:

Map<String, Integer> map =
    new ConcurrentHashMap<>();

map.put("Amit", 1000);
map.put("Rahul", 1500);

Thread-safe Map supporting concurrent operations.

CopyOnWriteArrayList:

List<String> list = new CopyOnWriteArrayList<>();

Creates a new backing array for mutations.

Useful when reads are frequent and writes
are relatively infrequent.

A thread-safe collection does not automatically
make separate variables such as highest and
winner thread-safe.

================== 18. TIMESTAMPS ===================

Import:

import java.time.LocalDateTime;

Current local date and time:

LocalDateTime.now();

Example output:

2026-12-11T06:15:10.123

Timestamped bid:

String log = LocalDateTime.now() +
             " " + name + " " + amount;

Example:

2026-12-11T06:15:10.123 Amit 1000

The timestamp records when the bid is processed
inside the synchronized method.

It does not necessarily represent the exact
time when the task was submitted.

================== 19. DATE AND TIME FORMATTING =====

Optional formatting:

import java.time.format.DateTimeFormatter;

DateTimeFormatter f =
    DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

String time = LocalDateTime.now().format(f);

Example:

11-12-2026 06:15:10

Formatting symbols:

dd   -> Day
MM   -> Month
yyyy -> Year
HH   -> Hour (24-hour format)
mm   -> Minute
ss   -> Second

LocalDateTime:
Date and time without time-zone information.

LocalDate:
Only date.

LocalTime:
Only time.

Instant:
Represents a point on the global timeline,
useful for distributed auction systems.

================== 20. WINNER LOGIC =================

Initially:

int highest = 0;
String winner = "";

For every incoming bid:

if(amount > highest) {
    highest = amount;
    winner = name;
}

If the new bid is higher:
Update the highest amount and winner.

Otherwise:
Record the bid but retain the existing winner.

For equal bid amounts, the first processed
highest bid remains the winner.

This implementation assumes positive bids.

================== 21. VIRTUAL THREADS ==============

Virtual threads became a standard Java feature
in Java 21.

They are lightweight threads managed by the JVM.

Traditional platform threads are generally
mapped to operating system threads.

Virtual threads allow applications to handle
large numbers of concurrent tasks efficiently,
particularly tasks that spend time waiting
for input/output.

Create a virtual thread:

Thread t = Thread.startVirtualThread(() -> {
    System.out.println("Virtual thread");
});

t.join();

Virtual thread executor:

ExecutorService ex =
    Executors.newVirtualThreadPerTaskExecutor();

ex.submit(() -> a.bid("Amit", 1000));
ex.submit(() -> a.bid("Rahul", 1500));

ex.shutdown();
ex.awaitTermination(1, TimeUnit.MINUTES);

Virtual threads do not eliminate race conditions.

Shared resources still require synchronization
or other thread-safety mechanisms.

They are not automatically faster for CPU-bound
calculations.

Our fixed thread pool approach is compatible
with Java 8 and later.

================== 22. PLATFORM VS VIRTUAL THREAD ===

Platform Thread:
- Generally associated with an OS thread.
- Higher per-thread resource overhead.
- Thread pools commonly used for reuse.

Virtual Thread:
- Managed primarily by JVM scheduling.
- Lightweight.
- Suitable for many concurrent blocking tasks.
- Usually created per task instead of pooled.

Both support normal Thread operations
and require proper shared-resource management.

================== 23. PROGRAM WORKING ==============

1. Define Auction class.
2. Initialize highest bid and winner.
3. Create synchronized bid history collection.
4. Define synchronized bid() method.
5. Generate timestamp for each processed bid.
6. Store bid in the collection.
7. Compare amount with current highest bid.
8. Update winner if amount is higher.
9. Create ExecutorService with 3 workers.
10. Submit 5 bidder tasks.
11. Shut down executor.
12. Wait for task completion.
13. Display bid history.
14. Display final winner.

================== 24. DRY RUN ======================

Example processing order:

Bidder   Amount   Highest   Winner
Amit     1000     1000      Amit
Rahul    1500     1500      Rahul
Yash     2000     2000      Yash
Neha     1800     2000      Yash
Riya     2500     2500      Riya

Final result:

Winner = Riya
Highest bid = 2500

Actual processing order depends on thread
scheduling and lock acquisition.

The maximum remains 2500 regardless of order,
assuming all tasks complete normally.

================== 25. TIME COMPLEXITY ==============

n = Number of bids

Process one bid:
O(1) amortized, ignoring variable-length logs
and thread scheduling overhead.

Process all bids:
O(n) total work.

Display bid history:
O(n)

Bid history storage:
O(n) for bounded-length records.

Winner variables:
O(1)

No sorting is required to find the highest bid.

Synchronization may introduce waiting time.

================== 26. VIVA QUESTIONS ===============

Q. What is an ExecutorService?
An interface for managing concurrent tasks,
task execution and executor lifecycle.

Q. What is a thread pool?
A group of reusable worker threads.

Q. Why use a thread pool?
To reduce repeated thread creation and manage
concurrent tasks efficiently.

Q. What is Executors?
A utility class providing factory methods
for executor services.

Q. What is newFixedThreadPool(3)?
Creates an executor with up to three workers.

Q. What happens when five tasks are submitted
to a pool of three threads?
Up to three tasks execute concurrently.
Additional tasks wait until workers are available.

Q. Difference between submit() and execute()?
submit() returns a Future.
execute() does not return a Future.

Q. Difference between Runnable and Callable?
Runnable does not return a result.
Callable returns a result and may throw
checked exceptions.

Q. What is Future?
A representation of an asynchronous task result.

Q. What is shutdown()?
Stops accepting new tasks while allowing
previously submitted tasks to finish.

Q. Difference between shutdown and shutdownNow?
shutdown allows queued tasks to finish.
shutdownNow attempts to stop active tasks
and returns tasks that did not start.

Q. What is awaitTermination()?
Waits for executor termination up to a timeout.

Q. Difference between join and awaitTermination?
join waits for one thread.
awaitTermination waits for an executor.

Q. What is a thread-safe collection?
A collection supporting concurrent access
according to its thread-safety guarantees.

Q. Is ArrayList thread-safe?
No.

Q. How do you create a synchronized ArrayList?

List<String> list =
    Collections.synchronizedList(new ArrayList<>());

Q. What is ConcurrentHashMap?
A Map designed for safe concurrent access.

Q. What is ConcurrentLinkedQueue?
A thread-safe queue suitable for concurrent tasks.

Q. Why synchronize bid()?
To prevent race conditions when comparing and
updating the highest bid and winner.

Q. Is synchronizedList enough to protect winner?
No. It protects list operations, not separate
auction variables.

Q. What is LocalDateTime.now()?
Returns the current local date and time.

Q. What is a timestamp?
A value recording the time of an event.

Q. What are virtual threads?
Lightweight JVM-managed threads standardized
in Java 21.

Q. Are virtual threads automatically thread-safe?
No. Shared data still requires coordination.

Q. Can the execution order change?
Yes. Thread scheduling is not deterministic.

Q. Why does the final winner remain correct?
Synchronization protects the complete
check-and-update operation.

Q. What happens when two bids have equal amounts?
The first processed highest bid is retained.

Q. Difference between Assignment 9 and 10?

Assignment 9:
Manual Thread creation, shared bank account,
race condition and synchronization.

Assignment 10:
ExecutorService, thread pools, concurrent
collections, timestamps and shared winner logic.

================== 27. COMMON MISTAKES ==============

1. Forgetting import java.util.concurrent.*;
2. Creating an independent Auction per bidder.
3. Forgetting synchronization in bid().
4. Using a normal ArrayList without protection.
5. Forgetting executor.shutdown().
6. Printing final winner before tasks finish.
7. Assuming shutdown() waits for completion.
8. Ignoring the awaitTermination() timeout.
9. Assuming thread execution follows input order.
10. Assuming virtual threads prevent race conditions.
11. Updating highest and winner independently.
12. Using virtual-thread APIs on older Java versions.

================== 28. LIMITATIONS ==================

- Uses predefined bidder names and amounts.
- Does not validate negative bid amounts.
- No auction closing time or authentication.
- Bid history is stored only in memory.
- All bids are logged, including losing bids.
- Does not check the executor timeout result.
- Does not inspect task exceptions using Future.
- Demonstrates concurrency, not a production
  real-time auction service.

================== 29. EXECUTION ====================

Filename:
ass10.java

Compile:
javac ass10.java

Run:
java ass10

Check Java version:
java -version

Fixed thread pool version:
Java 8 or later.

Virtual thread version:
Java 21 or later.

No external dependencies required.

====================================================
                 END OF ASSIGNMENT 10
====================================================
*/
