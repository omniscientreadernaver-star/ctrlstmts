package com.codegnan.ctrl_stmts;

import java.util.Scanner;

public class day_10_assgn_2_no_of_digits {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n=sc.nextInt();
		int num=n;
		int d=0;
		
		while(n>0) {
			n=n/10;
			d++;		
		}
		
		System.out.println("No.of digits in "+num+" = "+d);
		
	   sc.close();
	}

}
