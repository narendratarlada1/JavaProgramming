package Collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		
		//Declaration 1
		ArrayList myList = new ArrayList();
		
		//Declaration 2
//		List myList = new ArrayList();
		
//		//Declaration 3  stores only homogeneous data
//		ArrayList<String>mylist = new ArrayList<String>();
		
		//Adding data into arrayList
		myList.add(100);
		myList.add(10.5);
		myList.add("welcome");
		myList.add('A');
		myList.add(true);
		myList.add(100);
		myList.add(null);
		myList.add(null);
		
		
		System.out.println("Size of an arrayList: "+myList.size());
		
		//printing arrayList
		System.out.println("Printing an arrayList: "+myList);
		
		
		//remove element from arraylist
		myList.remove(5);
		System.out.println("Printing an arrayList after removing 100: "+myList);
		
		//inserting an element into arrayList
		myList.add(5,200);
		System.out.println("Printing an arrayList after inserting: "+myList);
		
		//accessign specific element from arrayList
		System.out.println(myList.get(2));
		
		
		//reading all elements from arrayList
		//using normal for loop
		
		for(int i = 0;i<myList.size();i++)
		{
			System.out.println(myList.get(i));
		}
		
		//using enhanced loop
		
		for(Object x:myList)
		{
			System.out.println(x);
		}
		
		System.out.println("------------------");
		
		//using iterator
		Iterator it = myList.iterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
		
		
		
		
		
		

	}

}
