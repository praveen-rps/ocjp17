package ocjp;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class SerializableExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee emp = new Employee(101, "John", "Finance");
		
		FileOutputStream fos = null;
		
		try {
			fos = new FileOutputStream("employee.ser");
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(emp);
			System.out.println("Employee object serialized successfully.");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (fos != null)
					fos.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

	}

}
