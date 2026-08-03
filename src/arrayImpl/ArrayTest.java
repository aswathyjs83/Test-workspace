package arrayImpl;

import java.util.Scanner;

public class ArrayTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//int[] arr = {1,2,3,4};
		Scanner sc = new Scanner(System.in);
				
		System.out.println("Enter the array size");
		int n = sc.nextInt();
		
		int arr[] = new int[n];
		
		System.out.println("Enter the array elements");
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
		}
		
		
		System.out.println("Array elements are:");
		for(int i=0;i<n;i++) {
			System.out.print(arr[i] + "\t");
		}

	}

}
