import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Task3 {
    public static void task3() throws InterruptedException {

        List<String> sharedList = new CopyOnWriteArrayList<>();

        Thread t1 = new ListWorker(sharedList);
        Thread t2 = new ListWorker(sharedList);
        Thread t3 = new ListWorker(sharedList);

        t1.setName("t1");
        t2.setName("t2");
        t3.setName("t3");

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();

        System.out.println("\nFinal List Contents:");
        System.out.println(sharedList);
    }
}

class ListWorker extends Thread {
    private final List<String> sharedList;

    public ListWorker(List<String> sharedList) {
        this.sharedList = sharedList;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            sharedList.add(Thread.currentThread().getName() + "-Item" + i);
        }

        for (String item : sharedList) {
            System.out.println(Thread.currentThread().getName() + " reads: " + item);
        }
    }
}