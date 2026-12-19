package array;
import java.util.*;

public class Hw {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		// 1.Find second smallest element in an array
		int arr[]= {10,20,93,58,90,69};
		int max=0;
		      //max
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		     // to find min
		int min=max;
		int second_min=max;
		for (int i=0;i<arr.length;i++) {
			if(arr[i]<min) {
				second_min=min;
				min=arr[i];
			}
			else if(arr[i]<second_min){
				second_min=arr[i];
			}
		}
		System.out.print("The given array is ");
	    for(int i=0;i<arr.length;i++) {
	    	System.out.print(arr[i] + " ");
	    }
		System.out.println("\n"+"The Second Smallest Element is "+ second_min);
		System.out.println("----------------------------------------------");
		
		
		// 2.Find the third largest element in an array 
		int array[]= {10,20,30,40,25,50};
		int maxi=0;
		int second_maxi=0;
		int third_maxi=0;
		for(int i=0;i<array.length;i++) {
			if(array[i]>maxi) {
				third_maxi=second_maxi;
				second_maxi=maxi;
				maxi=array[i];
			}
			else if(array[i]>third_maxi) {
				third_maxi=array[i];
			}
		}
		System.out.print("The Given Array is ");
		for(int i=0;i<array.length;i++) {
			System.out.print(array[i] + " ");
		}
		System.out.println("\n" + "The Third Maximum Element is "+third_maxi);
		System.out.println("----------------------------------------------");
		
		
		// 3.Find the average of all elements in an array 
		int arrays[]= {10,20,30,40,50};
		int sum=0;
		int avg=0;
		for(int i=0;i<arrays.length;i++) {
			sum+=arrays[i];
		}
		avg=sum/arrays.length;
		System.out.print("The Given Array is ");
		for(int i=0;i<arrays.length;i++) {
			System.out.print(arrays[i] + " ");
		}
		System.out.println("\n" + "The Average of The Given Array is "+avg);
		System.out.println("----------------------------------------------");
		
		// 4.Find the product of all elements in an array
		int ar[]= {1,2,3,4,5};
		int product=ar[0];
		for(int i=1;i<ar.length;i++) {
			product = product*ar[i];
		}
		System.out.print("The Given Array is ");
		for(int i=0;i<ar.length;i++) {
			System.out.print(ar[i]+ " ");
		}
		System.out.println("\n"+"The Product of This Array is "+product);
		System.out.println("----------------------------------------------");
		
		// 5.count even and odd numbers in an array 
		int arey[]={1,2,3,4,5,6,7,8,9};
		int odd_count=0;
		int even_count=0;
		for(int i=0;i<arey.length;i++) {
			if(arey[i]%2==0) {
				even_count+=1;
			}
			else {
				odd_count+=1;
			}
		}
		System.out.print("The Given Array is ");
		for(int i=0;i<arey.length;i++) {
			System.out.print(arey[i] + " ");
		}
		System.out.println("\n"+"The Count of The Odd Numbers is "+odd_count);
		System.out.println("The Count of The Even Numbers is "+even_count);
		System.out.println("----------------------------------------------");
		
		
		// 6.Remove duplicate elements from an array
		int arrayes[]= {1,2,2,3,4,5,6,6};
		int countss = 0;
		for (int i = 0; i < arrayes.length; i++) {
		    for (int j = 0; j < i; j++) {
		        if (arrayes[i] == arrayes[j]) {
		            countss++;
		            break;
		        }
		    }
		    if (countss == 0) {
		        System.out.print(arrayes[i] + " ");
		    }
		}

	}

}
