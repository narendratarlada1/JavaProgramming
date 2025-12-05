package JavaExercises;

public class SingleDimensionalArray {

	public static void main(String[] args) {
		
		
		//approach 1
		/*
		int a[] = new int[5];
		
		a[0] = 100;
		a[1] = 300;
		a[2] = 400;
		a[3] = 600;
		*/
		
		//approach 2
		
		int a[] = {100,300,500,600};
		
		
		//find length of an array
		
		System.out.println("Lenght of an array " +a.length);
		
		//read single value from an array
		
		//System.out.println(a[3]);
		
		//printing all values in an array
		for(int i=0;i<=a.length-1;i++)
		{
			System.out.println(a[i]);
		}
		
		//enhanced for loop... for each loop
		for(int x:a)
		{
			System.out.println("enhanced " +x);
		}
		
		
		
	}

}
