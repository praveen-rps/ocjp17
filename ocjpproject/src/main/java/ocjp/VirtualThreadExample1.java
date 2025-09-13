package ocjp;

public class VirtualThreadExample1 {

	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		
		Thread t = Thread.startVirtualThread(() -> {
			System.out.println("Hello from " + Thread.currentThread());
			for(int i =1 ;i<=50;i++)
				System.out.print(i + " ");
		});
		
		t.join();
		System.out.println("Main thread is " + Thread.currentThread());
		for(int i =51 ;i<=100;i++)
			System.out.print(i + " ");

	}

}
