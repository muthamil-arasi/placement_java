package array;

public class TwoMatrixAreEqual {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr_1[][]= {{1,2},{3,4}};
		int arr_2[][]= {{1,0},{5,4}};
		boolean equal=true;
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				if(arr_1[i][j]!=arr_2[i][j]) {
					equal=false;
					break;
				}
			}
		}
		if(equal) {
			System.out.print("The Matrix are Equal");
		}
		else {
			System.out.print("The Matrix are not Equal");
		}
		

	}

}
