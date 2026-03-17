package com.jspiders.filehandling;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

public class Copy_In_List_All_FileName {
	public static void main(String[] args) {
		File ref=new File("C:/FILEIO/list.txt");
		boolean flag=ref.exists();
		PrintWriter pw=null;
		if(flag == false)
		{
			try {
				ref.createNewFile();
				File obj= new File("C:/FILEIO");
				String[] arr=obj.list();
				pw=new PrintWriter(ref);
				for(int r=0;r<arr.length;r++)
				{
					pw.println(arr[r]);
				}
				pw.flush();
				System.out.println("Copy all text");
			} 
			catch (IOException e) {
				e.printStackTrace();
			}
			finally {
				pw.close();
			}
		}
		else {
			System.out.println("File exist");
		}
	}
}
