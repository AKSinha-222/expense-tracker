package com.project2030.expensetracker;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseRepository {

    private static final String EXPENSE_FILE = "expenses.txt";
    private static final String METADATA_FILE = "metadata.txt";

    public void saveExpenses(List<Expense> expenses){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(EXPENSE_FILE)) ) {
            for(Expense expense : expenses) {
                String line =
                        expense.getId() + "," +
                                expense.getAmount() + "," +
                                expense.getCategory() + "," +
                                expense.getDescription() + "," +
                                expense.getDate();
                writer.write(line);
                writer.newLine();
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Expense> loadExpenses() {
        List<Expense> expenses = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(EXPENSE_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                double amount = Double.parseDouble(parts[1]);
                String category = parts[2];
                String description = parts[3];
                LocalDate date = LocalDate.parse(parts[4]);

                Expense expense = new Expense(
                        id,
                        amount,
                        category,
                        description,
                        date
                );
                expenses.add(expense);
            }
        }
        catch(IOException e) {
            e.printStackTrace();
        }
        return expenses;
    }

    public void saveNextExpenseId(int nextExpenseId) {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(METADATA_FILE)) ) {
            writer.write("nextExpenseId=" + nextExpenseId);
        }
        catch(IOException e){
            e.printStackTrace();
        }
    }

    public int loadNextExpenseId() {
        int nextExpenseId = 0;
        try(BufferedReader reader = new BufferedReader(new FileReader(METADATA_FILE))) {
            String line = reader.readLine();
            if(line != null) {
                String[] parts = line.split("=");
                nextExpenseId = Integer.parseInt(parts[1]);
            }
        }
        catch(IOException e) {
            e.printStackTrace();;
        }
        return nextExpenseId;
    }

}
