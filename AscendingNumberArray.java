package array;
import java.util.*;

public class AscendingNumberArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int array[]= {50,10,40,20,30};
		for(int i=0;i<array.length;i++) {
			for(int j=i+1;j<array.length;j++) {
				if(array[i]>array[j]) {
					int temp=array[i];
					array[i]=array[j];
					array[j]=temp;
				}
			}
		}
		System.out.print("Ascending order of the array is ");
		for(int i=0;i<array.length;i++) {
			System.out.print(array[i]+ " ");
		}

	}

}
