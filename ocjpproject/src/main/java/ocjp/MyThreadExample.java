package ocjp;

class MyFeatures{
	
	void feature1() {
		System.out.println("Feature 1 is started..!");
		for (int i = 1; i < 101; i++) {
			System.out.println("i: " + i);

		}

		System.out.println("Feature 1 is ended..!");

	}

	void feature2() {
		System.out.println("Feature 2 is started..!");
		for (int i = 201; i < 301; i++) {
			System.out.println("i: " + i);

		}

		System.out.println("Feature 2 is ended..!");

	}

	void feature3() {
		System.out.println("Feature 3 is started..!");
		for (int i = 301; i < 401; i++) {
			System.out.println("i: " + i);

		}

		System.out.println("Feature 3 is ended..!");

	}
	
}

class MyThreadFromClass extends Thread{
	@Override
    public void run() {
        System.out.println("Thread from class is started");
        for (int i = 201; i < 301; i++) {
			System.out.println("i: " + i);
			try {
				this.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		}
        System.out.println("Thread from class is completed");
    }

}


 class MyThreadFromRunnable extends MyFeatures implements  Runnable{

	@Override
	public void run() {
		System.out.println("Child Thread from runnable is started..!");
		for (int i = 1; i < 101; i++) {
			System.out.println("i: " + i);
		
		}
		
		System.out.println("Child Thread is ended..!");
		
	}
	
	

}

public class MyThreadExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MyThreadFromClass thread1 = new MyThreadFromClass();
		thread1.start();
		//thread1.run();
		
		
		//System.out.println("Main thread is started..!");
		//MyThreadFromRunnable myr = new MyThreadFromRunnable();
		//Thread thread2 = new Thread(myr);
		//myr.feature3();
		//myr.feature1();
		//myr.feature2();
		//thread2.start();
		
		/*
		
		for (int i = 101; i < 201; i++) {
			System.out.println("Main i: " + i);
		}
		
		System.out.println("Main thread is stopped..!");
	*/
	}

}
