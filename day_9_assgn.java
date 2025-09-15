//01-09-2025


/*Problem Statement:
You are tasked with developing an Canteen System for a small canteen that handles ordering and billing. The system should present a menu with options for ordering tea, coffee, and samosas. The user can place orders, view their bill, and check out. The program should:
Display the canteen menu showing the price of each item (tea, coffee, samosas).
Allow the user to order items by selecting the item number (1 for Tea, 2 for Coffee, 3 for Samosa) and entering the quantity.

View the bill that shows:
The total cost of each item ordered.
The sub total (sum of the cost of all ordered items).
A 5% tax on the sub total.
The grand total, which includes the sub total and tax.
Allow the user to checkout and exit the system.
The program should continuously display the menu of options until the user chooses to exit. The switch-case statement should be used to implement the logic for handling different user choices.

Requirements:
Use the switch- case statement for handling different options such as:
Viewing the menu.
Ordering items.
Viewing the bill.
Exiting the system.

Each item in the menu (Tea, Coffee, Samosa) should have a fixed price:
Tea: Rs.10
Coffee: Rs.15
Samosa: Rs. 20
The tax rate should be set to 5% of the sub total.

Item quantity validation:
If the user enters an invalid quantity (less than or equal to 0), display an error message.
If the user selects an invalid item number, display an error message.
If the user selects an option not available in the menu (i.e., any number other than 1, 2, 3, or 4), show an error message.
Once the user selects "Checkout and Exit", print a thank you message and exit the system. */

//use nested switch statement


package com.codegnan.ctrl_stmts;

import java.util.Scanner;

public class day_9_assgn  {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int tea_cost=10,coffee_cost=15,samosa_cost=20;
		int choice=sc.nextInt();
		int tea_qty=sc.nextInt(),coffee_qty=sc.nextInt(),samosa_qty=sc.nextInt();
		double tax=0.05;
		do {
			System.out.println("Canteen Menu:");
			System.out.println("1.View Menu");
			System.out.println("2.Order Items");
			System.out.println("3.View Bill");
			System.out.println("4.Checkout and Exit");
			
			System.out.println("Enter Your Choice");
			
			switch(choice) {
			
			case 1:
				System.out.println("Menu:");
				System.out.println("Tea - Rs."+tea_cost);
				System.out.println("Coffee - Rs."+coffee_cost);
				System.out.println("Samosa - Rs."+samosa_cost);
				break;
				
				
			case 2:
				System.out.println("Order Items: ");
				int item=sc.nextInt();
				System.out.println("Enter Quantity: ");
				int qty=sc.nextInt();
				if(qty<=0) {
					System.out.println("Quantity must be greater than 0");
					break;
				}
				switch(item) {
				case 1:
					System.out.println("Enter Tea Quantity: ");
					break;
				case 2:
					System.out.println("Enter Coffee Quantity: ");
					break;
				case 3:
					System.out.println("Enter Samosa Quantity: ");
					break;
				case 4:
					System.out.println("Invalid Choice");
					break;
				}
				
				
			case 3:
				System.out.println("Bill: ");
				int tea_total=tea_cost*tea_qty;
				int coffee_total=coffee_cost*coffee_qty;
				int samosa_total=samosa_cost*samosa_qty;
				int total_bill=tea_total+coffee_total+samosa_total;
				
				
			}
		}while(choice!=4);
		
		
		sc.close();
	}

}
