package string;
import java.util.regex.*;
public class CheckStringContainsOnlyNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Check whether a String contains only numbers.
		String s="12@3";
		if(s.matches("[0-9]+")) {
			System.out.print("This String Contains Only Numbers");
		}
		else {
			System.out.print("it contains other characters");
		}

	}

}
