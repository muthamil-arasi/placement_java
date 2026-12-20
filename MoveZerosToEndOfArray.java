package array;

public class MoveZerosToEndOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[]= {0,5,0,8,0,2};
		int j=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0) {
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				j++;
				
			}
		}
		System.out.print("The Final Array is ");
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}

	}

}
