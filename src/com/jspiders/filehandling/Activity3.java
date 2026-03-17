package com.jspiders.filehandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class Activity3 {
	public static void main(String[] args) {
		BufferedReader ref=null;
		PrintWriter out=null;
		try {
			ref=new BufferedReader(new FileReader("C:/FILEIO/ACTIVITY/A.txt"));
			out=new PrintWriter("C:FILEIO/ACTIVITY/C.txt");
			String line=ref.readLine();
			while(line!=null)
			{
				out.println(line);
				line=ref.readLine();
			}
			ref=new BufferedReader(new FileReader("C:/FILEIO/ACTIVITY/B.txt"));
			line=ref.readLine();
			while(line!=null)
			{
				out.println(line);
				line=ref.readLine();
			}
			out.flush();
		}catch(IOException e)
		{
			e.printStackTrace();
		}
		finally {
			try {
				ref.close();
				out.close();
			}
			catch(IOException e)
			{
				e.printStackTrace();
			}
		}
	}
}
