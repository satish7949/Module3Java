package com.jspiders.exceptions;

class CustomException extends Exception
{
	
}
class Trigger{
	static void varify(int num) throws CustomException
	{
		if(num%5==0)
		{
			throw new CustomException();
		}
	}
}
public class CustomExceptionEx {
	public static void main(String[] args) {
		
		try {
			Trigger.varify(24);
			Trigger.varify(30);
		}
		catch(CustomException e)
		{
			e.printStackTrace();
		}
	}
}
