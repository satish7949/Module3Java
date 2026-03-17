package ThreadExaple;

public class MainClass {
public static void main(String[] args) {
	System.out.println("Program starts");
	try {
	Thread.sleep(5000);
	}catch(Exception e)
	{
		e.printStackTrace();
	}
	System.out.println("Program ends");
	
}
}
