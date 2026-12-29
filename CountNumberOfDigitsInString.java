package string;
import java.util.*;
public class CountNumberOfDigitsInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string:");
		String s=sc.nextLine();
		int count=0;
		for(int i=0;i<s.length();i++) {
			if(Character.isDigit(s.charAt(i))) {
				count++;
				
			}
			
			
		}
		System.out.println(" Number of digits in a String:"+count);

	}

}
