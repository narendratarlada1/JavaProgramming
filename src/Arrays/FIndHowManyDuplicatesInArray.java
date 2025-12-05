package Arrays;

public class FIndHowManyDuplicatesInArray {

	public static void main(String[] args) {
		
		int a[] = {100,200,300,300,400,500,600,300,700};
		int num = 300;
		int count = 0;
		
			for(int value:a)
			{
				if(value==num)
				{
					count++;
				}
				
			}
			System.out.println(count);
		
	}

}
