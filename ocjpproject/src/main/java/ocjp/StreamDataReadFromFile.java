package ocjp;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class StreamDataReadFromFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		// Read data from a file and process it using streams
		FileInputStream fis = null;
		FileOutputStream fout = null;
		try {
			fis = new FileInputStream("data.txt");
			int data;
			while ((data = fis.read()) != -1) {
				System.out.print((char) data);
				// Writing data to another file
				fout = new FileOutputStream("output.txt", true);
				fout.write(data);
			}
		}
		catch(IOException e) {
			e.printStackTrace();
		}
		finally {
			fis.close();
		}
	}

}
