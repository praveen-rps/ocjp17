package ocjp;

class Counter2 {
	int count = 0;

	public void increment() {

		synchronized (this) {
			count++;
		}
	}

	public int getCount() {
		synchronized (this) {
			return count;
		}
	}

}

class Counter1 {
	int count = 0;

	public synchronized void increment() {
		count++;
	}

	public synchronized int getCount() {
		return count;
	}
}

public class WithSyncExample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		Counter2 counter = new Counter2();
		Runnable task = () -> {
			for (int i = 1; i <= 1000; i++) {
				counter.increment();
			}
		};
		Thread t1 = new Thread(task);
		Thread t2 = new Thread(task);
		t1.start();
		t2.start();
		t1.join();
		t2.join();
		System.out.println("Final count is " + counter.getCount());

	}

}
