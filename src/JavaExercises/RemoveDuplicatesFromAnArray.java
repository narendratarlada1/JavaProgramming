package JavaExercises;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicatesFromAnArray {

	public static void main(String[] args) {

		Integer[] arr = { 1, 2, 3, 2, 4, 3 };
		Set<Integer> set = new LinkedHashSet<>(Arrays.asList(arr));
		System.out.println(set);

	}

}