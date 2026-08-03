package arrayImpl;

import java.util.Scanner;

public class ArraySecondMaxImpl {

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
		int secondMax=arr[0];
		for(int i=0;i<n;i++) {
			if((arr[i])>max) {
				max = arr[i];
			}
		}
		for(int i=0;i<n;i++) {
			if((arr[i])>secondMax && arr[i]<max) {
				secondMax = arr[i];
			}
		}
		
		System.out.println("Second largest element is:" + secondMax);


	}

}
