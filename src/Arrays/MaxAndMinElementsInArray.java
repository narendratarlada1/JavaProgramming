package Arrays;

public class MaxAndMinElementsInArray {

	public static void main(String[] args) {
		
		
		//finding maximum
		int a[] = {1,4,7,8,12,45,132};
		
		int max = a[0];
		
		for(int num : a)
		{
			if(num>max)
			{
				max = num;
			}
		}
		System.out.println(max);

		
		
		//finding minimunm
        int b[] = {1,4,7,8,12,45,132};
		
		int min = b[0];
		
		for(int j=1;j<a.length;j++)
		{
			if(b[j]<min)
			{
				min = b[j];
			}
		}
		System.out.println(min);

	}

}
