package ocjp;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompleteableFutureExample {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		// TODO Auto-generated method stub
		CompletableFuture<Integer> future3 = CompletableFuture.supplyAsync(()->100);
		CompletableFuture<Integer> future4 = CompletableFuture.supplyAsync(()->200);
		
		CompletableFuture<Integer> combinedFuture = future3.thenCombine(future4, (result1, result2) -> result1 + result2);
		
		System.out.println("Combined Result: " + combinedFuture.get());
		
		CompletableFuture<Integer> future = 
				
				CompletableFuture.supplyAsync(() -> {
					int sum = 0;
					for (int i = 1; i <= 10; i++) {
						sum += i;
					}
					return sum;
				});
		
		Integer result = future.get();
		System.out.println("Result before chaining: " + result);
		CompletableFuture<Integer> transformed = future.thenApply(result1 -> result1 * 2);
		
		System.out.println("Transformed result: " + transformed.get());
		
		CompletableFuture errorFuture = CompletableFuture.supplyAsync(() -> {
			if (false) {
				throw new RuntimeException("Something went wrong!");
			}
			return 42;
		}).exceptionally(ex -> {
			System.out.println("Exception occurred: " + ex.getMessage());
			return -1;
		});
		
		System.out.println("Error Future Result: " + errorFuture.get());
	}

}
