package Arrays;

//1)Declare an array
//2)Add values into array
//3)Find size of an array
//4)Read single value from an array
//5)Read multiple values from an array

public class TwoDimensionalArray {

	public static void main(String[] args) {
		
		//declaring array
		//approcah 1

		int [][]a = new int[3][2];  //int []a[] = new int[3][2];   int a[][] = new int[3][2];

		a[0][0] = 100;
		a[0][1] = 200;
		
		a[1][0] = 300;
		a[1][1] = 400;
		
		a[2][0] = 500;
		a[2][1] = 600;
		
		
		//approach 2
		
		int b[][] = {{100,200}, 
				     {300,400}, 
				     {500,600}, 
				     {700,800}
				    };
		
		
		//find size of an array
		
		System.out.println("Length of an array a= "+a.length);	
		System.out.println("Length of columns in a row "+a[2].length);	
		
		//read single value from an array
		
		System.out.println("value of b[2][1]= "+b[2][1]);	
		
		//normal for loop
		
//		for(int r=0;r<=3;r++)
//		{
//			for(int c=0;c<=1;c++)
//			{
//				System.out.println(b[r][c]);	
//			}
//		}
		
		for(int r=0;r<b.length;r++)
		{
			for(int c=0;c<b[r].length;c++)
			{
				System.out.print(" "+b[r][c]);	
			}
			System.out.println();
			
		}
		
		System.out.println("-----------------------");	
		//enhanced for loop
		
		for(int arr[]:a)
		{
			for(int x:arr)
			{
				System.out.print(" "+x);	
			}
			
			System.out.println();
		}
		
		
		

	}

}
