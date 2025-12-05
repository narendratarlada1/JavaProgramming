package ObjectOrientedProgram;

public class Employee {
	
	int eid;
	String ename;
	String job;
	int sal;
	

	//Methods
	
	void Display()
	{
		System.out.println(eid);
		System.out.println(ename);
		System.out.println(job);
		System.out.println(sal);
	}

	public static void main(String[] args) {
		
		Employee emp1 = new Employee();
		emp1.eid= 101;
		emp1.ename = "Narendra";
		emp1.job = "Manager";
		emp1.sal= 90000;
		
		emp1.Display();
		
		Employee emp2 = new Employee();
		emp2.eid= 102;
		emp2.ename = "Vamsi";
		emp2.job = "Manager";
		emp2.sal= 100000;
		
		emp2.Display();
	}

}
