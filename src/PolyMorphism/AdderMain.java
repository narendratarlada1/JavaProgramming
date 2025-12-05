package PolyMorphism;

public class AdderMain {

	public static void main(String[] args) {
		
		
		Adder ad = new Adder();
		
		ad.sum();  //1
		
		ad.sum(5, 7);  //2
		
		ad.sum(4, 2.6);  //3
		
		ad.sum(3, 4.2);   //4
		
		ad.sum(7, 14, 64);
		

	}

}
