package com.project2030.expensetracker;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();

        int choice;
        while (true) {
            System.out.println("======Expense Tracker======");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Delete Expense");
            System.out.println("4. Edit Expense");
            System.out.println("5. Exit");

            choice = sc.nextInt();
            int id;

            switch (choice) {
                case 1: {
                    System.out.println("Enter amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Enter category: ");
                    String category = sc.nextLine();
                    System.out.println("Enter description: ");
                    String description = sc.nextLine();
                    System.out.println("Enter date (dd/MM/yyyy): ");
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    String dateInput = sc.nextLine();
                    LocalDate date = LocalDate.parse(dateInput, formatter);
                    Expense expense = new Expense(amount, category, description, date);
                    manager.addExpense(expense);
                    System.out.println("Expense added successfully");
                    break;
                }

                case 2:
                    manager.viewExpenses();
                    break;

                case 3:
                    System.out.println("Enter expense id: ");
                    id = sc.nextInt();
                    if (manager.deleteExpense(id)) {
                        System.out.println("Expense deleted successfully.");
                    } else {
                        System.out.println("Expense not found.");
                    }
                    break;

                case 4: {
                    System.out.println("Enter expense id: ");
                    id = sc.nextInt();
                    Expense expense = manager.findExpenseById(id);
                    if (expense != null) {
                        System.out.println("Enter new amount: ");
                        double amount = sc.nextDouble();
                        sc.nextLine();
                        System.out.println("Enter new category: ");
                        String category = sc.nextLine();
                        System.out.println("Enter new description: ");
                        String description = sc.nextLine();
                        System.out.println("Enter new date (dd/MM/yyyy): ");
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                        String dateInput = sc.nextLine();
                        LocalDate date = LocalDate.parse(dateInput, formatter);
                        manager.updateExpense(id, amount, category, description, date);
                        System.out.println("Expense updated.");
                    }
                    else {
                        System.out.println("Expense not found.");
                    }
                    break;
                }

                case 5:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }
}
