package patterns;

public class HollowPyramidStarPattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
//		   *
//		  * *
//		 *   *
//		*******
		
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=4-i;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=7;j++) {
				if(i==4||j==1||j==2*i-1) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		    

	}

}
