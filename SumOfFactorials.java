package hw;
import java.util.*;
public class SumOfFactorials {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Sum of factorial of n numbers (Input: n = 3, Numbers: 2 3 4 → Output: 2! + 3! + 4! = 32)
		int sum=0;
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the total numbers:");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			System.out.print("Enter the number"+i);
			int nums=sc.nextInt();
			int fact=1;
			for(int j=1;j<=nums;j++) {
			
				fact=fact*j;
				
			}
			sum=sum+fact;
		}
		
		System.out.print(sum);
		
		

	}

}
