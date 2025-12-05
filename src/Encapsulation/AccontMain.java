package Encapsulation;

public class AccontMain {

	public static void main(String[] args) {
		
		Account acc = new Account();
		
		acc.setAccno(10);
		System.out.println(acc.getAccno());
		
		acc.setAmount(1008.4);
		System.out.println(acc.getAmount());
		
		acc.setName("Narendra");;
		System.out.println(acc.getName());

	}

}
