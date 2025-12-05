package JavaExercises;

public class SeaarchingElementInArray {

	public static void main(String[] args) {
		
		int a[]	= {10,20,30,40,50};
		int search_element = 50;
		
		/*
		for(int i=0;i<=a.length-1;i++)
		{
			
			if(a[i]==search_element)
			{
				System.out.println(a[i]  +" element found");
				break;
			}
		
		}
		*/
		
		for(int x:a)
		{
			if(x==search_element)
			{
				System.out.println(x);
				break;
			}
		}

	}

}
