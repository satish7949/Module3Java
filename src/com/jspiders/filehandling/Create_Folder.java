package com.jspiders.filehandling;
import java.io.File;

public class Create_Folder {
	public static void main(String[] args) {
		File ref=new File("C:/FILEIO");
		boolean flag=ref.exists();
		if(flag==false)
		{
			ref.mkdir();
			System.out.println("Folder Created ");
		}
		else{
			System.out.println("Folder already exist");
		}
	}
}
