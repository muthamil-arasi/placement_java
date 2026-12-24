package operators;
import java.util.*;

public class PositiveOrNegative {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Check if a given integer is positive, negative, or zero (Input: -12 → Output: Negative)
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the Number To Check If it is Positive or Negative: ");
		int num=sc.nextInt();
		
		
		String result=(num>0)?"The number is positive":"the number is negative";
		System.out.print(result);
//		if(num>0) {
//			System.out.println("The Number is Positive");
//		}
//		else {
//			System.out.print("The Number is Negative");
//		}
		
		

	}

}
