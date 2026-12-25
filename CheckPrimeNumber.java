package hw;
import java.util.*;
public class CheckPrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Check Prime Number (Input: 17 → Output: Prime)
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int count=0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
		if(count==2) {
			System.out.print("its Prime");
		}
		else {
			System.out.print("its not Prime");
		}

	}

}
