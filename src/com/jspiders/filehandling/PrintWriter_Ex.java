package com.jspiders.filehandling;
import java.io.IOException;
import java.io.PrintWriter;

public class PrintWriter_Ex {
	public static void main(String[] args) {
		PrintWriter ref=null;
		try {
			ref=new PrintWriter("C:/FILEIO/menu.txt");
			ref.println("Java");
			ref.println("Sql");
			ref.println("web");
			ref.println("Python");
			ref.println(65);
			ref.flush();
			System.out.println("Write complete");
			
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		finally {
				ref.close();
		}
	}
}
