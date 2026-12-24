import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecuterServiceDemo {

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(4);

        for (int i = 1; i <= 100; i++) {
            executorService.execute(()->
            System.out.println("tasks are executing : " +Thread.currentThread().getName())
            );

        }
    }
    
}
