package Testing01;

import java.util.Scanner;

public class maxmin {
	public static void main(String[] agrs) {
		Scanner input= new Scanner(System.in);
		int a,b,c,d,e;
		double max,min;
		
		System.out.println("Please input 5 numbers: ");
		a = input.nextInt();
		b = input.nextInt();
		c = input.nextInt();
		d = input.nextInt();
		e = input.nextInt();
		
		max = Math.max(a,Math.max(b, Math.max(c, Math.max(d, e))));
		min = Math.min(a,Math.min(b, Math.min(c, Math.min(d, e))));
		
		System.out.println("Among all five input numbers (" + a + ", " + b + "," + c + ", " + d + " and " + e + "), min is " + min + " and max is " + max );
		input.close();
		
		
}
}