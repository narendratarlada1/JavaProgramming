package Arrays;

public class ObjectArray {

	public static void main(String[] args) {
		
		Object a[] = {123,"naren", 10.3, 'A', true};
		
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]);
		}
		
		System.out.println("..................");
		
		//enhanced for loop
		for(Object x:a)
		{
			System.out.println(x);
		}

	}

}
