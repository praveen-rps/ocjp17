package ocjp;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableandFutureExample {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		// TODO Auto-generated method stub
		
		ExecutorService executor = Executors.newSingleThreadExecutor();
		
		Callable<Integer> task = () -> {
			int sum = 0;;
			for (int i = 1; i <= 10; i++) {
				sum += i;
			}
			
			return sum;
		};
		
		Future<Integer> future = executor.submit(task);
		
		System.out.println("Result from future after processing call method is "+future.get());
		
		executor.shutdown();

	}

}
