package ocjp;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class WaitingForAllTasksExample {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		// TODO Auto-generated method stub
		
		CompletableFuture<String> f1  = CompletableFuture.supplyAsync(() -> "Task-1");
		CompletableFuture<String> f2  = CompletableFuture.supplyAsync(() -> "Task-2");
		CompletableFuture<String> f3  = CompletableFuture.supplyAsync(() -> "Task-3");
		
		
		CompletableFuture<String> f4  = CompletableFuture.supplyAsync(() -> { sleep(1000);return "Task-1"; });
		CompletableFuture<String> f5  = CompletableFuture.supplyAsync(() -> { sleep(2000);return "Task-2"; });
		CompletableFuture<String> f6  = CompletableFuture.supplyAsync(() -> { sleep(500);return "Task-3"; });
		CompletableFuture<Object> any = CompletableFuture.anyOf(f4, f5, f6);
		System.out.println("First completed task is "+any.get());
		CompletableFuture<Void> all = CompletableFuture.allOf(f1, f2, f3);
		all.join();
		
		System.out.println("All tasks are completed.");

	}
	
	private static void sleep(int ms) {
		try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
	}

}
