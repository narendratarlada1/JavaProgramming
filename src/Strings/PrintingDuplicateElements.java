package Strings;

import java.util.HashSet;
import java.util.Set;

public class PrintingDuplicateElements {

	public static void main(String[] args) {

		String name = "Narendra";

		Set<Character> set = new HashSet<Character>();
		Set<Character> duplicates = new HashSet<Character>();

		for (char c : name.toCharArray()) {
			if (!set.add(c)) {
				duplicates.add(c);

			}

		}

		System.out.println(set);
		System.out.println(duplicates);

	}

}
