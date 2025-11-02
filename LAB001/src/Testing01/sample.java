package Testing01;
import java.util.Scanner;
public class sample {

		public static void main(String[] agrs) {
			Scanner input = new Scanner(System.in);
			int number;
			int sum = 0;
			double average;
			int counter=0;
			
			System.out.print("Enter a number: ");
			number = input.nextInt();
			if(number>1000) {
				System.out.print("INAVLID INPUT! The number cannot be larger than 1000.");
			}else {
			
			for(int k=1000; k>=number;k--) {
				System.out.print(k + " ");
				sum += k;
				counter++;
			}

			average= (double) sum/ counter;
			System.out.print("\n => Sum is: " + sum);	
			System.out.print("\n => Average is: " + average);	
			input.close();
			}

		}

}


