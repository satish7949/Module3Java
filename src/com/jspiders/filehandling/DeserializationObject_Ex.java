package com.jspiders.filehandling;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeserializationObject_Ex {
	public static void main(String[] args) {
		FileInputStream fis=null;
		ObjectInputStream ois=null;
		try {
			fis=new FileInputStream("C:/FILEIO/Repository.txt");
			ois=new ObjectInputStream(fis);
			Employee emp=(Employee)ois.readObject();
			System.out.println(emp.eid);
			System.out.println(emp.ctc);
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
		catch(ClassNotFoundException e)
		{
			e.printStackTrace();
		}
		finally {
			try {
				fis.close();
				ois.close();
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
		}
	}
}
