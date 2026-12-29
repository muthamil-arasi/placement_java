package string;
import java.util.Arrays;
public class Anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="listen";
		String s2="silent";
		char a[]=s1.toCharArray();
		char b[]=s2.toCharArray();
		Arrays.sort(a);//eilnst
		Arrays.sort(b);//eilnst
		  if(Arrays.equals(a, b)) {
	            System.out.println("Anagram");
	        }
	        else {
	            System.out.println("Not Anagram");
	        }
	}

}
