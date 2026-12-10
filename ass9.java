public class ass9 {
    static class BankAccount {
        int balance = 1000;
        void deposit(int amount) {
            int old = balance;
            Thread.yield();
            balance = old + amount;
        }
        void withdraw(int amount) {
            int old = balance;
            if (old >= amount) {
                Thread.yield();
                balance = old - amount;
            }
        }
        synchronized void safeDeposit(int amount) { deposit(amount); }
        synchronized void safeWithdraw(int amount) { withdraw(amount); }
    }
    static void simulate(boolean safe) throws InterruptedException {
        BankAccount account = new BankAccount();
        Thread[] customers = new Thread[4];
        for (int i = 0; i < customers.length; i++) {
            customers[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    if (safe) { account.safeDeposit(10); account.safeWithdraw(10); }
                    else { account.deposit(10); account.withdraw(10); }
                }
            });
            customers[i].start();
        }
        for (Thread t : customers) t.join();
        System.out.println((safe ? "With" : "Without") + " synchronization: " + account.balance);
    }
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Expected balance: 1000");
        simulate(false);
        simulate(true);
    }
}

/*
ASSIGNMENT 9 - BANKING SIMULATOR USING MULTITHREADING
Run: javac ass9.java && java ass9
1. All four customer threads share the SAME BankAccount object in each simulation.
2. Each customer deposits and withdraws Rs 10 a thousand times.
3. Without synchronization, reading and writing balance can interleave (race condition).
4. Thread.yield() hints to the scheduler and increases chances of observing a race;
   it is not a lock and does not guarantee an incorrect result.
5. synchronized methods lock the same account object, protecting the whole update.
6. start() runs a thread; join() waits for it to finish before printing the balance.
7. Both simulations start at 1000. Safe result is always 1000; unsafe can vary.
   Repeat the program if the unsafe result happens to equal the expected result.
*/
