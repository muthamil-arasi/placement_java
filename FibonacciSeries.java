package hw;
import java.util.*;
public class FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Fibonacci Series up to n terms (Input: 5 → Output: 0 1 1 2 3)
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int a=0;
		int b=1;
		for(int i=1;i<=n;i++) {
			System.out.print(a+" ");
			int c=a+b;
			a=b;
			b=c;
			
			
		}
	

	}

}
