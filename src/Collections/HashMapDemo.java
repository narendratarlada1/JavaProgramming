package Collections;

import java.util.HashMap;

public class HashMapDemo {

	public static void main(String[] args) {
		
		//declaration
//		HashMap hm = new HashMap();
		
		HashMap<Integer,String> hm = new HashMap<Integer,String>();
		
		//Adding pairs
		hm.put(101, "John");
		hm.put(102, "Jack");
		hm.put(103, "Rock");
		hm.put(104, "Scott");
		hm.put(105, "John");
		
		System.out.println(hm);
		
		System.out.println("Size of hashMap "+hm.size());
		
		//remove pair
		hm.remove(103);
		System.out.println("After removing pair"+hm);
		
		//access the value of key
		System.out.println(hm.get(102));
		
		//get all keys from hashmap
		System.out.println(hm.keySet());    //[101, 102, 104, 105]
		System.out.println(hm.values());    //[John, Jack, Scott, John]
		System.out.println(hm.entrySet());   //[101=John, 102=Jack, 104=Scott, 105=John]
		
		System.out.println("----------------");
		
		//reading data from for each loop
		
		for(int k:hm.keySet())
		{
			System.out.println(k+" "+hm.get(k));
		}
		

	}

}
