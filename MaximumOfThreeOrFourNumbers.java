package conditionalStatements;

public class MaximumOfThreeOrFourNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Find maximum of 2, 3, 4 numbers using if-else ladder / nested if (Input: 7 15 3 9 → Output: Maximum: 15)
		int a=10;
		int b=20;
		int c=9;
		int d=40;
		if(a>b && a>c && a>d) {
			System.out.print("greater is"+a);
		}
		else if(b>c && b>d) {
			System.out.print("Greater is "+b);
		}
		else if(c>d){
			System.out.print("Greater is"+c);
		}
		else {
			System.out.print("Greater is"+d);
		}

	}

}
