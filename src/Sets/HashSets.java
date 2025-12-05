package Sets;

import java.util.HashSet;
import java.util.Iterator;

public class HashSets {

	public static void main(String[] args) {

//		HashSet hs = new HashSet(100);     ///intial capacity 100
//		HashSet hs = new HashSet(100, (float)0.90);
//		HashSet<Integer> hs = new HashSet<Integer>();

		HashSet hs = new HashSet();

		/// add objects/elements into hashSet

		hs.add(100);
		hs.add("Welcome");
		hs.add(16.4);
		hs.add('A');
		hs.add(null);
		hs.add(true);

		System.out.println(hs);

		hs.remove(16.4);   //removing an element
		System.out.println(hs.contains(16.4));   //false
		System.out.println(hs.isEmpty());    //false
		
		//printing hashsset using for each
		 for(Object a:hs)
			 System.out.println(a);
		 
		 Iterator  it = hs.iterator();
		 
		 
		 //printing hashsset using iterator
		 while(it.hasNext()) {
			 
			 System.out.println(it.next());
		 }
		 

	}

}
