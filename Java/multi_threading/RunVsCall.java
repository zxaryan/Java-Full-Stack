import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class RunVsCall {

    public static void main(String[] args) throws InterruptedException, ExecutionException {

        ExecutorService executorService =
                Executors.newFixedThreadPool(2);

        executorService.submit(() ->
                System.out.println("Runnable " +
                        Thread.currentThread().getName())
        );

        Future<Integer> future = executorService.submit(() -> {
            System.out.println("Callable " +
                    Thread.currentThread().getName());
            return 100;
        });
        System.out.println(future.get());

        executorService.shutdown();
    }
}