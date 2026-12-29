package string;
import java.util.regex.*;
public class CheckStringContainsAlphabets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Check whether a String contains only alphabets.
		String s="abyhdiw";
		if(s.matches("[a-zA-Z]+")) {
			System.out.print("it contains only alphabets");
		}
		else {
			System.out.print("it contains other characters");
		}

	}

}
