//01-09-2025
//2.reverse of a number
package com.codegnan.ctrl_stmts;

import java.util.Scanner;

public class day_9_2_reverse_a_number {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		int n=num;
		int rev=0;
		while(n!=0) {
			int rem=n%10;
			rev=rev*10+rem;
			n/=10;
		}
		System.out.println("reverse of "+num+" is: "+rev);
		//System.out.println(~rev);


}

}
