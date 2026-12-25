package patterns;

public class ParallelogramStarPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//	    ******
//	     ******
//	      ******
//	       ******
		
		for(int i=0;i<=4;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=6;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	

	}

}
