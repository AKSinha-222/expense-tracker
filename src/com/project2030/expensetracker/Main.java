package com.project2030.expensetracker;

import java.util.Scanner;

public class Main {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();

        while(true) {
            System.out.println("======Expense Tracker======");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Exit");

            int choice = sc.nextInt();

            switch(choice) {
                case 1: System.out.println("Adding expense...");
                    break;
                case 2: System.out.println("Viewing Expenses...");
                    break;
                case 3: System.out.println("Goodbye!");
                    sc.close();
                    return;
                default: System.out.println("Invalid choice");
                    break;
            }
        }
    }
}
