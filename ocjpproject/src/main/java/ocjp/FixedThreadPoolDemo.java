package ocjp;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class FixedThreadPoolDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//ExecutorService executor = Executors.newFixedThreadPool(3);
		ExecutorService executor = Executors.newCachedThreadPool();
		
		for (int i = 1; i <= 100; i++) {
			final int taskId = i;
			executor.submit(() -> {
				System.out.println("Task " + taskId + " is started by " + Thread.currentThread().getName());
				try {
					TimeUnit.SECONDS.sleep(2);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					Thread.currentThread().interrupt();

				}
				System.out.println("Task " + taskId + " is completed by " + Thread.currentThread().getName());
			});

		}
		executor.shutdown();
		try {
			if (!executor.awaitTermination(20, TimeUnit.SECONDS)) {
				executor.shutdown();
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("All tasks are completed.");

	}

}
