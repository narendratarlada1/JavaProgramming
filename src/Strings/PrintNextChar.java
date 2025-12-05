package Strings;

public class PrintNextChar {

	public static void main(String[] args) {

		String input = "aceg";

		StringBuilder output = new StringBuilder();

		for (char c : input.toCharArray()) {

			char nextChar = (char) (c + 1);
			output.append(nextChar);
		}

		System.out.println(output.toString());

	}

}
