package array;

public class MinInArray {
	public static void main(String[] args) {
		
		int arr[]= {20,60,68,19,49,50};
		int min=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<min) {
				min=arr[i];
			}
		}
		System.out.print("The Minimum Number In The Array is"+ min);
	}

}
