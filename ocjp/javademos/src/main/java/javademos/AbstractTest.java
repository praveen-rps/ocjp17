package javademos;

abstract class Notification {
	abstract String getType(); // Line 1
}

abstract class SMS extends Notification {
	protected abstract void getText();

	private final String getSenderName() {
		return "John";
	}

	//abstract final String displayText();
}

class Phone extends SMS {
	void getMemory() {
		//super.getText(); // Line 2
	};

	@Override
	String getType() {
		return null;
	}

	@Override
	protected void getText() {
	}
}

public class AbstractTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
