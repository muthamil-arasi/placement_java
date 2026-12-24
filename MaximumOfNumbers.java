package operators;

public class MaximumOfNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Find maximum of 2, 3, and 4 numbers using ternary operator (Input: 5 8 3 10 → Output: Maximum: 10)
		
		int a=5,b=8,c=10;
		int max=(a>b)?((a>c)?a:c):((b>c)?b:c);
		System.out.println(max);
		
		

	}

}

