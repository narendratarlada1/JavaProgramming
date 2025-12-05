package Arrays;

import java.util.Arrays;

public class SortingElementsInArray {

	public static void main(String[] args) {
		
		int a[] = {100,900,200,120,400,300,600};
		
		System.out.println("Before sorting");
		
		for(int x:a)
		{
			System.out.println(x);
		}
		
		Arrays.sort(a);
		
		System.out.println("After sorting");
		for(int x:a)
		{
			System.out.println(x);
		}
	}

}
