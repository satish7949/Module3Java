package com.jspiders.examples;

class Employee{
	String role;
	double ctc;
	int eid;
	Employee(String role,double ctc,int eid)
	{
		this.role=role;
		this.ctc=ctc;
		this.eid=eid;
	}
	
	@Override
	public String toString()
	{
		return role;
	}
	
	@Override
	public int hashCode() {
		return eid;
	}
	
	@Override
	public boolean equals(Object obj) {
		Employee e=(Employee)obj;
		if(this.eid==e.eid)
		{
			return true;
		}
		else {
			return false;
		}
	}
	
}
public class ToSttring_hashCode_equals_Ex {
	public static void main(String[] args) {
		Employee e1=new Employee("Software Engineer",5.6,154);
		System.out.println("Role:"+ e1.toString());
		System.out.println("Id: "+e1.hashCode());
		System.out.println(e1.equals(e1));
	}
}
