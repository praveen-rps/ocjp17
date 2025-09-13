package ocjp;

class Counter{
	int count = 0;
	public void increment() {
		count++;
	}
}
public class WithOutSyncExample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		Counter counter = new Counter();
		Runnable task = () ->{
			for (int i = 1; i <= 1000; i++) {
				counter.increment();
			}
		};
		
		Thread t1 = new Thread(task);
		Thread t2 = new Thread(task);	
		t1.start(); t2.start();
		t1.join(); t2.join();
		System.out.println("Final count is "+counter.count);

	}

}
