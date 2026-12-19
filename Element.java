package array;
import java.util.*;
public class Element {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {10,20,30,40,50};
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		
		Scanner sc=new Scanner(System.in);
		int arr2[]=new int[5];
		for(int i=0;i<arr2.length;i++) {
			System.out.print("Enetr The Number:");
			arr2[i]=sc.nextInt();
		}
		for(int i=0;i<arr2.length;i++) {
			System.out.println(arr2[i]);
		}

	}

}
