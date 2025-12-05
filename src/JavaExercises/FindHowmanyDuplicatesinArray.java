package JavaExercises;

public class FindHowmanyDuplicatesinArray {

	public static void main(String[] args) {
		
		int a[]= {100,200,300,400,500,300,600,700,300};
		int num = 200;
		int count = 0;
		
		for (int value:a)
		{
			if(value==num)
			{
				count++;
			}
		}

		System.out.println(count);
		
	}

}
