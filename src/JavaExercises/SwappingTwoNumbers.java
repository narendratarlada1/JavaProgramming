package JavaExercises;

public class SwappingTwoNumbers {

	public static void main(String[] args) {
		
		int a=10;
		int b=22;
		System.out.println("Before swapping " +a+" "+b);
		
		/*
		//logic 1 third variable
		int t=a;
		a=b;
		b=t;
		*/
		
		/*
		//logic 2 use + operator
		
		a=a+b;   //10+22=32
		b=a-b;   //32-22=10
		a=a-b;   //32-10=22
		System.out.println("After swapping " +a+" "+b);
		
		*/
		
		/*
		//logic 3 use * and / operator
		a=a*b;
		b=a/b;
		a=a/b;
		
		System.out.println("After swapping " +a+" "+b);
		*/
		
		b=a+b-(a=b);
		System.out.println("After swapping " +a+" "+b);
		
		
		

	}

}
