package hw;
import java.util.*;
public class ProductOfNumbersFactorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Product of numbers from 1 to n / Factorial (Input: 5 → Output: 120)
		System.out.print("Enter the number to find the factorial:");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int fact=1;
		for(int i=1;i<=n;i++) {
			fact=fact*i;
		}
		System.out.print(fact);
		

	}

}
