package com.jspiders.filehandling;
import java.io.File;

public class Delete_Folder {
	public static void main(String[] args) {
		File ref=new File("C:/FILEIO/Temp");
		boolean flag=ref.exists();
		if(flag==true)
		{
			ref.delete();
			System.out.println("Folder deleted");
		}
		else {
			System.out.println("Folder not found");
		}
	}
}
