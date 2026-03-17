package com.jspiders.exceptions;

class InvalidPinCodeException  extends Exception{
	
}
class PinCodeException{
	static void validPinCode(String pinCode) throws InvalidPinCodeException
	{
		if(pinCode.length()!=6)
		{
			throw new InvalidPinCodeException();
		}
	}
}
public class InvalidPinCodeExceptionEx {
	public static void main(String[] args) {
		try {
			PinCodeException.validPinCode("123654");
			PinCodeException.validPinCode("560076");
			PinCodeException.validPinCode("9874563");
			
		}
		catch(InvalidPinCodeException e)
		{
			e.printStackTrace();
		}
	}
}
