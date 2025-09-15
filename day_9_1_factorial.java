//01-09-2025
//1.Factorial
package com.codegnan.ctrl_stmts;

import java.util.Scanner;
public class day_9_1_factorial {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int f=1;
		for(int i=n;i>1;i--) {
			f=f*i;
		}
		System.out.println(f);
		sc.close();
	}

}



