//02-09-2025
//1.Palindrome Number
package com.codegnan.ctrl_stmts;

import java.util.Scanner;

public class day_10_assgn_1_palindrome {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n=sc.nextInt();
		int num=n;
		int next=0;
		
		while(n>0) {
			int rem=n%10;
			n=n/10;
			next=next*10+rem;	
			
		}
		if(next==num)
		System.out.println("Palindrome Number");
		else
		System.out.println("Not a Palindrome Number");
		
	   sc.close();
	}

}


