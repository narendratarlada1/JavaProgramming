package Strings;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class FrequencyOfCharacterInString {

	public static void main(String[] args) {
		String input = "narendra";

		Map<Character, Integer> map = new HashMap<>();

		for (char ch : input.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);    //checks if the character present or not and counts
		}

		System.out.println("Character Frequencies:");

		for (Map.Entry<Character, Integer> entry : map.entrySet()) {

			System.out.println(entry.getKey() + " -> " + entry.getValue());
		}
	}

}
