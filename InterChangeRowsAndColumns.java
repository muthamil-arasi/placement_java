package array;

public class InterChangeRowsAndColumns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[][]= {{1,2,3},{4,5,6},{7,8,9}};
		int result[][]=new int[3][3];
		for (int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				result[j][i]=arr[i][j];
			}
		}
		System.out.println("After The Interchange Of The Rows And Columns");
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				System.out.print(result[i][j]);
			}
			System.out.println();
		}
		
		
	}

}
