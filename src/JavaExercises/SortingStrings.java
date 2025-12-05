package JavaExercises;

import java.util.Arrays;

public class SortingStrings {

	public static void main(String[] args) {
		
		//char s[] = {'D','C','A','B'};
		
//		String s[] = {"Naren","Naveen","Bharat","Vamsi","Ashok"};
//		System.out.println("Before Sorting" +Arrays.toString(s) );
//		
//		Arrays.sort(s);
//		
//		System.out.println("After Sorting" +Arrays.toString(s) );
		
		
		
		String naren = "My name is Narendra";
		String[] narArr = naren.split(" ");
		
		Arrays.sort(narArr);
		
		StringBuilder sb = new StringBuilder();
		
		for(String words:narArr) {

			sb.append(words+" ");
		}
		
		System.out.println(sb.toString().trim());

	}

}
