package com.jspiders.examples;

class Student{
	private String name;
	private int sid;
	private double cgpa;
	
	Student(String name,int sid,double cgpa)
	{
		this.name=name;
		this.sid=sid;
		this.cgpa=cgpa;
	}
	@Override
	public String toString() 
	{
		return name;
	}
	
	@Override
	public int hashCode() {
		return sid;
	}
	
	@Override
	public boolean equals(Object obj)
	{
		Student st=(Student)obj;
		if(this.sid==st.sid)
		{
			return true;
		}
		else {
			return false;
		}
	}
}
public class Three_ToSttring_hashCode_equals_Ex {
	public static void main(String[] args) {
		Student s1=new Student("Satish",154,8.63);
		System.out.println(s1.toString());
		System.out.println(s1.hashCode());
		System.out.println(s1.equals(s1));
	}
}
