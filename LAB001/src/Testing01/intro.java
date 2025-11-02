package Testing01;

import java.util.Scanner;

public class intro {

	public static void main(String[] agrs) {
			Scanner input = new Scanner(System.in);
		
		System.out.println("Please enter your ID: ");
		int ID= input.nextInt();
		input.nextLine();
		
		System.out.println("Please enter your name: ");
		String name = input.nextLine();
		
		System.out.println("Please enter your age: ");
		int age = input.nextInt();
		
		System.out.println("Welcome, " + name + "! You are " + age + " year old.");
		System.out.println("Your ID is " + ID);
		
		input.close();
		
	}
}
