import java.util.*;
import java.util.concurrent.*;
import java.time.LocalDateTime;

public class ass10 {
    static class Bid {
        String bidder;
        int amount;
        LocalDateTime time;
        Bid(String b, int a) { bidder=b; amount=a; time=LocalDateTime.now(); }
    }
    static class Auction {
        List<Bid> bids = Collections.synchronizedList(new ArrayList<Bid>());
        Bid winner;
        void placeBid(String name, int amount) {
            synchronized (bids) {
                Bid b = new Bid(name, amount);
                bids.add(b);
                if (winner == null || b.amount > winner.amount) winner = b;
                System.out.println(b.time + " | " + b.bidder + " bids " + b.amount
                    + " | Leading: " + winner.bidder + " " + winner.amount);
            }
        }
        void result() {
            synchronized (bids) {
                if (winner != null) System.out.println("Winner: " + winner.bidder + " Rs " + winner.amount);
            }
        }
    }
    public static void main(String[] args) throws InterruptedException {
        Auction a = new Auction();
        ExecutorService pool = Executors.newFixedThreadPool(3);
        pool.submit(() -> a.placeBid("Ana", 1000));
        pool.submit(() -> a.placeBid("Ben", 1500));
        pool.submit(() -> a.placeBid("Sam", 1200));
        pool.submit(() -> a.placeBid("Ria", 2000));
        pool.shutdown();
        if (pool.awaitTermination(1, TimeUnit.MINUTES)) a.result();
        else { pool.shutdownNow(); System.out.println("Auction timed out"); }
    }
}

/*
ASSIGNMENT 10 - REAL-TIME AUCTION USING MODERN CONCURRENCY
Run: javac ass10.java && java ass10
1. Bid stores bidder, amount and timestamp using LocalDateTime.now().
2. ExecutorService creates a pool of three worker threads. submit schedules each bid.
3. synchronizedList is a thread-safe collection. synchronized(bids) additionally
   protects the compound action of adding a bid, changing the winner and logging.
4. The winner is updated dynamically after each bid. Equal bids keep the first processed.
5. Each bid is logged with timestamp, bidder, amount and current leading bidder.
6. shutdown stops new tasks; awaitTermination waits for submitted tasks to finish.
7. Execution order may vary, but Ria wins with 2000 in the sample.
8. Fixed thread pool works on Java 8+, unlike virtual threads (Java 21+).
*/
