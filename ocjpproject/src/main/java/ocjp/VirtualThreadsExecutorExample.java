package ocjp;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class VirtualThreadsExecutorExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {

			List<Future<String>> futures = IntStream.range(1, 10000)
													.mapToObj(i -> executor.submit(() -> {
													Thread.sleep(1000);
													return "Task " + i + " completed by " + Thread.currentThread();
													}))
													.collect(Collectors.toList());
			System.out.println("All tasks submitted.");
			for (Future<String> future : futures) {
				try {
					System.out.println(future.get());
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}

	}

}
