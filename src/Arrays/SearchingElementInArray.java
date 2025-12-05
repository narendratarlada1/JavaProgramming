package Arrays;


//searching an element in an array(Linear search)
public class SearchingElementInArray {

	public static void main(String[] args) {
		
		int a[] = {10,20,30,40,50,60,70};
		
		int search_element = 60;
		boolean status = false;
		
		//Normal for loop
		for(int i=0; i<a.length;i++)
		{
			if(a[i]==search_element)
			{
				System.out.println("Yes");
				status = true;
				break;
			}
			
		}
		
		if(status==false)
		{
			System.out.println("Not found");
		}
		
		
		System.out.println("................");
		
		
		//enhanced for loop
		for(int x:a)
		{
			if(x==search_element)
			{
				System.out.println("Yes");
				status = true;
				break;
			}
			
		}
		if(status==false)
		{
			System.out.println("Not found");
		}
		

	}

}
  