//02-09-2025
//3.Sum of digits in a number

package com.codegnan.ctrl_stmts;

import java.util.Scanner;

public class day_10_assgn_3_sum_of_digits {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n=sc.nextInt();
		int num=n;
		int sum=0;
		
		while(n>0) {
			int rem=n%10;
			n=n/10;
			sum=sum+rem;		
		}
		
		System.out.println("Sum of digits in "+num+" = "+sum);
		
	   sc.close();
	}

}

