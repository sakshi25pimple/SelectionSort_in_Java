
#SelectionSort in Java
package easy;
import java.util.*;

public class SelectionSort {
	public static void printArray(int arr[],int n) {
		System.out.println("Sorted array:");
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter size of array: ");
		int n = sc.nextInt();
		
		int[] arr=new int[n];
		System.out.print("Enter values of array ");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<n-1;i++) {
			int minIndex=i;
	    for(int j=i+1;j<n;j++) {
	    	if(arr[j]<arr[minIndex]) {
	    		minIndex=j;
	    		}
	    	}
	           int temp = arr[minIndex];
	           arr[minIndex] = arr[i];
	           arr[i] = temp;
	    	}
	    
		printArray(arr,n);
}
}
