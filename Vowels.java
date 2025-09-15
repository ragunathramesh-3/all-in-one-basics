package practice.problem.solving;

public class Vowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String text = "Eclipse";
		int num = 0;
		text = text.toLowerCase();
		for (int i = 0; i < text.length(); i++) {
			char ch = text.charAt(i);
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				num++;
				
			}
			
		}
		System.out.println("No Of Vowels"+ num);

	}

}
