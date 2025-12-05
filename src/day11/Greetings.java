package day11;

public class Greetings {
	
	//1)No parameters  No return value
	void m1()
	{
		System.out.println("Hello");
	}
	
	
	//2)No parameters  Returns value
	String m2()
	{
		return("Hello how are you...");
	}
	
	//3)Takes Parameter  No return value
	
	void m3(String name)
	{
		System.out.println("Hello " +name);
	}
	
	//4)Takes Parameters  Returns value
	
	String m4(String name) 
	{
		return("Hello "+ name);
	}

	
}
