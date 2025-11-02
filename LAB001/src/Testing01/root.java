package Testing01;

import java.util.Scanner;

public class root {
	public static void main(String[] agrs) {
		Scanner input = new Scanner(System.in);
		int num1,num2,num3; 
		double root1, root2;
		
		System.out.println("------------------------------");
		System.out.println("------------------------------");
		System.out.println(" Welcome to our program");
		System.out.println("'Quadratic Equation Solver ax^2 + bx + c = 0'");
		System.out.println("------------------------------");
		System.out.println("------------------------------");
		
		System.out.println("Input a: ");
		 num1= input.nextInt();
		System.out.println("Input b: ");
		 num2= input.nextInt();
		System.out.println("Input c: ");
		 num3= input.nextInt();
		
		root1 = (-num2 +  Math.sqrt(Math.pow(num2, 2))-(4*num1*num3))/2*num1;
		root2 = (-num2 -  Math.sqrt(Math.pow(num2, 2))-(4*num1*num3))/2*num1;
		
		System.out.println("------------------------------");
		System.out.println("Root of this equation: " + num1 +"x^2 + " + num2 +"x + " + num3 + " = 0 are: ");
		System.out.println("x1 = " + root1);
		System.out.println("x2 = " + root2);
		System.out.println("------------------------------");
		input.close();
	}
}

