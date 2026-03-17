package com.jspiders.exceptions;

class InvalidMobileNumberException extends Exception{
	
}

class MobileNumberVarifier{
	static void varifyMobileNumber(String mobile) throws InvalidMobileNumberException
	{
		if(mobile.length()!=10)
		{
			throw new InvalidMobileNumberException();
		}
	}
}
public class InvalidMobileNumberEx_Checked {
	public static void main(String[] args) {
		try {
			MobileNumberVarifier.varifyMobileNumber("1234567890");
			MobileNumberVarifier.varifyMobileNumber("8884567890");
			MobileNumberVarifier.varifyMobileNumber("98754567890");
		}
		catch(InvalidMobileNumberException e)
		{
			e.printStackTrace();
		}
	}
}
