package array;

public class SumOfDiagnolElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[][]= {{1,2,3},{4,5,6},{7,8,9}};
		int sum=0;
		for(int i=0;i<3;i++) {
			sum+=arr[i][i];
		}
		System.out.print("Sum of Diagnol Elements is "+sum);
		

	}

}
