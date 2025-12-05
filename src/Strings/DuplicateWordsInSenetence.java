package Strings;

public class DuplicateWordsInSenetence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String sentence = "Java Selenium Java Test Selenium Java";
		String[] words = sentence.split(" ");
		for (int i = 0; i < words.length; i++) {
		    int count = 1;
		   if (words[i].equals("0")) continue;
		    for (int j = i + 1; j < words.length; j++) {
		        if (words[i].equalsIgnoreCase(words[j])) {
		            count++;
		            words[j] = "0";
		        }
		    }
		    if (count > 1)
		        System.out.println(words[i] + " : " + count);
		}

	}

}
