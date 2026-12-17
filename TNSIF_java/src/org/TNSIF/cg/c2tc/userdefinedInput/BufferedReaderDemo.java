package org.TNSIF.cg.c2tc.userdefinedInput;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class BufferedReaderDemo {

	public static void main(String[] args) throws IOException 
	{
		BufferedReader br=new BufferedReader(new FileReader ("C:\\Users\\shree\\Downloads\\demo (1).txt"));
		String data=" ";
		while((data=br.readLine())!=null)
		{
			System.out.println(data);
		}
		br.close();
														
	}

}
