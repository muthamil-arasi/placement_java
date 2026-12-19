package array;

public class ThirdLargestInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {10,20,30,40,50,60,70};
		int third=0;
		int second=0;
		int max=0;
		for (int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				third=second;
				second=max;
				max=arr[i];
				
			}
			else if(arr[i]>third) {
				third=arr[i];
			}
		}
		System.out.print("The Third Element In The Array is "+ third);

	}

}
