package practice.problem.solving;

import java.util.Scanner;

public class Prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		boolean isprime = true;
		
		if (num <= 1) {
			isprime = false;
		}else {
			for (int i = 2; i <= num/2; i++) {
				if (num % i == 0) {
					isprime = false;
					break;
				}
				
			}
		}
		if (isprime) {
			System.out.println(num + "prime");
		}else {
			System.out.println(num + "not prime");
		}
		sc.close();
		
		
	}

}
