package arrayImpl;

import java.util.Scanner;

public class ArrayInputImpl {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size for array A:");
		int length = sc.nextInt();
		
		int[] A = new int[length];
		
		System.out.println("Enter array elements:");
		for(int i =0;i<length;i++) {
			A[i]= sc.nextInt();
		}
		
		System.out.println("Array elements are:");
		for(int i =0;i<length;i++) {
			System.out.print(A[i] + " ");
		}

	}

}
