package Collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) {
		
		//Declaration
		HashSet mySet = new HashSet();
		
//		//Declaration2
//		Set mySet = new HashSet();
		
		//Declaration3
		//HashSet <String>mySet = new HashSet<String>();
		
		
		mySet.add(100);
		mySet.add(10.5);
		mySet.add("welcome");
		mySet.add(true);
		mySet.add('A');
		mySet.add(100);
		mySet.add(null);
		mySet.add(null);
		
		//printing hashset
		System.out.println(mySet);
		
		//removing element
		mySet.remove(10.5);
		
		System.out.println("After removing "+mySet);
		
		//Convert hashset to arraylist
		ArrayList al = new ArrayList(mySet);
		System.out.println(al.get(1));
		
		System.out.println("------------------");
		//read all elements using for loop
		for(Object x:mySet)
		{
			System.out.println(x);
		}
		
		
		
		
		
		

	}

}
