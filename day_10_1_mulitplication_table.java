//02-09-2025
//Multiplication Table
package com.codegnan.ctrl_stmts;

import java.util.Scanner;

public class day_10_1_mulitplication_table {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int m=sc.nextInt();
		int n=10;
		for(int i=1;i<=n;i++)
			System.out.println(m+" X "+i+" = "+m*i);
		
		sc.close();
	}

}
