package Strings;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateChars {

	public static void main(String[] args) {

		String name = "narendra";

		/*
		 * StringBuilder sb = new StringBuilder();
		 * 
		 * Set<Character> st = new LinkedHashSet<>();
		 * 
		 * for(char c: name.toCharArray()) { st.add(c); }
		 * 
		 * for(char nar:st) {
		 * 
		 * sb.append(nar); }
		 * 
		 * System.out.println(sb);
		 */

		String output = "";

		for (int i = 0; i < name.length(); i++) {

			char c = name.charAt(i);

			if (!output.contains(String.valueOf(c))) {

				output = output + c;
			}

		}

		System.out.println(output);

	}

}
