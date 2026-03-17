package com.jspiders.filehandling;

import java.io.File;

public class Folder_Inside_Folder {
	public static void main(String[] args) {
		File ref=new File("C:/FILEIO/Music");
		boolean flag=ref.exists();
		if(flag==false)
		{
			ref.mkdir();
			System.out.println("Folder created");
		}
		else {
			System.out.println("Folder alerady exixts");
		}
	}
}
