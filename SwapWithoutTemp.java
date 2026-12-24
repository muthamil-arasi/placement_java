package operators;

public class SwapWithoutTemp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Swap two numbers without using a temporary variable (Input: a = 5, b = 10 → Output: a = 10, b = 5)
		
		int a=10;
		int b=20;
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("after Swapping");
		System.out.println("a = "+ a +" b ="+b);
		
		//other method
		
//		int a = 5, b = 10;
//
//		a = a * b;
//		b = a / b;
//		a = a / b;
//
//		System.out.println("a = " + a);
//		System.out.println("b = " + b);
	}

}
