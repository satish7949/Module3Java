package com.jspiders.filehandling;

import java.io.File;
import java.io.IOException;

public class Activity1 {
	public static void main(String[] args) {
		File ref=new File("C:/FILEIO/ACTIVITY/C.txt");
		boolean flag=ref.exists();
		if(flag==false)
		{
			try {
				ref.createNewFile();
				System.out.println("File Created");
			}
			catch(IOException e)
			{
				e.printStackTrace();
			}
		}
		else {
			System.out.println("File aready exists");
		}
	}
}
