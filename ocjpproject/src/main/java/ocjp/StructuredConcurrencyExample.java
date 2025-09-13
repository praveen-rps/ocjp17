package ocjp;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.StructuredTaskScope;

public class StructuredConcurrencyExample {
		
		static String findUser() throws InterruptedException {
            Thread.sleep(2000); // Simulate a blocking call
            return "User123";
        }
		
		static Integer fetchOrders() throws InterruptedException {
            Thread.sleep(500); // Simulate a blocking call
            return 5;
        }
		
		public static void main(String args[]) throws ExecutionException {
		try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
                var userFuture = scope.fork(() -> findUser());
                var ordersFuture = scope.fork(() -> fetchOrders());
                
                scope.join().throwIfFailed();// Wait for both tasks to complete
                
                String user = userFuture.get();
                Integer orders = ordersFuture.get();
                
                System.out.println("User: " + user);
                System.out.println("Orders: " + orders);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
		}

	}


