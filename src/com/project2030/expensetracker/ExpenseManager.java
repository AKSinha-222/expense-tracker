package com.project2030.expensetracker;
import java.util.ArrayList;
import java.util.List;

public class ExpenseManager {
    private List<Expense> expenses;
    private int nextExpenseId = 1;

    public ExpenseManager() {
        expenses = new ArrayList<>();
    }

    public void addExpense(Expense expense) {
        expense.setId(nextExpenseId);
        expenses.add(expense);
        nextExpenseId++;
    }

    public void viewExpenses() {
        if(expenses.isEmpty()){
            System.out.println("No expenses found.");
        }
        else{
            System.out.println("------------------------------------");
            for(Expense item : expenses){
                System.out.println(item);
                System.out.println("------------------------------------");
            }
        }
    }
}
