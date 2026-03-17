package com.jspiders.filehandling;

import java.io.File;
import java.io.IOException;

public class Create_File {
	public static void main(String[] args) {
		File ref=new File("C:/FILEIO/Temp.txt");
		boolean flag=ref.exists();
		if(flag==false)
		{
			try {
				ref.createNewFile();
				System.out.println("File created");
			}catch(IOException e)
			{
				e.printStackTrace();
			}
		}
		else {
			System.out.println("File already exists");
		}
	}
}
