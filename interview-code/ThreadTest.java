import java.util.concurrent.CompletableFuture;

public class ThreadTest {

    public static void main(String[] args) {
        Thread myThread = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                System.out.println(i);
            }
        });

        Thread myThread2 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 100; i++) {
                    System.out.println(i);
                }

            }
        });

        Thread myThread3 = new Thread(new Thread() {
            @Override
            public void run() {
                for (int i = 0; i < 100; i++) {
                    System.out.println(i);
                }
            }
        });

        CompletableFuture.runAsync(()->{
            System.out.println("Hola");
        });
        myThread.start();
        myThread2.start();
        myThread3.start();
    }
}
