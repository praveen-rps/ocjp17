package javademos;

public interface RBI {
	
	int roi = 6;  
	void savings(int accountno);
	void deposits(int account, float amount);
	void withdraw(int account, float amount);
	
	default void selfService() {
		System.out.println("RBI provides self-service options for customers.");
        System.out.println("You can access your account online, check balances, and more.");
        System.out.println("Please visit the official RBI website for more details.");
	}
	
	static void bankingRules() {
		System.out.println("RBI sets the banking rules and regulations for all banks in India.");
		System.out.println("These rules ensure the stability and integrity of the banking system.");
		System.out.println("For more information, please refer to the RBI guidelines.");
	}
	
	

}
