package Strings;

public class ReverseAString {

	public static void main(String[] args) {
		
		//Approach 1  -length(),  charAt()
		
		/*
		String s = "selenium";
		String rev = "";
		
		for(int i=s.length()-1;i>=0;i--)
		{
			rev = rev+s.charAt(i);
			
		}
		System.out.println(rev);
		*/
		
		//Approach 2  -without using string methods
		
		/*
		String s = "welcome";
		String rev = "";
		
		char a[] = s.toCharArray();
		
		for(int i = a.length-1;i>=0;i--)
		{
			rev = rev+a[i];
			
		}
		System.out.println(rev);
		*/
		
		//Aproach 3  Using string buffer class
		
		/*
		StringBuffer s = new StringBuffer("welcome");
		
		System.out.println(s.reverse());
		*/
		
		//Approach 4 Using String builder class
		
        StringBuilder s = new StringBuilder("welcome");
		
		System.out.println(s.reverse());
		
		
		

	}

}
