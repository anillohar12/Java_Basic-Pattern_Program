package com.in.patternprinting;

import java.util.Scanner;

public class BinaryTringle {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number");
		int n =sc.nextInt();
		int a= 1;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				if((i+j)%2==0) 
					System.out.print(1+ " ");
				
				else 
					System.out.print(0+ " ");
				
			}
			System.out.println();
		}
		sc.close();

	}

}
