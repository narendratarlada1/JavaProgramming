package JavaExercises;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args) {
		
		//String s = "welcome";
		//String s = new String("welcome");
		
		
		//length()  -returns length of the string(number of characters)
		 String s = "welcome";
		 s.length();
		 System.out.println(s.length());
		 System.out.println("welcome".length());
		 
		 //concat -joining the strings
		 String s1 = "welcome";
		 String s2 = " to java";
		 String s3 = " automation";
		 
		 System.out.println(s1+s2); 
		 
		 System.out.println(s1.concat(s2));
		 
		 System.out.println(s1+s2+s3);
		 
		 System.out.println(s1.concat(s2).concat(s3));
		 
		 System.out.println(s1.concat(s2+s3));
		 
		 System.out.println("welcome" + " to java"); //welcometo java
		 System.out.println("welcome".concat(" to java")); //welcometo java

		 // trim() - remove spaces right and left side
		 s = "    welcome    ";

		 System.out.println(s); // print string along with spaces
		 System.out.println("Before trimming:" + s.length());

		 System.out.println(s.trim());
		 System.out.println("After trimmed:" + s.trim().length());

		 // charAt() - returns a character from a string based on index
		 // index starts from 0
		 s = "welcome";
		 System.out.println(s.charAt(3));    //particular character from a string
		 System.out.println(s.charAt(0));
		 
		 //contains   -returns true or false
		 System.out.println(s.contains("wel"));   //true
		 System.out.println(s.contains("come"));   //true
		 System.out.println(s.contains("Wel"));    //false -since the W is capital.
		 System.out.println(s.contains("COME"));   //false
	
		 
		 //equals(),  equalsIgnoreCase()- compare strings.
		 
		 s1 = "welcome";
		 s2 = "welcome";
		 
		 System.out.println(s1==s2);  //true
		 System.out.println(s1.equals(s2));  //true
		 System.out.println(s1.equals("Welcome"));  //false
		 System.out.println(s1.equalsIgnoreCase("WelCome"));  //true
		 
		 
		 //replace()  -replace single/multiple(sequence) of characters in a string
		 
		 System.out.println(s.replace("e", "X"));
		 
		 //substring()  --extract substring from the main string
		 //starting iindex -0
		 //ending index -1
		 s="Selenium";
		 
		 System.out.println(s.substring(1,5)); //elen
		 System.out.println(s.substring(0,3));  //sel
		 
		 System.out.println(s.toUpperCase());
		 System.out.println(s.toLowerCase());
		 
		 //split() --split the string into multiple parts based on delimeter
		 s= "abcd@gmail.com";
		 String a[] = s.split("@");
		 
		 
		 System.out.println(a[0]);
		 System.out.println(a[1]);
		 
		 System.out.println(Arrays.toString(a));
		 
		 String amount = "$15,20,55";
		 
		 System.out.println(amount.replace("$","").replace(",", ""));
		 
		 
		 String name = "John kennedy";
		 System.out.println(name.contains("john"));
		 System.out.println(name.toLowerCase().contains("john"));
		 
		 
		
	}

}
