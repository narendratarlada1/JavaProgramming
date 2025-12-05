
package Strings;

import java.util.HashMap;

public class OccuranceOfCharacter {

	public static void main(String[] args) {

		// Approach 1
		String str = "seleniumi";

		// Remove spaces if needed
		str = str.replace(" ", "");

		HashMap<Character, Integer> map = new HashMap<>();

		for (char ch : str.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		// Print result
		for (char key : map.keySet()) {
			System.out.println(key + " = " + map.get(key));
		}

		System.out.println("............................");
		
		// Approach 2

		String str1 = "java";

		for (int i = 0; i < str1.length(); i++) {
			int count = 1;
			if (str1.charAt(i) == '0')
				continue;

			for (int j = i + 1; j < str1.length(); j++) {
				if (str1.charAt(i) == str1.charAt(j)) {
					count++;
				}
			}

			System.out.println(str1.charAt(i) + " = " + count);
		}

	}

}
