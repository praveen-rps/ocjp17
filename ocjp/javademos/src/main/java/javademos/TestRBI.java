package javademos;

class ICIC implements RBI{

	@Override
	public void savings(int accountno) {
		System.out.println("Rate of Interest defined by RBI: " + RBI.roi + "%");
		System.out.println("ICIC savings account no: " + accountno);
	}

	@Override
	public void deposits(int account, float amount) {
		System.out.println("ICIC deposits to account no: " + account + " amount: " + amount);
	}

	@Override
	public void withdraw(int account, float amount) {
		System.out.println("ICIC withdraw from account no: " + account + " amount: " + amount);
	}
	
	@Override
	public void selfService() {
		System.out.println("ICICI provides self-service options for customers.");
        System.out.println("You can access your account ICICI online, check balances, and more.");
        System.out.println("Please visit the official ICIC website for more details.");
	}
	
}

class HDFC implements RBI {

	@Override
	public void savings(int accountno) {
		System.out.println("Rate of Interest defined by RBI: " + RBI.roi + "%");
		System.out.println("HDFC savings account no: " + accountno);
	}

	@Override
	public void deposits(int account, float amount) {
		System.out.println("HDFC deposits to account no: " + account + " amount: " + amount);
	}

	@Override
	public void withdraw(int account, float amount) {
		System.out.println("HDFC withdraw from account no: " + account + " amount: " + amount);
	}
	
	@Override
	public void selfService() {
		System.out.println("HDFC provides self-service options for customers.");
        System.out.println("You can access your account HDFC online, check balances, and more.");
        System.out.println("Please visit the official HDFC website for more details.");
	}
}

public interface TestRBI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HDFC hdfc = new HDFC();
		hdfc.selfService();
		RBI.bankingRules();

	}

}
