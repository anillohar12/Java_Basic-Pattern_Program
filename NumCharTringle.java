package com.in.patternprinting;

import java.util.Scanner;

public class NumCharTringle {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	     System.out.print("Enter number of rows: ");
	     int n = sc.nextInt();
	     for (int i = 1; i <= n; i++) {
	         for (int j = 1; j <= i && i % 2 != 0; j++) {
	             System.out.print(j + " ");
	         }
	         char ch = 'A';
	         for (int j = 1; j <= i && i % 2 == 0; j++) {
	              System.out.print(ch + " ");
                  ch++;
            }
	           System.out.println();
	        }

	        sc.close();
	}

}
