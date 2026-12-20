package array;

public class LeftRodationInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[]= {1,2,3,4,5};
		int n=arr.length;
		int k=2; // no of rotation
		// rotation loop
		for(int r=1;r<=k;r++) {
			int first=arr[0];
			for(int i=0;i<n-1;i++) {
				arr[i]=arr[i+1];
			}
			arr[n-1]=first;
		}
		System.out.print("The Final Rotated Array is ");
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}

	}

}
