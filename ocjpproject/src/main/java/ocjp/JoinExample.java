package ocjp;

public class JoinExample {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		Thread t1 = new Thread(()->{
			for (int i = 1; i <= 15; i++) {
				System.out.println("Task-A at step- " + i);
				try {
					Thread.sleep(300);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				System.out.println("Task-A completed step- "+i);
			}
		});
		
		Thread t2 = new Thread(()->{
			
			System.out.println("Task B waitingfor Task-A to finish ...");
				
			
			  try { t1.join(); } catch (InterruptedException e) { // TODO Auto-generated
			   e.printStackTrace(); }
			 
				for(int i =1;i<=15;i++) {
				System.out.println("Task-B at step- " + i);
				try {
					Thread.sleep(300);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				System.out.println("Task-A completed step- ");
			}
		});

		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
	}

}
