package operators;

public class SwapNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Swap two numbers using a temporary variable (Input: a = 5, b = 10 → Output: a = 10, b = 5)
		
		int num_1=10;
		int num_2=20;
		System.out.println("Before the swap");
		System.out.println("num_1 is "+num_1 +" num_2 is " + num_2);
		int temp=num_1;
		num_1 = num_2;
		num_2 =temp;
		
		System.out.println("After the swap");		
		System.out.println("num_1 is "+num_1 +" num_2 is " + num_2);
	
	}

}
