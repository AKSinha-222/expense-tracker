package com.project2030.expensetracker;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseManager {
    private List<Expense> expenses;
    private ExpenseRepository repository;
    private int nextExpenseId = 1;

    public ExpenseManager() {
        repository = new ExpenseRepository();
        expenses = repository.loadExpenses();
        nextExpenseId = repository.loadNextExpenseId();
    }

    public Expense findExpenseById(int id) {
        for (int i = 0; i<expenses.size(); i++) {
            if(expenses.get(i).getId() == id) {
                Expense expense = expenses.get(i);
                return expense;
            }
        }
        return null;
    }

    public void addExpense(Expense expense) {
        expense.setId(nextExpenseId);
        expenses.add(expense);
        repository.saveExpenses(expenses);
        nextExpenseId++;
        repository.saveNextExpenseId(nextExpenseId);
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

    public boolean deleteExpense(int id) {
        Expense expense = findExpenseById(id);
        if(expense == null) {
            return false;
        }
        expenses.remove(expense);
        repository.saveExpenses(expenses);
        return true;
    }

    public boolean updateExpense(int id, double amount, String category, String description, LocalDate date) {
            Expense expense = findExpenseById(id);
        if(expense == null) {
            return false;
        }
        expense.setAmount(amount);
        expense.setCategory(category);
        expense.setDescription(description);
        expense.setDate(date);
        repository.saveExpenses(expenses);
        return true;
    }

    public double getTotalExpenses() {
        double sum = 0;
        for(Expense item : expenses) {
            sum += item.getAmount();
        }
        return sum;
    }

    public double getTotalByCategory(String category) {
        double sum = 0;
        for(Expense item : expenses) {
            if(item.getCategory().equalsIgnoreCase(category)) {
                sum += item.getAmount();
            }
        }
        return sum;
    }

    public Expense getHighestExpense() {
        double amount = 0;
        Expense highest = null;
        if(expenses.isEmpty()) {
            return null;
        }
        for(Expense item : expenses) {
            if(item.getAmount() > amount) {
                highest = item;
                amount = item.getAmount();
            }
        }
        return highest;
    }

}
