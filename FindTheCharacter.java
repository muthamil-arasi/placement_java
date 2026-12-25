package string;

public class FindTheCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="muthamilarasi";
		char f_chare='a';
	    boolean found = false;
	    for(int i=0;i<=s.length();i++) {
	    	if(s.charAt(i)==f_chare) {
	    		found=true;
	    		break;
	    	}
	    	
	    }
	    if(found=true) {
    		System.out.print("the character is found");
    	}
    	else {
    		System.out.print("the character is not found");
    	}
		
		
		

	}

}
