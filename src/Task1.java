public class Task1 {
    public static void task1() {
        Thread t1 = new NumberThread();
        Thread t2 = new Thread(new SquareRunnable());

        t1.start();
        t2.start();
    }
}

class NumberThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
        }
    }
}

class SquareRunnable implements Runnable {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println(i * i);
        }
    }
}
