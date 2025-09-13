package ocjp;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledExecutorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);
		
		scheduler.schedule(() -> {
			System.out.println("One time task executed after 3 seconds" + Thread.currentThread().getName());
		}, 2, TimeUnit.SECONDS);
		
		
		scheduler.scheduleAtFixedRate(() -> {
			System.out.println("Fixed rate task executed at  "+System.currentTimeMillis()+" by " + Thread.currentThread().getName());
		}, 1, 3, TimeUnit.SECONDS);
		
		
		scheduler.scheduleWithFixedDelay(() -> {
			System.out.println("Fixed Delay Task is executed at "+System.currentTimeMillis()+" by "  + Thread.currentThread().getName());
		}, 1, 4,TimeUnit.SECONDS);
		
		try {
			Thread.sleep(15000); // Let the scheduler run for a while
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
		 scheduler.shutdown();

	}

}
