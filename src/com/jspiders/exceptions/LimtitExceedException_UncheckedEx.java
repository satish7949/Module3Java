package com.jspiders.exceptions;

class LimtitExceedException extends RuntimeException{
	
}
class Atm{
	static int attemp=0;
	static void checkAttemp()
	{
		attemp++;
		if(attemp>5)
		{
			throw new LimtitExceedException();
		}
	}
}
public class LimtitExceedException_UncheckedEx {
	public static void main(String[] args) {
		try {
			Atm.checkAttemp();
			Atm.checkAttemp();
			Atm.checkAttemp();
			Atm.checkAttemp();
			Atm.checkAttemp();///--------till now no any exception
			
			Atm.checkAttemp();//----here we reach the limit
		}
		catch(LimtitExceedException e)
		{
			e.printStackTrace();
		}
		
	}
}
