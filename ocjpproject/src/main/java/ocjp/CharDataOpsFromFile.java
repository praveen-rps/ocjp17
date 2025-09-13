package ocjp;

import java.io.FileReader;
import java.io.FileWriter;

public class CharDataOpsFromFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		FileReader fr = null;
		FileWriter fw= null;
		
		try {
			fr = new FileReader("data.txt");
			fw = new FileWriter("charOutput.txt", true);
			int data;
			while ((data = fr.read()) != -1) {
				System.out.print((char) data);
				fw.write(data);
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (fr != null)
					fr.close();
				if (fw != null)
					fw.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}

	}

}
