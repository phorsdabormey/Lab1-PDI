package Testing01;

import java.util.Scanner;

public class solvingproblem {

	public static void main(String[] agrs) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Welcome to our program");
		System.out.println("'Quadratic Equation Solver ax^2 + bx + c = 0'");
		
		System.out.println("Input a: ");
		int num1= input.nextInt();
		System.out.println("Input b: ");
		int num2= input.nextInt();
		System.out.println("Input c: ");
		int num3= input.nextInt();
		
		double sum = (-num2 +  Math.sqrt(Math.pow(num2, 3))-(4*num1*num3))/2*num1;
		double sum1 = (-num2 -  Math.sqrt(Math.pow(num2, 3))-(4*num1*num3))/2*num1;
		
		System.out.println("Root of this equation: " + num1 +"x^2 + " + num2 +"x + " + num3 + " = 0 are: ");
		System.out.println("x1 = " + sum);
		System.out.println("x2 = " + sum1);
		input.close();
	}
}
