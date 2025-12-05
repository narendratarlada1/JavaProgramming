package Lists;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class NewClass_ArrayList {

	public static void main(String[] args) {

		ArrayList<Integer> al = new ArrayList<Integer>(); // Declaring with Wrapper calss integer for Homogeneous data
		// only

		ArrayList<String> Sal = new ArrayList<String>(); // Declaring with Wrapper class String for Homogeneous data
		// only

		List Lal = new ArrayList();

		ArrayList Aal = new ArrayList(); // It accepts heterogeneous data

		Aal.add(100);
		Aal.add("String");
		Aal.add('A');
		Aal.add(true);
		Aal.add(15.3);

		System.out.println(Aal);
		System.out.println("number of elements: " + Aal.size()); // size

		Aal.remove(2); // remove element by Index

// Aal.remove(15.3); //remove element by value

		System.out.println("After remove " + Aal);

// Inserting a new element
		Aal.add(3, "Java");

		System.out.println("After insertion " + Aal);

// replace an element
		Aal.set(3, "Python");

		System.out.println("After replacement " + Aal);

// Search
		System.out.println(Aal.contains(15.2));

// IsEmpty
		System.out.println(Aal.isEmpty());

// Iterator

		Iterator it = Aal.iterator();

		while (it.hasNext()) {
			System.out.println(it.next());
		}

	}

}
