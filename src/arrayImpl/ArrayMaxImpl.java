package arrayImpl;

import java.util.Scanner;

public class ArrayMaxImpl {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of the array: ");
		int n = sc.nextInt();
		
		int[] arr = new int[n];
		
		System.out.println("Enter the array elements: ");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		int max=arr[0];
		for(int i=0;i<n;i++) {
			if((arr[i])>max) {
				max = arr[i];
			}
		}
		
		System.out.println("The largest element in the arary is :" +  max);

	}

}
