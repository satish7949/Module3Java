package com.jspiders.filehandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

//====================this is for A.txt file=================================
public class Activity2 {
	public static void main(String[] args) {
		PrintWriter ref=null;
		try {
			ref=new PrintWriter("C:/FILEIO/ACTIVITY/A.txt");
			ref.println("Ospiders");
			ref.println("Jspiders");
			ref.println("Pyspiders");
			ref.println("Prospiders");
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
//========================this is for B.txt file===============================

//public class Activity3 {
//	public static void main(String[] args) {
//		PrintWriter ref=null;
//		try {
//			ref=new PrintWriter("C:/FILEIO/ACTIVITY/B.txt");
//			ref.println("Testing");
//			ref.println("Java");
//			ref.println("Python");
//			ref.println("Banking");
//			System.out.println("Write complete");
//			
//		}
//		catch(IOException e)
//		{
//			e.printStackTrace();
//		}
//		finally {
//				ref.close();
//		}
//	}
//}