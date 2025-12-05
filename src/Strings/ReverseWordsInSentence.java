package Strings;

public class ReverseWordsInSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String sentence = "My Name is Narendra";

		String[] words = sentence.split(" ");

		String reverse = "";

		for (int i = words.length - 1; i >= 0; i--) {

			reverse = reverse + words[i] + " ";
		}

		System.out.println(reverse.trim());

	}

}
