package practice.problem.solving;

public class FrizzBuzz {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for (int i = 1; i <= 100; i++) {
		
		if (i % 3 == 0 && i % 5 == 0)  {
			System.out.println("FrizzBuzz ");
		
		}else if (i % 3 == 0) {
			System.out.println("Frizz");
		
		}else if (i % 5 == 0) {
			System.out.println("Buzz");
		
		}else {
			System.out.println(i);

	    }
	}	

  }
}