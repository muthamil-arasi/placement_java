package array;
import java.util.*;
public class TranseposeOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[][]={{1,2},{3,4}};
		int transepose[][]=new int[2][2];
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				transepose[j][i]=arr[i][j];
			}
		}
		System.out.print("The Final Transepose Array is ");
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				System.out.print(transepose[i][j]);
			}
		}
		System.out.println();

	}

}
