package com.jspiders.examples;

class Account
{
	private long accountNumber=12345678909876L;
	private long aadharNumber=1234567654L;
	
	@Override
	public boolean equals(Object obj)
	{
		Account acc=(Account)obj;
		if(this.accountNumber==acc.accountNumber && this.aadharNumber==acc.aadharNumber)
		{
			return true;
		}
		else {
			return false;
		}
	}
}
public class Equals_Ex2 {
	public static void main(String[] args) {
		
		Account acc1=new Account();
		Account acc2=new Account();
		System.out.println(acc1.equals(acc2));
	}
}
