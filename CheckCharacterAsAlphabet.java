package operators;
import java.util.*;
public class CheckCharacterAsAlphabet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Check if a character is an alphabet or not (Input: A → Output: Alphabet)
		
		Scanner sc=new Scanner(System.in);
		char alpha=sc.next().charAt(0);
		String result=((alpha>='A') && (alpha<='Z') || (alpha>='a') && (alpha<='z'))? "Alphabet": "not a alphabet" ; 
		System.out.print(result);

	}

}
