package practice.problem.solving;

import java.util.Scanner;

public class Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int number;
		int sum = 0;
		
		while (true) {
			number = sc.nextInt();
			if (number == 0) {
				break;
			
		}
		sum += number;
		}		
			System.out.println(" "+ sum);
			sc.close();

	}

}
