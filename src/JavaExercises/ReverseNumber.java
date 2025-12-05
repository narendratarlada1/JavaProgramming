package JavaExercises;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		
		 
		Scanner sc = new Scanner(System.in);  //1234
		
		System.out.println("Enter a number: 1");

		int num = sc.nextInt();
		
		int rev= 0;
		
		while (num!=0)
		{
			rev = rev*10 + num%10;  //0+1234%10=4   //40+3 = 43   //430+2=432   //4320+1
			
			num = num/10;   //1234/10=123  //123/10=12  //12/10=1   1/10=0
			
		}
		System.out.println(rev);
	
		
	}

}
