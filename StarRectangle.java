package com.in.patternprinting;

import java.util.Scanner;

public class StarRectangle {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Number Of Rows");
		int row= sc.nextInt();
		System.out.print("Enter Number Of Column");
		int col =sc.nextInt();
		for(int i=1;i<=row;i++) {
			for(int j=1;j<=col;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		sc.close();
	}

}
