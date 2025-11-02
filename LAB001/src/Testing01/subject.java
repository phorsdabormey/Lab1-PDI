package Testing01;
import java.util.Scanner;
public class subject {

	    public static void main(String[] args) {
	        Scanner input = new Scanner(System.in);

	        String[] subjects = {"Math", "English", "Physics", "Programming"};
	        int[] scores = new int[4];

	        System.out.println("Input your scores of 4 subjects (Math, English, Physics, Programming): ");
	        for (int i = 0; i < 4; i++) {
	            scores[i] = input.nextInt();
	        }

	        int max = scores[0], min = scores[0];
	        double sum = 0;
	        for (int s : scores) {
	            if (s > max) max = s;
	            if (s < min) min = s;
	            sum += s;
	        }

	        System.out.print("Max score is: " + max + " (");
	        for (int i = 0; i < 4; i++) {
	            if (scores[i] == max) System.out.print(subjects[i] + " ");
	        }
	        System.out.println(")");

	        System.out.print("Min score is: " + min + " (");
	        for (int i = 0; i < 4; i++) {
	            if (scores[i] == min) System.out.print(subjects[i] + " ");
	        }
	        System.out.println(")");

	        System.out.println("Average score of this student is: " + (sum / 4));
	    input.close();
	    }
	}


