package com.project2030.expensetracker;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ExpenseUI {
    Scanner sc =new Scanner(System.in);
    ExpenseManager manager = new ExpenseManager();

    public int menu() {
        System.out.println("======Expense Tracker======");
        System.out.println("1. Add Expense");
        System.out.println("2. View Expenses");
        System.out.println("3. Delete Expense");
        System.out.println("4. Edit Expense");
        System.out.println("5. Exit");

        int choice = sc.nextInt();
        return choice;
    }

    public void addExpense() {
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
    }

    public void viewExpenses() {
        manager.viewExpenses();
    }

    public void deleteExpense() {
        System.out.println("Enter expense id: ");
        int id = sc.nextInt();
        if (manager.deleteExpense(id)) {
            System.out.println("Expense deleted successfully.");
        } else {
            System.out.println("Expense not found.");
        }
    }

    public void updateExpense() {
        System.out.println("Enter expense id: ");
        int id = sc.nextInt();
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
    }

    public void exit() {
        System.out.println("Goodbye!");
        sc.close();
    }

}
