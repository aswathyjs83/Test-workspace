package arrayImpl;

import java.util.Scanner;

public class ArrayLinearSearch {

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
		
		System.out.println("Enter the element to search: ");
		int key = sc.nextInt();
		boolean flag=false;
		
		for(int i=0;i<n;i++) {
			if(arr[i]==key) {
				System.out.println("Element " + key + " found at location " + i );
				flag=true;
				
			}
		}
		
		if(flag==false) {
			System.out.println("Element " + key + " not found");
		}

	}

}
