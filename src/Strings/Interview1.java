package Strings;

import java.util.HashMap;

public class Interview1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String input = "narendra";

		HashMap<Character, Integer> map = new HashMap<>();

		for (char c : input.toCharArray()) {
			map.put(c, map.getOrDefault(c,0) +1);

		}

		for (char key : map.keySet()) {

			System.out.println(key + "->" + map.get(key));

		}

	}
		
	}
