package hw;
import java.util.*;
public class SumOfOddNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Sum of Even and Odd numbers separately (Input: 10 → Output: Sum of Even = 30, Sum of Odd = 25)
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the number: ");
		int n=sc.nextInt();
		int sum_eve=0;
		int sum_odd=0;
		for(int i=1;i<=n;i++) {
			if(i%2==0) {
				sum_eve+=i;
			}
			else {
				sum_odd+=i;
			}
		}
		System.out.println("Sum of odd is "+sum_odd);
		System.out.print("Sum of even is "+sum_eve);
		
		

	}

}
