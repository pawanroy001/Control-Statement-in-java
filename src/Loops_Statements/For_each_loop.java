package Loops_Statements;

public class For_each_loop {
	public static void main(String[] args) {
		
		String[] Names = {"Java","C","C++","Selenium","javascript"};
		System.out.println("Printing the content of the array names:\n");
		
		for(String name : Names) {
			System.out.println(name);
		}
	}

}
