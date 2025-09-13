package ocjp;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeSerializationExample {
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileInputStream fis = new FileInputStream("employee.ser");
		ObjectInputStream ois = new ObjectInputStream(fis);
		try {
			 Employee emp = (Employee) ois.readObject();
			 System.out.println("Employee Details: " + emp);
		}
		catch(Exception e) {
			System.out.println("Exception during deserialization: " + e);
		}
	}
}
