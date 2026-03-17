package com.jspiders.filehandling;

import java.io.File;

public class Delete_File {
	public static void main(String[] args) {
		File ref=new File("C:/FILEIO/temp.txt");
		boolean flag=ref.exists();
		if(flag==true)
		{
			ref.delete();
			System.out.println("File Deleted");
		}
		else {
			System.out.println("File Not found");
		}
	}
}
