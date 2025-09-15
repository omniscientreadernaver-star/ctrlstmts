//29-08-2025

/* Problem Statement:

Write a Java program to calculate the monthly electricity bill based on the number of units consumed, applying the following slab rates:

Units Consumed  Rate per Unit

0-100              ₹1.50

101-200            ₹2.00

201-300            ₹3.00

Above 300          ₹5.00

If the total bill exceeds ₹1000, apply a 10% surcharge.

If the user is a senior citizen, apply an additional 5% discount on the total.
*/

package com.codegnan.ctrl_stmts;

import java.util.Scanner;

public class day_8_assgn_1_ele_bill {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the units consumed: ");
		int x=sc.nextInt();
		System.out.print("Is the customer a senior citizen (true/false)? ");
		boolean isSeniorCitizen=sc.nextBoolean();
		double bill = 0;
		if(x>=0&&x<=100)
			bill=(x*1.50);
		else if(x>100&&x<=200)
			bill=(100*1.50+(x-100)*2);
		else if(x>200&&x<=300)
			bill=(100*1.50+100*2+(x-200)*3);
		else if(x>300)
			bill=(100*1.50+100*2+100*3+(x-300)*5);
		else{
			System.out.println("Invalid Amount!");
        return; }

		if(bill>1000)
			bill=bill *(1.1);

		if(isSeniorCitizen)
			bill=bill*(1-0.05);
		
		System.out.printf("Electricity Bill: ₹%.2f",bill);

	}

}
