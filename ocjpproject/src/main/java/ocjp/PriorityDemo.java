package ocjp;

class PriorityWorker extends Thread {

	public PriorityWorker(String name) {
		super(name);
	}
	
	@Override
	public void run() {
		for (int i=1;i<=5;i++)
			System.out.println(getName() + " with prirority " + getPriority() + " is called - " + i);
	}

}

public class PriorityDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		PriorityWorker t1 = new PriorityWorker("Low Priority");
		PriorityWorker t2 = new PriorityWorker("High Priority");
		PriorityWorker t3 = new PriorityWorker("Normal Priority");
		
		t1.setPriority(Thread.MIN_PRIORITY); // 1
		t2.setPriority(Thread.MAX_PRIORITY); // 10
		t3.setPriority(Thread.NORM_PRIORITY); // 5
		
		t1.start();
		t2.start();
		t3.start();

	}

}
