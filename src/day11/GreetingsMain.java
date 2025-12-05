package day11;

public class GreetingsMain {

	public static void main(String[] args) {
		
		Greetings gr = new Greetings();
		
		gr.m1();
		
		String s = gr.m2();
		System.out.println(s);
		
		gr.m3("Narendra");
		
		System.out.println(gr.m4("Naren.."));

	}

}
