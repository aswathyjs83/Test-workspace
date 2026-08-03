package arrayImpl;

import java.util.Scanner;

public class ArrayImpl {
	
	public static int sum(int[] arr, int length) {
		int sum =0;
		for(int i=0;i<length;i++) {
			sum= sum + arr[i];
		}
		return sum;
	}
	
	public static int sort(int[] arr, int length) {
		for(int i=0;i<length;i++) {
			
		}
		return 0;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] arr = {3,8,1,5};
		int n= arr.length;
		System.out.println("Length: " + n);
		for(int i=0;i<n;i++) {
			System.out.println("Element at " + i + " is : " + arr[i]);
		}
		
		//arr[0]=2;
		
		System.out.println("sum: " + sum(arr,n));
		for(int i=0;i<n;i++) {
			System.out.println("Element at " + i + " is : " + arr[i]);
		}
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value for x: ");
		int x = sc.nextInt();
		int y = sc.nextInt();
		System.out.println("Value of x: " + x);
		System.out.println("Value of y: " + y);
		
		System.out.println("Enter the value for name: ");
		String name = sc.next();
		System.out.println("Name is : " + name);

	}

}
