//02-09-2025
//4.Armstrong Number
package com.codegnan.ctrl_stmts;

import java.util.Scanner;

public class day_10_assgn_4_armstrong {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number: ");
		int n=sc.nextInt();
		int og=n;
		int num=og;
		double sum=0;
		int j=0;
		
		while(n>0) {
			n=n/10;
			j++;		
		}
		
		while(og>0) {
			int rem=og%10;
			og=og/10;
			//System.out.println(rem);
			//System.out.println(n);
			sum=sum+Math.pow(rem,j);
			
		}	
				
/*		for(int i=-1;i<=og;i++) {
			int rem=og%10;
			og=og/10;
			System.out.println(rem);
			System.out.println(og);
			sum=sum+Math.pow(rem,j);
		} System.out.println(j); */
		
		if(sum==num) System.out.println("Armstrong Number");
		else System.out.println("Not an Armstrong Number");
			
	   //System.out.println(sum);
	   sc.close();
	}

}
