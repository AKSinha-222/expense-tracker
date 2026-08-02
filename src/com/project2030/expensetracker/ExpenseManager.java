package com.project2030.expensetracker;
import java.util.ArrayList;
import java.util.List;

public class ExpenseManager {
    private List<Expense> expenses;

    public ExpenseManager() {
        expenses = new ArrayList<>();
    }

    public void addExpense(Expense expense) {
        expenses.add(expense);
    }

    public void viewExpenses() {
        if(expenses.isEmpty()){
            System.out.println("No expenses found.");
        }
        else{
            for(Expense item : expenses){
                System.out.println(item);
            }
        }
    }
}
