package array;

public class SecondLargesetInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {10,50,20,80,30};
		int max=0;
		int second=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				second=max;
				max=arr[i];
			}
			else if(arr[i]>second) {
				second=arr[i];
			}
			
		}
		System.out.print("The Second Largest Element is " + second);
		

	}

}
