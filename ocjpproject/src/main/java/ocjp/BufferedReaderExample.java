package ocjp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferedReaderExample {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		InputStreamReader ipr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(ipr);
		
		String fname = br.readLine();
		String lame = br.readLine();
		System.out.println("First Name: " + fname);
		System.out.println("Last Name: " + lame);

	}

}
