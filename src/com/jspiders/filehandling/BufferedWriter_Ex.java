package com.jspiders.filehandling;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedWriter_Ex {
	public static void main(String[] args) {
		BufferedWriter ref=null;
		try {
		ref=new BufferedWriter(new FileWriter("C:/FILEIO/Game.txt"));
		ref.write("Jspider");
		ref.newLine();
		ref.write(97);
		ref.newLine();
		char ch[]= {'T','i','g','e','r'};
		ref.write(ch);
		ref.flush();
		System.out.println("Write Complete");
		ref.close();
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		finally {
			try {
			ref.close();
			}catch(IOException e)
			{
				e.printStackTrace();
			}
		}
	}
}
