package HashMap;

import java.util.HashMap;

public class HashMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap m = new HashMap();

//		HashMap<Integer,String> m = new HashMap();

		m.put(101, "Naren");
		m.put(102, "Vamc");
		m.put(103, "Vishnu");
		m.put(104, "Prashanth");
		m.put(105, "Pavan");
		// m.put(101, "Karen");

		System.out.println(m);
		System.out.println(m.get(102)); // returns value
		System.out.println(m.remove(104)); // remove pair from hashmap
		System.out.println(m.containsKey(101)); // true
		System.out.println(m.containsKey(107)); // false
		System.out.println(m.containsValue("Pavan")); // true
		System.out.println(m.containsValue("naren")); // false
		System.out.println(m.isEmpty()); // false
		System.out.println(m.keySet()); // give all keys as set
		System.out.println(m.values()); // give values as collection
		System.out.println(m.entrySet()); /// give all entries as set

		System.out.println("................................");

		for (Object i : m.keySet()) {

			System.out.println(i+" "+m.get(i));
		}
		
		System.out.println("................................");

		for (Object i : m.values()) {

			System.out.println(i);
		}

	}

}
