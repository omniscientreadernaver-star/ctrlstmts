//29-08-2025

/* Java Programming Question: Airline Ticket Pricing System

Problem Statement:

Write a Java program to calculate the final price of an airline ticket based on the following conditions:

The base price of the ticket is ₹5000.

The final price is affected by:

Passenger Type:

"child": 50% discount

"senior": 20% discount

"adult": No discount

Any other input: show error and terminate.

Booking Time:

"early: 10% discount

"normal": No change

"last-minute" 20% extra charge

Any other input: show error and terminate.


Membership Status:

If the passenger is a member, they get an additional 5% discount on the final price.
Display the final ticket price after all applicable discounts/surcharges. */



package com.codegnan.ctrl_stmts;

import java.util.Scanner;

public class day_8_assgn_2_plane_ticket {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the passenger type: ");
		String p=sc.next();
		System.out.print("Enter booking Time: ");
		int t=sc.nextInt();
		double price = 5000;
		double cost=0;
		//Passenger Type
		if(p.equalsIgnoreCase("child"))
			cost=price*(1-0.5);
		else if(p.equalsIgnoreCase("senior"))
			cost=price*(1-0.2);
		else if(p.equalsIgnoreCase("adult"))
			cost=price;
		else
			System.out.print("Invalid Input!");
		//Booking Time
		if(t<10)
			cost=cost*(1-0.1);
		else if(t>20&&t<=24)
			cost=cost*(1+.2);
		else if(t>=10&&t<=20)
			cost=cost;
		else if(t>24) {
			System.out.print("Invalid Input!");
			return;
		}
		//Membership
		System.out.print("Membership (true/false): ");
		boolean isMember=sc.nextBoolean();
		if(isMember)
			cost=cost*(1-0.05);
		
		System.out.print("Ticket Price: "+cost);

	}

}
