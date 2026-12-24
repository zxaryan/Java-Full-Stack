package multi_threading;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CFutute {
    public static void main(String[] args) throws ExecutionException {
        CompletableFuture.supplyAsync( ()->{
            System.out.println("Hello");
            return "Aryan";
        }).thenAccept(name->System.out.println("welcome, "+ name));

        CompletableFuture<String> cp1 = CompletableFuture.supplyAsync(()->{
            System.out.println("name: ");
            return "Aryan";
        });

        CompletableFuture<Integer> cp2 = CompletableFuture.supplyAsync(()->{
            System.out.println("name: ");
            return 24;
        });

        cp1.thenCombine(cp2, (a,b)->{
            return "Name: " +a+"Age: " +b;
        }).thenAccept(result-> System.out.println(result));
    }
}
