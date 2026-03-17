package com.jspiders.exceptions;

 class InsufficientBalanceException extends RuntimeException{
	
}

class CheckBalance{
	static void checkBalance(long balance)
	{
		if(balance<10000)
		{
			throw  new InsufficientBalanceException();
		}
	}
}
public class InsufficientBalanceException_Unchecked_Ex {
	public static void main(String[] args) {
		try {
		CheckBalance.checkBalance(555555);
		CheckBalance.checkBalance(5000);//-----------that line occure exception because balance less then 10000
		}
		catch(InsufficientBalanceException e)
		{
			e.printStackTrace();
		}
		
	}
}
