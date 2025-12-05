package Strings;

import java.util.HashSet;

public class RemovingDuplicates {

	public static void main(String[] args) {
	    String input = " dfjdhg kgkdfjhg kjgfdkgh djfhdkgj ";
	    StringBuilder output = new StringBuilder();

	    // Using a HashSet to track visited characters
	    HashSet<Character> seen = new HashSet<>();

	    for (char ch : input.toCharArray()) {
	        if (ch != ' ' && !seen.contains(ch)) { // Skip spaces
	            seen.add(ch);
	            output.append(ch);
	        }
	    }

	    System.out.println("Output → " + output.toString());
	}

}
