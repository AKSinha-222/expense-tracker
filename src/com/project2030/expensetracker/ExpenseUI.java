package com.project2030.expensetracker;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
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
        System.out.println("5. View Total Expenses");
        System.out.println("6. View Total by Category");
        System.out.println("7. Highest Expense");
        System.out.println("8. Exit");

        int choice = sc.nextInt();
        sc.nextLine();
        return choice;
    }

    public void addExpense() {
        System.out.println("Enter amount: ");
        double amount = readAmount();
        System.out.println("Enter category: ");
        String category = readCategory();
        System.out.println("Enter description: ");
        String description = readDescription();
        System.out.println("Enter date (dd/MM/yyyy): ");
        LocalDate date = readDate();
        Expense expense = new Expense(amount, category, description, date);
        manager.addExpense(expense);
        System.out.println("Expense added successfully");
    }

    public void viewExpenses() {
        manager.viewExpenses();
    }

    public void deleteExpense() {
        System.out.println("Enter expense id: ");
        int id = readExpenseId();
        if (manager.deleteExpense(id)) {
            System.out.println("Expense deleted successfully.");
        } else {
            System.out.println("Expense not found.");
        }
    }

    public void updateExpense() {
        System.out.println("Enter expense id: ");
        int id = readExpenseId();
        Expense expense = manager.findExpenseById(id);
        if (expense != null) {
            System.out.println("Enter new amount: ");
            double amount = readAmount();
            System.out.println("Enter new category: ");
            String category = readCategory();
            System.out.println("Enter new description: ");
            String description = readDescription();
            System.out.println("Enter new date (dd/MM/yyyy): ");
            LocalDate date = readDate();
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

    public double readAmount() {
        double amount;
        while(true) {
            try {
                amount = sc.nextDouble();
                sc.nextLine();
                if(amount <= 0){
                    System.out.println("Amount must be greater than zero.");
                    continue;
                }
                return amount;

            } catch (InputMismatchException e) {
                System.out.println("Invalid amount. ");
                sc.nextLine();
            }
        }
    }

    private int readExpenseId() {
        int id;
        while(true) {
            try {
                id = sc.nextInt();
                sc.nextLine();
                if(id <= 0){
                    System.out.println("Id must be greater than zero.");
                    continue;
                }
                return id;
            } catch (InputMismatchException e) {
                System.out.println("Invalid id. ");
                sc.nextLine();
            }
        }
    }

    private LocalDate readDate() {
        while(true){
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                String dateInput = sc.nextLine();
                LocalDate date = LocalDate.parse(dateInput, formatter);
                return date;
            }
            catch (DateTimeParseException e) {
                System.out.println("Invalid date. ");
            }
        }
    }

    private String readCategory() {
        String category;
        while(true) {
            category = sc.nextLine();
            if(category.isBlank()) {
                System.out.println("Category cannot be blank");
                continue;
            }
            return category;
        }
    }

    private String readDescription() {
        String description;
        while(true) {
            description = sc.nextLine();
            if(description.isBlank()) {
                System.out.println("Description cannot be blank");
                continue;
            }
            return description;
        }
    }

    public void printTotalAmount() {
        double total = manager.getTotalExpenses();
        System.out.println("Total amount : " + total);
    }

    public void printTotalByCategory() {
        System.out.println("Enter Category: ");
        String category = readCategory();
        double total = manager.getTotalByCategory(category);
        System.out.println("Total expenses for " + category + ": " + total);
    }

    public void printHighestExpense() {
        Expense highest = manager.getHighestExpense();
        if(highest == null) {
            System.out.println("No expense currently added. ");
        }
        else {
            System.out.println(highest);
        }
    }

}
