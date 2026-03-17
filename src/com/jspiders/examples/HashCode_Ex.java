package com.jspiders.examples;

class Employee1
{
	int employeeId=101;
}

class Employee2
{
	int employeeId=101; 
	@Override
	public int hashCode() {
		return employeeId;
	}
	
}
public class HashCode_Ex {
	public static void main(String[] args) {
		Employee1 e1=new Employee1();
		System.out.println(e1.hashCode());  //---------->uniqu decimal hashcode(1556956098)
		
		Employee2 e2=new Employee2();
		System.out.println(e2.hashCode());  //---------->original value(101)output
	}
}
