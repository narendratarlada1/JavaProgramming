package Arrays;

/*
1)Declare an array
2)Add values into array
3)Find length of an array
4)Read single value from an array
5)Read multiple values from an array*/

public class SingleDimensionalArray {

	public static void main(String[] args) 
	{
		//declaring an array
		//approach 1     it is constant
		
		int a[] = new int [5];
		
		a[0] = 100;
		a[1] = 200;
		a[2] = 300;
		a[3] = 400;
		a[4] = 500;
		
		//approach 2     it is dynamic
		
		int b[] = {100,200,300,400,500,700};
		
		//find length of an array
		
		System.out.println("Length of an array a= "+a.length);
		System.out.println("Length of an array b= "+b.length);
		
		//reading single value from an array
		System.out.println("Third value of a= "+a[2]);
		
		//reading all values from an array
		//normal for loop
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]);	
		}
	
		System.out.println("X----------------X");	
		
		//enhanced for loop
		for(int x:b)
		{
			System.out.println(x);	
		}
		

	}

}
