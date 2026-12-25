package patterns;

public class InvertedHalfDiamondStarPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		         *
//		       * *
//		     * * *
//		   * * * *
//		     * * *
//		       * *
//		         *
		
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=4-i ;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		for(int i=3;i>0;i--) {
			for(int j=0;j<=3-i;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}

}
