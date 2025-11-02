package Testing01;

import java.util.Scanner;

public class test05 {

	public static void main(String[] agrs) {
		Scanner input = new Scanner(System.in);
		        System.out.print("Input n: ");
		        int n = input.nextInt();

		        System.out.print("All prime numbers from 2 to " + n + ": ");
		        for (int i = 2; i <= n; i++) {
		            if (isPrime(i)) {
		                System.out.print(i + " ");
		        
		           }
		        }
		        
		        input.close();
		    }


		    public static boolean isPrime(int num) {
		        if (num < 2) return false;
		        for (int i = 2; i <= Math.sqrt(num); i++) {
		            if (num % i == 0) return false;
		        }
		        return true;
		    }
		}

