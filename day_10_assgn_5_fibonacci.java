//02-09-2025
//5.Fibonacci Series

package com.codegnan.ctrl_stmts;

import java.util.Scanner;

public class day_10_assgn_5_fibonacci {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n=sc.nextInt();
		int a=0,b=1,next;
		System.out.println("Fibonacci series with "+n+" digits: ");
		for(int i=1;i<=n;i++) {
			//System.out.println(a);
			if(i==n)
				System.out.println(n+"th digit of the series is: "+a);
			next=a+b;
			a=b;
			b=next;
		}
		
	   sc.close();
	}

}