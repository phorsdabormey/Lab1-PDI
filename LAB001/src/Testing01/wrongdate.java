package Testing01;

import java.util.Scanner;

public class wrongdate {

	public static void main(String[] agrs) {
		Scanner input = new Scanner(System.in);
		int year, month, date;
		
		System.out.println("Please enter the date (yyyy-mm-dd): ");
		year = input.nextInt();
		month = input.nextInt();
		date = input.nextInt();
		
		System.out.println("Input: " + year + "-" + month + "-" + date);
		
		if(year > 9999 || month > 12 || date > 30) {
			System.out.println("Output: Invalid");
		}
		else if(year>9999 || month==2 && date > 29 ) {
			System.out.println("Output: Invalid");
		}
		else {
			System.out.println("Output: Valid");
		}
		input.close();
	}

}
