package ocjp;

class Task implements Runnable {
	private String name;

	public Task(String name) {
		this.name = name;
	}

	@Override
	public void run() {
		for (int i = 1; i <= 5; i++) {
			System.out.println(name + " is executing - " + i);
			if (i == 3) {
				System.out.println(name + " is yielding...at step"+i);
				Thread.yield();
				System.out.println(name + " resumed after yielding at step"+i);
			}
			try {
				Thread.sleep(200); // Simulate some work with sleep
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println(name + " has finished execution.");
	}
}
	

public class YieldDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		Thread t1 = new Thread(new Task("Worker-1"));
		Thread t2 = new Thread(new Task("Worker-2"));
		t1.start();
		t2.start();
		
		//t1.join();
		//t2.join();

	}

}
