package com.jspiders.filehandling;

import java.io.FileReader;
import java.io.IOException;

public class FileReader_Ex {
	public static void main(String[] args) {
		FileReader ref=null;
		try {
			ref=new FileReader("C:/FILEIO/record.txt");
			int val=ref.read();
			
			while(val!=-1)
			{
				System.out.print((char)val);
				ref.read();
			}		
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		finally {
			try {
			ref.close();
			}
			catch(IOException e)
			{
				e.printStackTrace();
			}
		}
	}
}
