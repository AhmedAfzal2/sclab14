import java.util.Random;

public class Task4 {
    public static void task4() throws InterruptedException {

        BankAccount account = new BankAccount();

        Thread c1 = new Client(account, "c1");
        Thread c2 = new Client(account, "c2");
        Thread c3 = new Client(account, "c3");

        c1.start();
        c2.start();
        c3.start();

        c1.join();
        c2.join();
        c3.join();

        System.out.println("\nFinal Account Balance: " + account.getBalance());
    }
}

class Client extends Thread {
    private BankAccount account;
    private Random random = new Random();

    public Client(BankAccount account, String name) {
        super(name);
        this.account = account;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            int amount = random.nextInt(200) + 1;

            if (random.nextBoolean()) {
                System.out.println("Client " + getName() + " deposited " + amount);
                account.deposit(amount);
            } else {
                System.out.println("Client " + getName() + " withdrew " + amount);
                account.withdraw(amount);
            }
        }
    }
}

class BankAccount {
    private int balance = 1000;

    public synchronized void deposit(int amount) {
        balance += amount;
    }

    public synchronized boolean withdraw(int amount) {
        if (balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public synchronized int getBalance() {
        return balance;
    }
}
