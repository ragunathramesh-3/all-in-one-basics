package practice.problem.solving;

public class FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 10, FirstNum = 0, SecondNum = 1;
		int nextNum;
		for (int i = 1; i <= 10; i++) {
			System.out.print(FirstNum + " , ");
			nextNum = FirstNum + SecondNum;
			FirstNum = SecondNum;
			SecondNum = nextNum;
		}

	}

}
