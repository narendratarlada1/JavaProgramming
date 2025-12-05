package Collections;

import java.util.HashSet;

public class FindDuplicateElements {

	public static void main(String[] args) {

		//Strings
		String[] strings = {"Naren", "Vamc", "Vishnu", "Naren", "Prashanth","Vamc"};
		HashSet<String> seen1 = new HashSet<>();
		HashSet<String> strDuplicates = new HashSet<>();
		for (String string : strings) {
		    if (!seen1.add(string)) {             // add() returns false if num already exists as duplicates not allowed in set interface
		        strDuplicates.add(string);
		    }
		}
		System.out.println("Duplicates: " + strDuplicates);

		
		//Numbers		
		int[] nums = {1, 2, 3, 2, 4, 5, 1};
		HashSet<Integer> seen = new HashSet<>();
		HashSet<Integer> duplicates = new HashSet<>();
		for (int num : nums) {
		    if (!seen.add(num)) {                 // add() returns false if num already exists as duplicates not allowed in set interface
		        duplicates.add(num);
		    }
		}
		System.out.println("Duplicates: " + duplicates);

	}

}
