package com.project2030.expensetracker;

public class Main {

    public static void main(String[] args) {
        ExpenseUI ui = new ExpenseUI();

        while (true) {
            int choice = ui.menu();

            switch (choice) {
                case 1:
                    ui.addExpense();
                    break;

                case 2:
                    ui.viewExpenses();
                    break;

                case 3:
                    ui.deleteExpense();
                    break;

                case 4:
                    ui.updateExpense();
                    break;

                case 5:
                    ui.exit();
                    return;

                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }
}
