package JavaExercises;

import java.util.Arrays;

public class SortingElementsinArray {

	public static void main(String[] args) {
		
		int a[] = {100,600,200,400,500};
		System.out.println("Before sorting...");
		
		for(int i:a)
		{
			System.out.println(i);
		}

		Arrays.sort(a);
		System.out.println("................");
		System.out.println("After sorting...");
		for(int i:a)
		{
			System.out.println(i);
		}
	}

}
